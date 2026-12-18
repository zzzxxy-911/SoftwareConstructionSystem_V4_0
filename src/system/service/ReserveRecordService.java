package system.service;

import system.common.*;
import system.dao.*;
import system.entity.*;
import system.enums.ReserveStatus;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

public class ReserveRecordService {
    private static final ReserveRecordService INSTANCE = new ReserveRecordService();
    private ReserveRecordService() {}
    public static ReserveRecordService getInstance() { return INSTANCE; }

    private ReserveRecordDao reserveDao = DaoFactory.getReserveRecordDao();
    private ResourceDao resourceDao = DaoFactory.getResourceDao();

    public Result<Void> submitReserve(String resourceId, String username,
                                      LocalDateTime start, LocalDateTime end, String remark) {
        List<CampusResource> resList = resourceDao.findAllResources();
        CampusResource res = resList.stream().filter(r -> r.getId().equals(resourceId)).findFirst()
                .orElseThrow(() -> new ResourceNotFoundException("资源不存在！"));
        if (!"AVAILABLE".equals(res.getStatus())) throw new BusinessException("该资源当前不可预约！");
        if (start.isAfter(end)) throw new BusinessException("开始时间不能晚于结束时间！");
        if (end.isBefore(LocalDateTime.now())) throw new BusinessException("结束时间不能早于当前时间！");

        List<ReserveRecord> records = reserveDao.findAllReserves();
        boolean conflict = records.stream()
                .filter(r -> r.getResourceId().equals(resourceId))
                .filter(r -> r.getStatus() == ReserveStatus.PASS)
                .anyMatch(r -> start.isBefore(r.getReserveEndTime()) && r.getReserveStartTime().isBefore(end));
        if (conflict) throw new BusinessException("预约失败：该时间段已被占用！");

        String recordId = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        records.add(new ReserveRecord(recordId, resourceId, username, LocalDateTime.now(), start, end, ReserveStatus.PENDING, remark));
        reserveDao.saveAllReserves(records);
        return Result.success("预约申请已提交！单号：" + recordId);
    }

    public Result<List<ReserveRecord>> getMyReserves(String username) {
        List<ReserveRecord> list = reserveDao.findAllReserves().stream()
                .filter(r -> r.getApplicantUsername().equals(username)).collect(Collectors.toList());
        if (list.isEmpty()) return Result.fail("暂无预约记录。");
        return Result.success("查询成功", list);
    }

    public Result<Void> cancelReserve(String recordId, String username) {
        List<ReserveRecord> records = reserveDao.findAllReserves();
        ReserveRecord record = records.stream().filter(r -> r.getRecordId().equals(recordId)).findFirst()
                .orElseThrow(() -> new ResourceNotFoundException("找不到该预约记录！"));
        if (!record.getApplicantUsername().equals(username)) throw new PermissionDeniedException("无权取消他人预约！");
        if (record.getStatus() == ReserveStatus.CANCEL) throw new BusinessException("该预约已取消，请勿重复操作！");
        if (record.getStatus() == ReserveStatus.REJECT) throw new BusinessException("已驳回的预约不可取消！");
        if (record.getStatus() != ReserveStatus.PENDING && record.getStatus() != ReserveStatus.PASS) {
            throw new BusinessException("当前状态不可取消！");
        }
        if (record.getStatus() == ReserveStatus.PASS) {
            List<CampusResource> resList = resourceDao.findAllResources();
            resList.stream().filter(r -> r.getId().equals(record.getResourceId()))
                    .findFirst().ifPresent(r -> r.setStatus("AVAILABLE"));
            resourceDao.saveAllResources(resList);
        }
        record.setStatus(ReserveStatus.CANCEL);
        reserveDao.saveAllReserves(records);
        return Result.success("预约已取消！");
    }

    public Result<Void> auditReserve(String recordId, boolean isPass, String rejectReason) {
        List<ReserveRecord> records = reserveDao.findAllReserves();
        ReserveRecord record = records.stream().filter(r -> r.getRecordId().equals(recordId)).findFirst()
                .orElseThrow(() -> new ResourceNotFoundException("找不到该预约记录！"));
        if (record.getStatus() != ReserveStatus.PENDING) {
            throw new BusinessException("操作失败：只能审核状态为【待审核】的预约！");
        }
        record.setAuditTime(LocalDateTime.now());
        if (isPass) {
            record.setStatus(ReserveStatus.PASS);
            List<CampusResource> resList = resourceDao.findAllResources();
            resList.stream().filter(r -> r.getId().equals(record.getResourceId()))
                    .findFirst().ifPresent(r -> r.setStatus("OCCUPIED"));
            resourceDao.saveAllResources(resList);
        } else {
            record.setStatus(ReserveStatus.REJECT);
            record.setRejectReason(rejectReason);
        }
        reserveDao.saveAllReserves(records);
        return Result.success("审核完成！");
    }

    public Result<List<ReserveRecord>> getAllReserves() {
        List<ReserveRecord> list = reserveDao.findAllReserves();
        if (list.isEmpty()) return Result.fail("系统暂无预约记录。");
        return Result.success("查询成功", list);
    }

    public Result<List<ReserveRecord>> searchReserves(String username, String status) {
        List<ReserveRecord> list = reserveDao.findAllReserves().stream()
                .filter(r -> username.trim().isEmpty() || r.getApplicantUsername().contains(username))
                .filter(r -> status.trim().isEmpty() || r.getStatus().name().equals(status))
                .collect(Collectors.toList());
        if (list.isEmpty()) return Result.fail("未找到匹配的预约记录。");
        return Result.success("查询成功", list);
    }
}
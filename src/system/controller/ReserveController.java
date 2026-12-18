package system.controller;

import system.common.Result;
import system.common.BusinessException;
import system.entity.ReserveRecord;
import system.service.ReserveRecordService;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 预约控制器
 */
public class ReserveController {
    private static final ReserveController INSTANCE = new ReserveController();
    private ReserveController() {}
    public static ReserveController getInstance() { return INSTANCE; }

    private ReserveRecordService reserveService = ReserveRecordService.getInstance();

    public Result<Void> handleSubmitReserve(String resourceId, String username,
                                            LocalDateTime start, LocalDateTime end, String remark) {
        try { return reserveService.submitReserve(resourceId, username, start, end, remark); }
        catch (BusinessException e) { return Result.fail(e.getMessage()); }
    }

    public Result<List<ReserveRecord>> handleGetMyReserves(String username) {
        try { return reserveService.getMyReserves(username); }
        catch (BusinessException e) { return Result.fail(e.getMessage()); }
    }

    public Result<Void> handleCancelReserve(String recordId, String username) {
        try { return reserveService.cancelReserve(recordId, username); }
        catch (BusinessException e) { return Result.fail(e.getMessage()); }
    }

    public Result<Void> handleAuditReserve(String recordId, boolean isPass, String rejectReason) {
        try { return reserveService.auditReserve(recordId, isPass, rejectReason); }
        catch (BusinessException e) { return Result.fail(e.getMessage()); }
    }

    public Result<List<ReserveRecord>> handleGetAllReserves() {
        try { return reserveService.getAllReserves(); }
        catch (BusinessException e) { return Result.fail(e.getMessage()); }
    }

    public Result<List<ReserveRecord>> handleSearchReserves(String username, String status) {
        try { return reserveService.searchReserves(username, status); }
        catch (BusinessException e) { return Result.fail(e.getMessage()); }
    }
}

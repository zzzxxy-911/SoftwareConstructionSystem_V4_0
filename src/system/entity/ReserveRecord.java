package system.entity;

import system.enums.ReserveStatus;
import java.time.LocalDateTime;

/**
 * 预约记录实体类
 */
public class ReserveRecord {
    private String recordId;
    private String resourceId;
    private String applicantUsername;
    private LocalDateTime applyTime;
    private LocalDateTime reserveStartTime;
    private LocalDateTime reserveEndTime;
    private ReserveStatus status;
    private String remark;
    private String rejectReason;
    private LocalDateTime auditTime;

    public ReserveRecord() {}

    public ReserveRecord(String recordId, String resourceId, String applicantUsername,
                         LocalDateTime applyTime, LocalDateTime reserveStartTime,
                         LocalDateTime reserveEndTime, ReserveStatus status, String remark) {
        this.recordId = recordId;
        this.resourceId = resourceId;
        this.applicantUsername = applicantUsername;
        this.applyTime = applyTime;
        this.reserveStartTime = reserveStartTime;
        this.reserveEndTime = reserveEndTime;
        this.status = status;
        this.remark = remark;
    }

    public String getRecordId() { return recordId; }
    public void setRecordId(String recordId) { this.recordId = recordId; }
    public String getResourceId() { return resourceId; }
    public void setResourceId(String resourceId) { this.resourceId = resourceId; }
    public String getApplicantUsername() { return applicantUsername; }
    public void setApplicantUsername(String applicantUsername) { this.applicantUsername = applicantUsername; }
    public LocalDateTime getApplyTime() { return applyTime; }
    public void setApplyTime(LocalDateTime applyTime) { this.applyTime = applyTime; }
    public LocalDateTime getReserveStartTime() { return reserveStartTime; }
    public void setReserveStartTime(LocalDateTime reserveStartTime) { this.reserveStartTime = reserveStartTime; }
    public LocalDateTime getReserveEndTime() { return reserveEndTime; }
    public void setReserveEndTime(LocalDateTime reserveEndTime) { this.reserveEndTime = reserveEndTime; }
    public ReserveStatus getStatus() { return status; }
    public void setStatus(ReserveStatus status) { this.status = status; }
    public String getRemark() { return remark; }
    public void setRemark(String remark) { this.remark = remark; }
    public String getRejectReason() { return rejectReason; }
    public void setRejectReason(String rejectReason) { this.rejectReason = rejectReason; }
    public LocalDateTime getAuditTime() { return auditTime; }
    public void setAuditTime(LocalDateTime auditTime) { this.auditTime = auditTime; }

    @Override
    public String toString() {
        String base = "单号:" + recordId + " | 资源:" + resourceId + " | 状态:" + status +
                " | 时间:" + reserveStartTime + " 至 " + reserveEndTime;
        if (status == ReserveStatus.REJECT && rejectReason != null) {
            base += " | 驳回原因:" + rejectReason;
        }
        return base;
    }
}

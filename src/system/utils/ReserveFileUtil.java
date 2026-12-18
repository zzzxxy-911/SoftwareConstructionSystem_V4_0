package system.utils;

import system.entity.ReserveRecord;
import system.enums.ReserveStatus;
import java.io.*;
import java.time.LocalDateTime;
import java.util.*;

public class ReserveFileUtil {
    private static final String PATH = "reserve.txt";

    public static List<ReserveRecord> loadReserves() {
        List<ReserveRecord> list = new ArrayList<>();
        File f = new File(PATH);
        if (!f.exists()) return list;
        try (BufferedReader r = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = r.readLine()) != null) {
                String[] d = line.split(",", -1);
                if (d.length >= 7) {
                    ReserveRecord record = new ReserveRecord(
                            d[0], d[1], d[2], LocalDateTime.parse(d[3]), LocalDateTime.parse(d[4]),
                            LocalDateTime.parse(d[5]), ReserveStatus.valueOf(d[6]), d.length > 7 ? d[7] : ""
                    );
                    if (d.length > 8 && !d[8].isEmpty()) record.setRejectReason(d[8]);
                    if (d.length > 9 && !d[9].isEmpty()) record.setAuditTime(LocalDateTime.parse(d[9]));
                    list.add(record);
                }
            }
        } catch (Exception e) { System.out.println("读取预约失败:" + e.getMessage()); }
        return list;
    }

    public static void saveReserves(List<ReserveRecord> list) {
        try (BufferedWriter w = new BufferedWriter(new FileWriter(PATH, false))) {
            for (ReserveRecord r : list) {
                String remark = r.getRemark() == null ? "" : r.getRemark();
                String rejectReason = r.getRejectReason() == null ? "" : r.getRejectReason();
                String auditTime = r.getAuditTime() == null ? "" : r.getAuditTime().toString();
                w.write(r.getRecordId() + "," + r.getResourceId() + "," + r.getApplicantUsername() + ","
                        + r.getApplyTime() + "," + r.getReserveStartTime() + "," + r.getReserveEndTime() + ","
                        + r.getStatus().name() + "," + remark + "," + rejectReason + "," + auditTime);
                w.newLine();
            }
        } catch (Exception e) { System.out.println("保存预约失败:" + e.getMessage()); }
    }
}
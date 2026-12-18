package system.view;

import system.controller.*;
import system.common.Result;
import system.common.BusinessException;
import system.entity.User;
import java.time.LocalDateTime;
import java.util.Scanner;

/**
 * 学生视图
 */
public class StudentView {
    private static final StudentView INSTANCE = new StudentView();
    private StudentView() {}
    public static StudentView getInstance() { return INSTANCE; }

    private ResourceController resourceController = ResourceController.getInstance();
    private ReserveController reserveController = ReserveController.getInstance();

    public void startView(Scanner scanner, User currentUser) {
        boolean running = true;
        while (running) {
            System.out.println("\n--- 学生菜单 ---");
            System.out.println("1. 查可预约资源  2. 提交预约  3. 查我的预约  4. 取消预约  5. 注销");
            System.out.print("请输入：");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1": printResult(resourceController.handleDisplayAvailableResources()); break;
                case "2": handleSubmitReserve(scanner, currentUser); break;
                case "3": printResult(reserveController.handleGetMyReserves(currentUser.getUsername())); break;
                case "4": handleCancelReserve(scanner, currentUser); break;
                case "5": running = false; System.out.println("注销成功。"); break;
                default: System.out.println("无效！");
            }
        }
    }

    private void handleSubmitReserve(Scanner scanner, User user) {
        System.out.print("资源ID："); String rid = scanner.nextLine();
        System.out.print("开始时间(yyyy-MM-dd HH:mm)："); String st = scanner.nextLine();
        System.out.print("结束时间(yyyy-MM-dd HH:mm)："); String et = scanner.nextLine();
        System.out.print("备注："); String rk = scanner.nextLine();
        try {
            LocalDateTime start = parseDateTime(st);
            LocalDateTime end = parseDateTime(et);
            printResult(reserveController.handleSubmitReserve(rid, user.getUsername(), start, end, rk));
        } catch (BusinessException e) {
            System.out.println("【操作提示】" + e.getMessage());
        }
    }

    private void handleCancelReserve(Scanner scanner, User user) {
        System.out.print("预约单号："); String cid = scanner.nextLine();
        printResult(reserveController.handleCancelReserve(cid, user.getUsername()));
    }

    private void printResult(Result<?> result) {
        MainView.getInstance().printResult(result);
    }

    private LocalDateTime parseDateTime(String timeStr) {
        try {
            return LocalDateTime.parse(timeStr.replace(" ", "T"));
        } catch (Exception e) {
            throw new BusinessException("时间格式错误，请使用 yyyy-MM-dd HH:mm");
        }
    }
}
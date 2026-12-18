package system.view;

import system.controller.*;
import system.common.Result;
import system.entity.User;
import java.util.Scanner;

/**
 * 管理员视图
 */
public class AdminView {
    private static final AdminView INSTANCE = new AdminView();
    private AdminView() {}
    public static AdminView getInstance() { return INSTANCE; }

    private ResourceController resourceController = ResourceController.getInstance();
    private ReserveController reserveController = ReserveController.getInstance();

    public void startView(Scanner scanner, User currentUser) {
        boolean running = true;
        while (running) {
            System.out.println("\n--- 管理员菜单 ---");
            System.out.println("1. 新增资源  2. 查询资源  3. 修改资源  4. 删除资源");
            System.out.println("5. 查看全部预约  6. 审核预约  7. 条件查询预约  8. 注销");
            System.out.print("请输入：");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1": handleAddResource(scanner); break;
                case "2": printResult(resourceController.handleDisplayAllResources()); break;
                case "3": handleUpdateResource(scanner); break;
                case "4": handleDeleteResource(scanner); break;
                case "5": printResult(reserveController.handleGetAllReserves()); break;
                case "6": handleAuditReserve(scanner); break;
                case "7": handleSearchReserves(scanner); break;
                case "8": running = false; System.out.println("注销成功。"); break;
                default: System.out.println("无效！");
            }
        }
    }

    private void handleAddResource(Scanner scanner) {
        System.out.print("名称："); String n = scanner.nextLine();
        System.out.print("类型："); String t = scanner.nextLine();
        System.out.print("位置："); String l = scanner.nextLine();
        System.out.print("描述："); String d = scanner.nextLine();
        printResult(resourceController.handleAddResource(n, t, l, d));
    }

    private void handleUpdateResource(Scanner scanner) {
        System.out.print("资源ID："); String id = scanner.nextLine();
        System.out.print("新名称："); String name = scanner.nextLine();
        System.out.print("新状态："); String status = scanner.nextLine();
        printResult(resourceController.handleUpdateResource(id, name, status));
    }

    private void handleDeleteResource(Scanner scanner) {
        System.out.print("资源ID："); String id = scanner.nextLine();
        printResult(resourceController.handleDeleteResource(id));
    }

    private void handleAuditReserve(Scanner scanner) {
        System.out.print("预约单号："); String rid = scanner.nextLine();
        System.out.print("1.通过  2.驳回："); String act = scanner.nextLine();
        String reason = "";
        if ("2".equals(act)) {
            System.out.print("驳回原因："); reason = scanner.nextLine();
        }
        printResult(reserveController.handleAuditReserve(rid, "1".equals(act), reason));
    }

    private void handleSearchReserves(Scanner scanner) {
        System.out.print("申请人(回车忽略)："); String u = scanner.nextLine();
        System.out.print("状态(回车忽略)："); String s = scanner.nextLine();
        printResult(reserveController.handleSearchReserves(u, s));
    }

    private void printResult(Result<?> result) {
        MainView.getInstance().printResult(result);
    }
}
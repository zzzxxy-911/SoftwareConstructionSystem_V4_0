package system.view;

import system.controller.UserController;
import system.common.Result;
import system.entity.User;
import java.util.Scanner;

/**
 * 主入口视图
 * 职责：接收登录/注册输入，根据角色跳转视图
 */
public class MainView {
    private static final MainView INSTANCE = new MainView();
    private MainView() {}
    public static MainView getInstance() { return INSTANCE; }

    private UserController userController = UserController.getInstance();

    public void startView(Scanner scanner) {
        boolean running = true;
        while (running) {
            System.out.println("\n=== 校园资源系统 ===");
            System.out.println("1. 登录  2. 注册  3. 退出");
            System.out.print("请输入：");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1": handleLogin(scanner); break;
                case "2": handleRegister(scanner); break;
                case "3": running = false; System.out.println("退出。"); break;
                default: System.out.println("无效选项！");
            }
        }
    }

    private void handleLogin(Scanner scanner) {
        System.out.print("账号："); String u = scanner.nextLine();
        System.out.print("密码："); String p = scanner.nextLine();
        Result<User> result = userController.handleLogin(u, p);
        printResult(result);
        if (result.isSuccess()) {
            User user = result.getData();
            if ("admin".equals(user.getRole())) {
                AdminView.getInstance().startView(scanner, user);
            } else {
                StudentView.getInstance().startView(scanner, user);
            }
        }
    }

    private void handleRegister(Scanner scanner) {
        System.out.print("账号："); String u = scanner.nextLine();
        System.out.print("密码："); String p = scanner.nextLine();
        System.out.print("角色(admin/student)："); String r = scanner.nextLine();
        printResult(userController.handleRegister(u, p, r));
    }

    /** 公共结果打印方法 */
    public void printResult(Result<?> result) {
        if (result.isSuccess()) {
            System.out.println("【成功】" + result.getMsg());
            if (result.getData() instanceof java.util.List) {
                for (Object obj : (java.util.List<?>) result.getData()) System.out.println(obj);
            } else if (result.getData() != null) {
                System.out.println(result.getData());
            }
        } else {
            System.out.println("【失败】" + result.getMsg());
        }
    }
}
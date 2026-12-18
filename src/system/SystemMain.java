package system;

import system.view.MainView;
import java.util.Scanner;

/**
 * V4.0 MVC 入口
 * 职责：只负责启动，调用 MainView.startView()
 */
public class SystemMain {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        MainView.getInstance().startView(scanner);
        scanner.close();
    }
}

package system.controller;

import system.common.Result;
import system.common.BusinessException;
import system.entity.User;
import system.service.UserService;

/**
 * 用户控制器
 * 职责：接收 View 参数，调 Service 单例，统一捕获异常
 */
public class UserController {
    private static final UserController INSTANCE = new UserController();
    private UserController() {}
    public static UserController getInstance() { return INSTANCE; }

    private UserService userService = UserService.getInstance();

    public Result<User> handleLogin(String username, String password) {
        try {
            return userService.executeLogin(username, password);
        } catch (BusinessException e) {
            return Result.fail(e.getMessage());
        } catch (Exception e) {
            return Result.fail("系统错误");
        }
    }

    public Result<Void> handleRegister(String username, String password, String role) {
        try {
            return userService.executeRegister(username, password, role);
        } catch (BusinessException e) {
            return Result.fail(e.getMessage());
        } catch (Exception e) {
            return Result.fail("系统错误");
        }
    }
}

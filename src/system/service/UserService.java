package system.service;

import system.common.*;
import system.dao.UserDao;
import system.dao.DaoFactory;
import system.entity.User;
import java.util.List;

public class UserService {
    private static final UserService INSTANCE = new UserService();
    private UserService() {}
    public static UserService getInstance() { return INSTANCE; }

    private UserDao userDao = DaoFactory.getUserDao();

    public Result<User> executeLogin(String username, String password) {
        List<User> userList = userDao.findAllUsers();
        User target = userList.stream().filter(u -> u.getUsername().equals(username)).findFirst()
                .orElseThrow(() -> new UserNotExistsException("用户不存在！"));
        if (!target.getPassword().equals(password)) throw new WrongPasswordException("密码错误！");
        return Result.success("登录成功！欢迎，" + target.getUsername(), target);
    }

    public Result<Void> executeRegister(String username, String password, String role) {
        if (username == null || username.trim().isEmpty()) throw new ParamEmptyException("账号不能为空！");
        if (password == null || password.length() < 6) throw new ParamEmptyException("密码不能少于6位！");
        if (userDao.findAllUsers().stream().anyMatch(u -> u.getUsername().equals(username))) {
            throw new UserExistsException("账号已存在！");
        }
        userDao.saveUser(new User(username, password, role));
        return Result.success("注册成功！请登录。");
    }
}

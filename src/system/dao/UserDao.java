package system.dao;
import system.entity.User;
import system.utils.FileUtil;
import java.util.List;
public class UserDao {
    private static final UserDao INSTANCE = new UserDao();
    private UserDao() {}
    public static UserDao getInstance() { return INSTANCE; }
    public List<User> findAllUsers() { return FileUtil.loadUsers(); }
    public void saveUser(User user) { FileUtil.saveUser(user); }
}
package system.common;
public class UserNotExistsException extends BusinessException {
    public UserNotExistsException(String message) { super(message); }
}
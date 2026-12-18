package system.dao;
public class DaoFactory {
    public static UserDao getUserDao() { return UserDao.getInstance(); }
    public static ResourceDao getResourceDao() { return ResourceDao.getInstance(); }
    public static ReserveRecordDao getReserveRecordDao() { return ReserveRecordDao.getInstance(); }
}

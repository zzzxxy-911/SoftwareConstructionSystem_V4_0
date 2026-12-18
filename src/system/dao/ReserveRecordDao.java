package system.dao;
import system.entity.ReserveRecord;
import system.utils.ReserveFileUtil;
import java.util.List;
public class ReserveRecordDao {
    private static final ReserveRecordDao INSTANCE = new ReserveRecordDao();
    private ReserveRecordDao() {}
    public static ReserveRecordDao getInstance() { return INSTANCE; }
    public List<ReserveRecord> findAllReserves() { return ReserveFileUtil.loadReserves(); }
    public void saveAllReserves(List<ReserveRecord> list) { ReserveFileUtil.saveReserves(list); }
}

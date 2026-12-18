package system.dao;
import system.entity.CampusResource;
import system.utils.ResourceFileUtil;
import java.util.List;
public class ResourceDao {
    private static final ResourceDao INSTANCE = new ResourceDao();
    private ResourceDao() {}
    public static ResourceDao getInstance() { return INSTANCE; }
    public List<CampusResource> findAllResources() { return ResourceFileUtil.loadResources(); }
    public void saveAllResources(List<CampusResource> list) { ResourceFileUtil.saveResources(list); }
}
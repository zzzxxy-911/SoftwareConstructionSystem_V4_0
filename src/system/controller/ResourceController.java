package system.controller;

import system.common.Result;
import system.common.BusinessException;
import system.entity.CampusResource;
import system.service.ResourceService;
import java.util.List;

/**
 * 资源控制器
 */
public class ResourceController {
    private static final ResourceController INSTANCE = new ResourceController();
    private ResourceController() {}
    public static ResourceController getInstance() { return INSTANCE; }

    private ResourceService resourceService = ResourceService.getInstance();

    public Result<Void> handleAddResource(String name, String type, String location, String desc) {
        try { return resourceService.addResource(name, type, location, desc); }
        catch (BusinessException e) { return Result.fail(e.getMessage()); }
    }

    public Result<List<CampusResource>> handleDisplayAllResources() {
        try { return resourceService.displayAllResources(); }
        catch (BusinessException e) { return Result.fail(e.getMessage()); }
    }

    public Result<List<CampusResource>> handleDisplayAvailableResources() {
        try { return resourceService.displayAvailableResources(); }
        catch (BusinessException e) { return Result.fail(e.getMessage()); }
    }

    public Result<Void> handleUpdateResource(String id, String newName, String newStatus) {
        try { return resourceService.updateResource(id, newName, newStatus); }
        catch (BusinessException e) { return Result.fail(e.getMessage()); }
    }

    public Result<Void> handleDeleteResource(String id) {
        try { return resourceService.deleteResource(id); }
        catch (BusinessException e) { return Result.fail(e.getMessage()); }
    }
}

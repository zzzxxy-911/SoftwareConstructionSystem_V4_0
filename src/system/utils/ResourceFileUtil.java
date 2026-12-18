package system.utils;

import system.entity.CampusResource;
import java.io.*;
import java.util.*;

public class ResourceFileUtil {
    private static final String PATH = "resource.txt";

    public static List<CampusResource> loadResources() {
        List<CampusResource> list = new ArrayList<>();
        File f = new File(PATH);
        if (!f.exists()) return list;
        try (BufferedReader r = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = r.readLine()) != null) {
                String[] d = line.split(",");
                if (d.length >= 5) list.add(new CampusResource(d[0], d[1], d[2], d[3], d[4], d.length == 6 ? d[5] : ""));
            }
        } catch (Exception e) { System.out.println(e.getMessage()); }
        return list;
    }

    public static void saveResources(List<CampusResource> list) {
        try (BufferedWriter w = new BufferedWriter(new FileWriter(PATH, false))) {
            for (CampusResource r : list) {
                w.write(r.getId() + "," + r.getName() + "," + r.getType() + "," + r.getStatus() + ","
                        + r.getLocation() + "," + (r.getDescription() == null ? "" : r.getDescription()) + "\n");
            }
        } catch (Exception e) { System.out.println(e.getMessage()); }
    }
}
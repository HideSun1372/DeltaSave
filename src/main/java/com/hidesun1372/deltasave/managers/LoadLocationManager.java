package com.hidesun1372.deltasave.managers;

import com.hidesun1372.deltasave.DeltaSavePlugin;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;
import java.io.IOException;
import java.util.*;

public class LoadLocationManager {

    private record LoadLocation(String world, double x, double y, double z, float yaw, float pitch) {}

    private final DeltaSavePlugin plugin;
    private final Set<String> issuedNames = new LinkedHashSet<>();
    private final Map<String, LoadLocation> loadLocations = new LinkedHashMap<>();

    public LoadLocationManager(DeltaSavePlugin plugin) {
        this.plugin = plugin;
        load();
    }

    private File getFile() {
        return new File(plugin.getDataFolder(), "loadlocations.yml");
    }

    private void load() {
        File file = getFile();
        if (!file.exists()) return;
        FileConfiguration cfg = YamlConfiguration.loadConfiguration(file);
        issuedNames.addAll(cfg.getStringList("names"));
        for (Map<?, ?> m : cfg.getMapList("locations")) {
            if (m.get("name") instanceof String name
                    && m.get("world") instanceof String world
                    && m.get("x") instanceof Number x
                    && m.get("y") instanceof Number y
                    && m.get("z") instanceof Number z
                    && m.get("yaw") instanceof Number yaw
                    && m.get("pitch") instanceof Number pitch) {
                loadLocations.put(name, new LoadLocation(world, x.doubleValue(), y.doubleValue(), z.doubleValue(),
                        yaw.floatValue(), pitch.floatValue()));
            }
        }
    }

    private void persist() {
        FileConfiguration cfg = new YamlConfiguration();
        cfg.set("names", new ArrayList<>(issuedNames));
        List<Map<String, Object>> list = new ArrayList<>();
        loadLocations.forEach((name, loc) -> {
            Map<String, Object> m = new LinkedHashMap<>();
            m.put("name", name);
            m.put("world", loc.world());
            m.put("x", loc.x());
            m.put("y", loc.y());
            m.put("z", loc.z());
            m.put("yaw", (double) loc.yaw());
            m.put("pitch", (double) loc.pitch());
            list.add(m);
        });
        cfg.set("locations", list);
        try {
            cfg.save(getFile());
        } catch (IOException e) {
            plugin.getLogger().severe("Failed to save load locations!");
        }
    }

    public void addIssuedName(String name) {
        if (issuedNames.add(name)) persist();
    }

    public boolean isIssuedName(String name) {
        return issuedNames.contains(name);
    }

    public void set(String name, Location loc) {
        loadLocations.put(name, new LoadLocation(loc.getWorld().getName(), loc.getX(), loc.getY(), loc.getZ(),
                loc.getYaw(), loc.getPitch()));
        persist();
    }

    public Location get(String name) {
        LoadLocation loc = loadLocations.get(name);
        if (loc == null) return null;
        World world = Bukkit.getWorld(loc.world());
        if (world == null) return null;
        return new Location(world, loc.x(), loc.y(), loc.z(), loc.yaw(), loc.pitch());
    }
}

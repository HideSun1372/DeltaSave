package com.hidesun1372.deltasave.commands;

import com.hidesun1372.deltasave.managers.LoadLocationManager;
import com.hidesun1372.deltasave.managers.SaveManager;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jspecify.annotations.NonNull;

public class SetLoadLocCommand implements CommandExecutor {
    private final SaveManager saveManager;
    private final LoadLocationManager loadLocationManager;

    public SetLoadLocCommand(SaveManager saveManager, LoadLocationManager loadLocationManager) {
        this.saveManager = saveManager;
        this.loadLocationManager = loadLocationManager;
    }

    @Override
    public boolean onCommand(@NonNull CommandSender sender, @NonNull Command cmd, @NonNull String label, String @NonNull [] args) {
        if (!(sender instanceof Player p)) {
            sender.sendMessage("§cOnly players can use this command!");
            return true;
        }
        if (!p.hasPermission("deltasave.admin")) {
            p.sendMessage("§cYou don't have permission to use this command!");
            return true;
        }

        String joined = String.join(" ", args).trim();
        if (joined.length() < 2 || !joined.startsWith("\"") || joined.indexOf('"', 1) != joined.length() - 1) {
            p.sendMessage("§cUsage: /setloadloc \"<location name>\"");
            return true;
        }
        String locationName = joined.substring(1, joined.length() - 1).trim();

        if (!saveManager.hasSaveBlockName(locationName) && !loadLocationManager.isIssuedName(locationName)) {
            p.sendMessage(SaveManager.PREFIX + "§cNo Save Block named \"§f" + locationName
                    + "§c\" exists. Create one with /givesaveblock first.");
            return true;
        }

        loadLocationManager.set(locationName, p.getLocation());
        p.sendMessage(SaveManager.PREFIX + "§aLoad location for \"§f" + locationName + "§a\" set to your position!");
        return true;
    }
}

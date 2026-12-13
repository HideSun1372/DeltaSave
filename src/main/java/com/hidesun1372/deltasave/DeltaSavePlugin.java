package com.hidesun1372.deltasave;

import com.hidesun1372.deltasave.commands.*;
import com.hidesun1372.deltasave.guis.CheckGui;
import com.hidesun1372.deltasave.guis.SaveMenuGui;
import com.hidesun1372.deltasave.guis.StorageGui;
import com.hidesun1372.deltasave.managers.LoadLocationManager;
import com.hidesun1372.deltasave.managers.SaveManager;
import com.hidesun1372.deltasave.managers.StorageManager;
import org.bukkit.plugin.java.JavaPlugin;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.inventory.InventoryHolder;
import java.util.Objects;


public class DeltaSavePlugin extends JavaPlugin {

    private static DeltaSavePlugin instance;

    private SaveManager saveManager;

    @Override
    public void onEnable() {
        instance = this;
        saveDefaultConfig();
        Bukkit.getConsoleSender().sendMessage(Component.text("============================").color(NamedTextColor.GRAY));
        Bukkit.getConsoleSender().sendMessage(Component.text("* ").color(NamedTextColor.DARK_PURPLE).append(Component.text("The POWER is being restored...").color(NamedTextColor.LIGHT_PURPLE)));
        this.saveManager = new SaveManager(this);
        saveManager.startScanTask();
        Bukkit.getConsoleSender().sendMessage(Component.text("  Save Manager:   ").color(NamedTextColor.YELLOW).append(Component.text("Loaded!").color(NamedTextColor.WHITE)));

        StorageManager storageManager = new StorageManager(this);
        saveManager.setStorageManager(storageManager);
        LoadLocationManager loadLocationManager = new LoadLocationManager(this);
        saveManager.setLoadLocationManager(loadLocationManager);
        SaveMenuGui saveMenuGui = new SaveMenuGui(this, saveManager);
        CheckGui checkGui = new CheckGui(saveManager, saveMenuGui);
        StorageGui storageGui = new StorageGui(this, storageManager);
        saveMenuGui.setCheckGui(checkGui);
        saveMenuGui.setStorageGui(storageGui);
        storageGui.setSaveMenuGui(saveMenuGui);
        saveManager.setSaveMenuGui(saveMenuGui);
        getServer().getPluginManager().registerEvents(saveManager, this);
        getServer().getPluginManager().registerEvents(saveMenuGui, this);
        getServer().getPluginManager().registerEvents(checkGui, this);
        getServer().getPluginManager().registerEvents(storageGui, this);
        Bukkit.getConsoleSender().sendMessage(Component.text("  Listeners:      ").color(NamedTextColor.YELLOW).append(Component.text("Loaded!").color(NamedTextColor.WHITE)));

        Objects.requireNonNull(getCommand("save")).setExecutor(new SaveCommand(saveManager));
        Objects.requireNonNull(getCommand("load")).setExecutor(new LoadCommand(saveManager));
        Objects.requireNonNull(getCommand("deletesave")).setExecutor(new DeleteSaveCommand(saveManager));
        Objects.requireNonNull(getCommand("saveinfo")).setExecutor(new SaveInfoCommand(saveManager));
        Objects.requireNonNull(getCommand("givesaveblock")).setExecutor(new GiveSaveBlockCommand(this, loadLocationManager));
        Objects.requireNonNull(getCommand("setdefaultspawn")).setExecutor(new SetDefaultSpawnCommand(saveManager));
        Objects.requireNonNull(getCommand("togglebeacongui")).setExecutor(new ToggleBeaconGuiCommand(saveManager));
        Objects.requireNonNull(getCommand("storage")).setExecutor(new StorageCommand(storageGui));
        Objects.requireNonNull(getCommand("scannow")).setExecutor(new ScanNowCommand(saveManager));
        Objects.requireNonNull(getCommand("invissave")).setExecutor(new InvisSaveCommand(saveManager));
        Objects.requireNonNull(getCommand("setloadloc")).setExecutor(new SetLoadLocCommand(saveManager, loadLocationManager));
        Bukkit.getConsoleSender().sendMessage(Component.text("  Commands:       ").color(NamedTextColor.YELLOW).append(Component.text("Loaded!").color(NamedTextColor.WHITE)));

        Bukkit.getConsoleSender().sendMessage(Component.text("* ").color(NamedTextColor.DARK_PURPLE).append(Component.text("The PLUGIN has successfully initialized.").color(NamedTextColor.LIGHT_PURPLE)));
        Bukkit.getConsoleSender().sendMessage(Component.text("* ").color(NamedTextColor.DARK_PURPLE)
                .append(Component.text("DeltaSave ").color(NamedTextColor.LIGHT_PURPLE)
                        .append(Component.text("v" + getPluginMeta().getVersion() + " ").color(NamedTextColor.GOLD)
                                .append(Component.text("- Ready!").color(NamedTextColor.LIGHT_PURPLE)))));

        if (getServer().getPluginManager().getPlugin("LuckPerms") == null
                && getServer().getPluginManager().getPlugin("UltraPermissions") == null) {
            getLogger().warning("LuckPerms or UltraPermissions does not exist on this server, it is recommended to add them to control DeltaSave permissions.");
        } else {
            if (getServer().getPluginManager().getPlugin("LuckPerms") != null
                    && getServer().getPluginManager().getPlugin("UltraPermissions") == null) {
                Bukkit.getConsoleSender().sendMessage(Component.text("Using ")
                        .append(Component.text("LuckPerms ", NamedTextColor.GREEN)
                                .append(Component.text("for permissions! "))));
            } else if (getServer().getPluginManager().getPlugin("LuckPerms") == null
                    && getServer().getPluginManager().getPlugin("UltraPermissions") != null) {
                Bukkit.getConsoleSender().sendMessage(Component.text("Using ")
                        .append(Component.text("UltraPermissions ", NamedTextColor.GREEN)
                                .append(Component.text("for permissions!"))));
            } else {
                Bukkit.getConsoleSender().sendMessage(Component.text("You have ")
                        .append(Component.text("BOTH? ", NamedTextColor.RED)
                                .append(Component.text("Why do you need two permissions plugins?!"))));
            }
        }

        Bukkit.getConsoleSender().sendMessage(Component.text("============================").color(NamedTextColor.GRAY));

    }
    public SaveManager getSaveManager() {
        return saveManager;
    }

    public boolean invisSave(Player player) {
        return saveManager.invisSave(player);
    }

    @Override
    public void onDisable() {
        for (Player player : Bukkit.getOnlinePlayers()) {
            InventoryHolder holder = player.getOpenInventory().getTopInventory().getHolder();
            if (holder instanceof SaveMenuGui.SaveMenuHolder
                    || holder instanceof CheckGui.CheckHolder
                    || holder instanceof StorageGui.StorageHolder) {
                player.closeInventory();
            }
        }
        Bukkit.getConsoleSender().sendMessage(Component.text("============================").color(NamedTextColor.GRAY));
        Bukkit.getConsoleSender().sendMessage(Component.text("* ").color(NamedTextColor.DARK_PURPLE).append(Component.text("Saving... ").color(NamedTextColor.LIGHT_PURPLE)));
        Bukkit.getConsoleSender().sendMessage(Component.text("* ").color(NamedTextColor.DARK_PURPLE).append(Component.text("Your progress has been kept. ").color(NamedTextColor.LIGHT_PURPLE)));
        Bukkit.getConsoleSender().sendMessage(Component.text("* ").color(NamedTextColor.DARK_PURPLE).append(Component.text("See you again. ").color(NamedTextColor.LIGHT_PURPLE)));
        Bukkit.getConsoleSender().sendMessage(Component.text("* ").color(NamedTextColor.DARK_PURPLE)
                .append(Component.text("DeltaSave ").color(NamedTextColor.LIGHT_PURPLE)
                        .append(Component.text("v" + getPluginMeta().getVersion() + " ").color(NamedTextColor.GOLD)
                                .append(Component.text("- Disabled. ").color(NamedTextColor.LIGHT_PURPLE)))));
        Bukkit.getConsoleSender().sendMessage(Component.text("============================").color(NamedTextColor.GRAY));
    }

    public static DeltaSavePlugin getInstance() { return instance; }
}
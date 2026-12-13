package com.hidesun1372.deltasave.commands;

import com.hidesun1372.deltasave.managers.SaveManager;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jspecify.annotations.NonNull;

public class InvisSaveCommand implements CommandExecutor {
    private final SaveManager saveManager;
    public InvisSaveCommand(SaveManager saveManager) { this.saveManager = saveManager; }

    @Override
    public boolean onCommand(@NonNull CommandSender sender, @NonNull Command cmd, @NonNull String label, String @NonNull [] args) {
        if (!sender.hasPermission("deltasave.admin")) {
            sender.sendMessage("§cYou don't have permission to use this command!");
            return true;
        }
        if (args.length != 1) return false;

        Player target = Bukkit.getPlayer(args[0]);
        if (target == null) { sender.sendMessage("§cPlayer not found!"); return true; }

        boolean saved = saveManager.invisSave(target);
        if (!target.equals(sender)) {
            sender.sendMessage(SaveManager.PREFIX + (saved
                    ? "§aSilently saved game for " + target.getName() + "."
                    : "§cCould not save game for " + target.getName() + "."));
        }
        return true;
    }
}

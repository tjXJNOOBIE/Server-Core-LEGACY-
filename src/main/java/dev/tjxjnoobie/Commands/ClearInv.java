package dev.tjxjnoobie.Commands;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import dev.tjxjnoobie.MSGManager;

public class ClearInv implements CommandExecutor {

	MSGManager msg = new MSGManager();

	public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
		if (cmd.getName().equalsIgnoreCase("clearinv")) {
			if (!(sender instanceof Player)) {
				sender.sendMessage(msg.noplayer);
			} else {
				if (sender.hasPermission("Server.clearinv")) {
					Player player = (Player) sender;
					player.getInventory().clear();
					player.getInventory().setArmorContents(null);
					player.sendMessage(msg.prefix + "You cleared your inventory!");
				}
			}
		}
		return true;
	}

}

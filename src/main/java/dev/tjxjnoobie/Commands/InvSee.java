package dev.tjxjnoobie.Commands;

import dev.tjxjnoobie.Main;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class InvSee implements CommandExecutor {
	
	
	public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
		Player tplayer = Bukkit.getServer().getPlayer(args[0]);
		Player player = (Player) sender;
		if(sender.hasPermission("Server.invsee")) {
			if(args.length == 0) {
				sender.sendMessage(Main.getPrefix() +" Need a name");
				return true;
			}
			if(args.length==1) {
				if(sender.hasPermission("Server.invsee")) {
					player.openInventory(tplayer.getInventory());
					sender.sendMessage(Main.getPrefix() + " Showing inventory for " + tplayer.getDisplayName());
					return true;
				}
				// Make clickable inv event in the future
			}
		}
		return false;
	}

}

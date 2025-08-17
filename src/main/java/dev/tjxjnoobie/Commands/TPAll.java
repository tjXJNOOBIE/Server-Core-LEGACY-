package dev.tjxjnoobie.Commands;

import dev.tjxjnoobie.Main;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class TPAll implements CommandExecutor {
	
	public boolean onCommand(CommandSender sender, Command cmd, String label,
			String[] args) {
		Player player = (Player) sender;
		for(Player ap : Bukkit.getOnlinePlayers()) {
			if(sender.hasPermission("Server.srmod")) {
			ap.teleport(player.getLocation());
		}
			sender.sendMessage(Main.getPrefix() +"Teleported all players to you");

		}
		
		return false;
	}
}
	
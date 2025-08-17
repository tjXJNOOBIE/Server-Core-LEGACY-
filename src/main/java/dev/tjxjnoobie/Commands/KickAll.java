package dev.tjxjnoobie.Commands;

import dev.tjxjnoobie.Main;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class KickAll implements CommandExecutor{
	
	
	
	public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
		if(sender.hasPermission("Server.admin")){
		for(Player ap : Bukkit.getOnlinePlayers()) {
			if(!ap.hasPermission("Server.mod") || !ap.hasPermission("Server.admin") || !ap.hasPermission("Server.srmod")) { 
			ap.kickPlayer(Main.getPrefix() + "All defualt members we're kicked from the server");
			sender.sendMessage(Main.getPrefix() + "All players were kicked from the server");
		}
		}
		return false;
	}
		return false;
	}
}




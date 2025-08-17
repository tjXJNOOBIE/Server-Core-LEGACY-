package dev.tjxjnoobie.Commands;

import dev.tjxjnoobie.Main;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;

public class Port implements CommandExecutor {

	public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
		if(sender.hasPermission("Server.admin")) {
			
		sender.sendMessage(Main.getPrefix() + "Port of this server is �d" + Bukkit.getPort());
		}else{
			sender.sendMessage(Main.getPrefix() + "�4No permission");
		{
		}
			
	}
		return false;
	}

}
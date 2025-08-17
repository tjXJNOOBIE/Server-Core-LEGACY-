package dev.tjxjnoobie.Commands;

import dev.tjxjnoobie.Main;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class TP implements CommandExecutor {
	
	@SuppressWarnings("deprecation")
	public boolean onCommand(CommandSender sender, Command cmd, String label,
			String[] args) {
		Player player = (Player ) sender;
		Player tplayer = Bukkit.getServer().getPlayer(args[0]);

		if(!(sender instanceof Player)) {
			sender.sendMessage("�cError�4> You must be a player to register this command.");
			return true;
		}
			if((sender instanceof Player)) {
				if(args.length == 0) {
					if(player.hasPermission("Server.srmod")) {
					sender.sendMessage("�4Error�c> �4Need a name");
					return true;
				}
				}
				if(args.length == 1) {
					if(player.hasPermission("Server.srmod")) {
					player.teleport(tplayer.getLocation());
					sender.sendMessage(Main.getPrefix() + "Teleported to " + tplayer.getDisplayName());
					return true;
					}
				

				
			}
			
		

	}
			return false;
	}
}
	


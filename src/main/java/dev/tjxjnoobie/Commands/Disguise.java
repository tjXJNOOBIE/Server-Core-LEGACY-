package dev.tjxjnoobie.Commands;

import dev.tjxjnoobie.Main;

import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class Disguise implements CommandExecutor{
	
	public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
	Player player = (Player) sender;
	String playeruuid = player.getUniqueId().toString();
	if(sender.hasPermission("Server.disguise") && dev.tjxjnoobie.API.Disguise.isDisguised(player) == false) {
		dev.tjxjnoobie.API.Disguise.setDisguised(1,playeruuid);
		dev.tjxjnoobie.API.Disguise.setDisguiseName(player, playeruuid);
		return true;
	}
	if(sender.hasPermission("Server.disguise") && dev.tjxjnoobie.API.Disguise.isDisguised(player) == true) {
		sender.sendMessage(Main.getPrefix() + ChatColor.RED+"You are already disguised." );
		return true;
	}
		return false; 
	}

}




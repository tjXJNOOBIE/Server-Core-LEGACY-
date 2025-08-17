package dev.tjxjnoobie.Commands;

import dev.tjxjnoobie.API.Disguise;
import dev.tjxjnoobie.Main;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class UnDisguise implements CommandExecutor {

	public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
	Player player = (Player) sender;
	String playeruuid = player.getUniqueId().toString();
	if(sender.hasPermission("Server.disguise") && Disguise.isDisguised(player) == true) {
		sender.sendMessage(Main.getPrefix() + "You have been undisguised");
		Disguise.setDisguised(0,playeruuid);
		Disguise.removeDisguiseName(player, playeruuid);
		return true;
	}
	if(sender.hasPermission("Server.disguise") && Disguise.isDisguised(player) == false) {
		sender.sendMessage(Main.getPrefix() + "You are not disguised");
	}
		return false; 
	}

}




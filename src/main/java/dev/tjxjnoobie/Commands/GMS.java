package dev.tjxjnoobie.Commands;

import dev.tjxjnoobie.Main;

import org.bukkit.ChatColor;
import org.bukkit.GameMode;
import org.bukkit.Sound;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class GMS implements CommandExecutor {
	
	public boolean onCommand(CommandSender sender, Command cmd, String lable, String[] args) {
		if(!(sender instanceof Player)) {
			sender.sendMessage("�4Error�c> You must be a player to register this command.");
			return true;
		}
		
		if((sender instanceof Player)) {
			Player player = (Player) sender;
		if(args.length == 0)
			if(player.hasPermission("Server.admin"))
			player.setGameMode(GameMode.SURVIVAL);
			player.sendMessage(Main.getPrefix() + "Set gamemode to �csurvival");
			player.playSound(player.getLocation(), Sound.ANVIL_USE, 10, 10);
			if(!player.hasPermission("Server.admin")) {
				sender.sendMessage(Main.getPrefix() + ChatColor.RED +"You dont have permission to perform this command.");
				return true;
			}


	


			
			
		
	}
		return false;	
	}
}
	



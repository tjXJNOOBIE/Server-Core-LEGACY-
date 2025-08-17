package dev.tjxjnoobie.Commands;

import dev.tjxjnoobie.Main;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class TPHere implements CommandExecutor {
	
	
	
	
	
	
	public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
		Player player =(Player) sender;
		Player tplayer = Bukkit.getServer().getPlayer(args[0]);
		if(sender.hasPermission("Server.srmod")) {
			if(args.length==0){
				sender.sendMessage(Main.getPrefix() + "Need a name");
				return true;
			}
			if(args.length==1){
			tplayer.teleport(player.getLocation());
			player.sendMessage(Main.getPrefix() +"�7Teleported " + tplayer.getDisplayName() + " �7to you");
			tplayer.sendMessage(Main.getPrefix() + "Teleported to " + player.getDisplayName() + " by " + player.getDisplayName());
			return true;
		}
		}
		return false;
	}

}



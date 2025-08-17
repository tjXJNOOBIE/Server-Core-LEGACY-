package dev.tjxjnoobie.Commands;

import java.util.ArrayList;
import java.util.List;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import main.java.me.tjxjnoobie.MSGManager;
import dev.tjxjnoobie.Main;

public class Fly implements CommandExecutor {
	
	MSGManager msg = new MSGManager();
	List<String> flytoggler = new ArrayList<String>();

	public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
	if(!(sender instanceof Player)) {
		sender.sendMessage("�cError�4> You must be a player to register this command.");
		return true;
	}

	if((sender instanceof Player)) {
		Player player = (Player) sender;
		if(args.length == 0) {
			if(sender.hasPermission("Server.admin")) {
				if (flytoggler.contains(player.getName())) {
			player.setAllowFlight(false);
			player.setFlying(false);
			flytoggler.remove(player.getName());
			sender.sendMessage(Main.getPrefix()+"Toggling fly-mode �coff");
			return true;
			}
				
			player.setAllowFlight(true);
			player.setFlying(true);
			flytoggler.add(player.getName());
			sender.sendMessage(Main.getPrefix() + "Toggling fly-mode �aon");
			return true;
		}
		if(args.length == 1){
			Player tplayer = Bukkit.getServer().getPlayer(args[0]);
				if(sender.hasPermission("Server.admin")) {
					if(flytoggler.contains(tplayer.getName())) {
				tplayer.setAllowFlight(true);
				tplayer.setFlying(true);
				flytoggler.add(tplayer.getName());
				sender.sendMessage(Main.getPrefix() + "Enabled fly for" + tplayer.getName());
				tplayer.sendMessage(Main.getPrefix() + "�7Fly �agranted");
				return true; 
			}
					tplayer.setAllowFlight(false);
					tplayer.setFlying(false);
					flytoggler.remove(tplayer.getName());
					sender.sendMessage(Main.getPrefix() + "Disabled fly for " + tplayer.getDisplayName());
					tplayer.sendMessage(Main.getPrefix() + "�7Fly �cdenied");
					return true;
			}
		}
		
	}


	return false;
}
	return false;
	}
}





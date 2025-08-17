package dev.tjxjnoobie.Commands;

import dev.tjxjnoobie.Main;

import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class SilentJoin implements CommandExecutor{
	
	
	public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
		if (!(sender instanceof Player)) {
			sender.sendMessage(Main.getPrefix() + "You are not a player");
			return false;
		}
				Player player = (Player) sender;
				String playeruuid = player.getUniqueId().toString();

					if(args.length == 0 && sender.hasPermission("Server.diamond")) {
						if (dev.tjxjnoobie.API.SilentJoin.canSilentJoin(playeruuid) == true) {
							dev.tjxjnoobie.API.SilentJoin.setSilentJoin(0,playeruuid);
						player.sendMessage(Main.getPrefix() + "You have toggled off silent join");
						return true;
						}
						if(dev.tjxjnoobie.API.SilentJoin.canSilentJoin(playeruuid) == false)
						dev.tjxjnoobie.API.SilentJoin.setSilentJoin(1,playeruuid);
					    player.sendMessage(Main.getPrefix() + "You have toggled on silent join");	
						return true;
					}
					if(!sender.hasPermission("Server.diamond")) {
					sender.sendMessage(Main.getPrefix() +  ChatColor.RED +"You don't have permission to perform this command.");	
					return true;
	}
					if(args.length > 0) {
						sender.sendMessage(Main.getPrefix() +ChatColor.RED + "Too many arguments!");
						return true;
					}
				
			
		

	return true;
}

}



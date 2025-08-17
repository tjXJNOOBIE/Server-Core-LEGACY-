package dev.tjxjnoobie.Commands;

import main.java.me.tjxjnoobie.MSGManager;
import dev.tjxjnoobie.Main;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class Heal implements CommandExecutor {

	@SuppressWarnings("deprecation")
	public boolean onCommand(CommandSender sender, Command cmd, String arg, String[] args) {
		if (!(sender instanceof Player)) {
			sender.sendMessage("�4You must be a player to register this command.");
			return true;
		}
		if ((sender instanceof Player)) {
			if ((sender.hasPermission("Server.heal"))) {
				Player player = (Player) sender;
				player.setHealth(20);
				player.setFoodLevel(20);
				player.setFireTicks(0);
				player.sendMessage(Main.getPrefix() + "You have been healed");
			} else {
				MSGManager msg = new MSGManager();
				sender.sendMessage(msg.noperm);
			}
			return true;
		}
		if (args.length >= 1) {
				Player tplayer = Bukkit.getServer().getPlayer(args[0]);
				tplayer.setHealth(20);
				tplayer.setFoodLevel(20);
				tplayer.setFireTicks(0);
				tplayer.sendMessage(Main.getPrefix() + "You have been healed");
				sender.sendMessage(Main.getPrefix() + "Healed " + tplayer.getDisplayName());
				return true;
			} else {
				sender.sendMessage(Main.getPrefix() + "That player is currently not online!");
			}
		
		return false;
	}

}

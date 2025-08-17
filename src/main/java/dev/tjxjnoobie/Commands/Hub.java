package dev.tjxjnoobie.Commands;

import java.util.Random;

import dev.tjxjnoobie.Main;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class Hub implements CommandExecutor {
	
	public boolean onCommand(CommandSender sender, Command cmd, String arg, String[] args) {
		Player player = (Player) sender;
		Random rand = new Random();
		int i = rand.nextInt(2);
		if(i == 0){
		Main.sendToServer(player, "lobby", Main.getPlugin());
		return true;
	}
		if(i == 1) {
		Main.sendToServer(player, "lobby2", Main.getPlugin());
		return true;
	}
		return false;

}
}

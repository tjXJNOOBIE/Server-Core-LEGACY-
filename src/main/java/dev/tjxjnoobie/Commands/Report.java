package dev.tjxjnoobie.Commands;

import dev.tjxjnoobie.API.MySQL;
import dev.tjxjnoobie.Stats.stats;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import com.google.common.io.ByteArrayDataOutput;
import com.google.common.io.ByteStreams;

import dev.tjxjnoobie.Main;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

import net.md_5.bungee.api.ChatColor;

public class Report implements CommandExecutor {
	
	Main plugin;
	
	public static List<Player> ReportingAlertPlayer = new ArrayList<Player>();
	
	public Report(Main PassedPlugin) {
		plugin = PassedPlugin;
	}

	

	@Override
	public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {

		int ReportID = ThreadLocalRandom.current().nextInt(10000000, 99999999 + 1);
  
		
		Boolean FoundPlayer = false;
		
			if(sender instanceof Player){
				Player user = (Player) sender;
				if(args.length >= 1){
					
					stats.GetPlayerList();
					for(String SelectedPlayerReal: Main.OnlinePlayerListNAME){
						Bukkit.broadcastMessage(SelectedPlayerReal);
						if(SelectedPlayerReal.equalsIgnoreCase(args[0])){
							FoundPlayer = true;
							stats.ResetPlayerList();
							
					
						String details = "";
					   for(int i = 1; i != args.length; i++)
						   details += args[i] + " ";

		             
					
						
						MySQL.update("INSERT INTO ServerReport (`id`, `uuid`, `reportuuid` , `details` , `type`) VALUES ('" + ReportID + "', '" + user.getUniqueId() + "', '" + stats.UUIDfromPlayerName(args[0]) + "', '" + details + "', '" + "player" + "');");
						
						
						
						
						stats.GetPlayerList();
						
							
						user.sendMessage(ChatColor.GREEN + "The report has been recorded. A Moderator will look into it.");
							for(String SelectedPlayer: Main.OnlinePlayerListReportSender){
								
									ByteArrayDataOutput out = ByteStreams.newDataOutput();
									out.writeUTF("Message");
									out.writeUTF(SelectedPlayer);
									out.writeUTF("" + ChatColor.RED + ChatColor.BOLD + user.getName() + " has sent a Player report against " + args[0] + " ! Details: https://report.unixity.co/" + ReportID);
									user.sendPluginMessage(plugin, "BungeeCord", out.toByteArray());
									

							}

						
						stats.ResetPlayerList();
						return true;
						
						
						}
					}

							user.sendMessage(ChatColor.RED + "Could not find " + args[0]);
							user.sendMessage(ChatColor.RED +  "Parameters: /report (player username) (report message)"); 
							return false;

					
				}else{
					user.sendMessage(ChatColor.RED +  "Invalid Parameters: /report (player username) (report message)"); 
				}
				
				
			}else{
				sender.sendMessage("This Command is for Players to report bugs and players.");
			}
		
		
			return false;
	}

	

}

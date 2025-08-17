package dev.tjxjnoobie.Events;

import dev.tjxjnoobie.API.SilentJoin;
import dev.tjxjnoobie.Stats.stats;
import dev.tjxjnoobie.API.Disguise;
import dev.tjxjnoobie.Main;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerKickEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.scheduler.BukkitScheduler;

import ru.tehkode.permissions.PermissionUser;
import ru.tehkode.permissions.bukkit.PermissionsEx;

public class JoinEvent implements Listener {
	
	
	
	@SuppressWarnings("deprecation")
	@EventHandler
	public void onJoin(PlayerJoinEvent e) {
		final Player player = e.getPlayer();
		
		//Used for main.java.savagecoder.Stats!
		if(stats.PlayerJoinedBefore(player)){
			//They have joined before update information
			//THIS PUTS A 1 SECONDS DELAY!
			Main.getPlugin().getServer().getScheduler().scheduleSyncDelayedTask(Main.getPlugin(), new Runnable() {
				public void run() { 
					stats.PlayerJoinUpdate(player);
				}
			}, 20L);
		}else{
			//They have not Joined Before create information
			stats.CreatePlayerData(player);
		}
		
		
		final String playeruuid = player.getUniqueId().toString();
		String playerusername = player.getName();
		ChatEvent.spamHash.remove(player);
		PermissionUser user = PermissionsEx.getUser(player);
		Disguise.createPlayer(playerusername, playeruuid);
	if(user.inGroup("diamond")) {
		player.setDisplayName("�b" + player.getName());
		player.setPlayerListName("�b" + player.getName());
		return;
	}
	if(user.inGroup("owner")) {
		player.setDisplayName(ChatColor.DARK_RED + "" + ChatColor.BOLD + player.getName());
		player.setPlayerListName(player.getDisplayName());		
		return;
	}
	if(user.inGroup("admin")) {
		player.setDisplayName(ChatColor.DARK_RED + ""+ChatColor.BOLD +player.getName());
		player.setPlayerListName(ChatColor.DARK_RED +""+ChatColor.BOLD+ player.getName());
		return;
	}
	if(user.inGroup("srmod")) {
		player.setDisplayName(ChatColor.DARK_RED + player.getName());
		player.setPlayerListName(ChatColor.DARK_RED + player.getName());
		return;
	}
	if(user.inGroup("mod")) {
		player.setDisplayName("�c" + player.getName());
		player.setPlayerListName("�c" + player.getName());
		return;
	}
	if(user.inGroup("SrAdmin")) {
		player.setDisplayName("�4�l" + player.getName());
		player.setPlayerListName("�4�l" + player.getName());
		return;
	}
	if(user.inGroup("gold")) {
		player.setDisplayName(ChatColor.GOLD + player.getName());
		player.setPlayerListName(ChatColor.GOLD + player.getName());
		return;
	}
	if(user.inGroup("iron")) {
		player.setDisplayName(ChatColor.GRAY + player.getName());
		player.setPlayerListName(ChatColor.GRAY + player.getName());
		return;
	}
	if(user.inGroup("vip")) {
		player.setDisplayName(ChatColor.DARK_PURPLE + player.getName());
		player.setPlayerListName(ChatColor.DARK_PURPLE + player.getName());
		return;
	}
	if(user.inGroup("default")) {
		e.setJoinMessage(null);
		player.setDisplayName(ChatColor.BLUE + player.getName());
		player.setPlayerListName(ChatColor.BLUE  + player.getName());
		return;
	}
	if(user.inGroup("Builder")) {
		e.setJoinMessage(null);
		player.setDisplayName(ChatColor.GREEN + player.getName());
		player.setPlayerListName(ChatColor.GREEN  + player.getName());
		return;
}	
	if(user.inGroup("developer")) {
		if(player.getDisplayName().equals("tjXJNOOBIE")) {
		e.setJoinMessage(null);
		player.setDisplayName(ChatColor.DARK_RED + "" + ChatColor.BOLD + "t" + ChatColor.RED + "" + ChatColor.BOLD + "j" + ChatColor.YELLOW + "" + ChatColor.BOLD + "X" + ChatColor.GOLD + "" + ChatColor.BOLD + "J" + ChatColor.DARK_GREEN + "" + ChatColor.BOLD + "N" + ChatColor.GREEN + ChatColor.BOLD + "O" + ChatColor.DARK_AQUA + ChatColor.BOLD + "O" + ChatColor.AQUA + "" + ChatColor.BOLD+ "B" + ChatColor.LIGHT_PURPLE + "" + ChatColor.BOLD + "I" + ChatColor.DARK_RED + "" + ChatColor.BOLD + "E");
		player.setPlayerListName(player.getDisplayName());
		return;
		}
		if(player.getName().equals("6ae")) {
		player.setDisplayName(ChatColor.DARK_RED + "" + ChatColor.BOLD + "6" + ChatColor.RED + "" + ChatColor.BOLD + "a" + ChatColor.YELLOW + "" + ChatColor.BOLD + "e");
		player.setPlayerListName(player.getDisplayName());	
		return;
		}
		if(player.getName().equalsIgnoreCase("S3BAS")) {
			player.setDisplayName(ChatColor.DARK_RED + "" + ChatColor.BOLD + "S" + ChatColor.RED + "" + ChatColor.BOLD + "3" + ChatColor.YELLOW + "" + ChatColor.BOLD + "B"+ ChatColor.GOLD + "" + ChatColor.BOLD + "a" + ChatColor.DARK_GREEN + "" + ChatColor.BOLD + "s");
			player.setPlayerListName(player.getDisplayName());	
			return;
			}
		if(player.getName().equals("techwizmatt")) {
			player.setDisplayName(ChatColor.DARK_RED + "" + ChatColor.BOLD + "t" + ChatColor.RED + "" + ChatColor.BOLD + "e" + ChatColor.YELLOW + "" + ChatColor.BOLD + "c" + ChatColor.GOLD + "" + ChatColor.BOLD + "h" + ChatColor.DARK_GREEN + "" + ChatColor.BOLD + "w" + ChatColor.GREEN + ChatColor.BOLD + "i" + ChatColor.DARK_AQUA + ChatColor.BOLD + "z" + ChatColor.AQUA + "" + ChatColor.BOLD+ "m" + ChatColor.LIGHT_PURPLE + "" + ChatColor.BOLD + "a" + ChatColor.DARK_RED + "" + ChatColor.BOLD + "t" + ChatColor.RED + "" +ChatColor.BOLD + "t");
			player.setPlayerListName(player.getDisplayName());	
			return;
			}
		if(SilentJoin.canSilentJoin(playeruuid) == true) {
			e.setJoinMessage(null);
		}
		if(Disguise.isDisguised(player) == true) {
		      BukkitScheduler scheduler = Bukkit.getServer().getScheduler();
		        scheduler.runTaskLater(Main.getPlugin(), new Runnable() {
		            @SuppressWarnings("deprecation")
					@Override
		            public void run() {

		            	player.setDisplayName(Disguise.getDisguiseName(playeruuid));
		    			player.setPlayerListName(Disguise.getDisguiseName(playeruuid));
		    			player.sendMessage(Main.getPrefix() + "Your disguise name is now " + Disguise.getDisguiseName(playeruuid));
		    			player.sendMessage(Main.getPrefix() + "To undisguise use " + ChatColor.YELLOW + "/ud");
		            	}

		            
		            	            
		        },20 * 3);
		    
			
		
		if(Disguise.isDisguised(player) == false) {
			Disguise.removeDisguiseName(player, playeruuid);
			Disguise.setDisguised(0, playeruuid);

		}
		}
	}
	}
	
	//BECAUSE IM LAZY RIGHT NOW
	
	@EventHandler
	public void onPlayerQuit(PlayerQuitEvent quitEvent){
		Player user = quitEvent.getPlayer();
		stats.PlayerQuitUpdate(user);
	}
	@EventHandler
	public void onPlayerKick(PlayerKickEvent kickEvent){
		Player user = kickEvent.getPlayer();
		stats.PlayerQuitUpdate(user);
	}
	
	
}
		
	
		


	





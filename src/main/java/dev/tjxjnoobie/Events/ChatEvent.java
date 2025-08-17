package dev.tjxjnoobie.Events;

import java.util.HashMap;

import dev.tjxjnoobie.Main;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.AsyncPlayerChatEvent;

import ru.tehkode.permissions.bukkit.PermissionsEx;

public class ChatEvent implements Listener {
	
	
	@SuppressWarnings({ "unchecked", "rawtypes" })
	public static HashMap<Player, Player> spamHash = new HashMap();
	

	@EventHandler
	public void onChat(AsyncPlayerChatEvent e) {
		final Player player = e.getPlayer();
	if(spamHash.containsKey(player)){
		e.setCancelled(true);
		player.sendMessage(Main.getPrefix() + "�cPlease wait 2 seconds in between chat messages");
		return;
	}
	if(!spamHash.containsKey(player)) {
		e.setCancelled(false);
		Bukkit.getScheduler().scheduleSyncDelayedTask(Main.getPlugin(), new Runnable() {
			public void run() {
				if(spamHash.containsKey(player)) {
				spamHash.remove(player);
			}
			}
		},20);
	}
	}



	
	
	
	@SuppressWarnings("deprecation")
	public String getChatColor(Player player) {
		String name = player.getName();
		String[] arrayOfString;
		if ((arrayOfString = PermissionsEx.getUser(player).getGroupNames()).length != 0) {
			String groups = arrayOfString[0];
			if (groups.contains("mod")) {
				return ChatColor.AQUA + "";
			}
			if (groups.contains("srmod")) {
				return ChatColor.AQUA + "";
			}
			if (groups.contains("admin")) {
				return ChatColor.AQUA + "";
			}
			if (groups.contains("iron")) {
				return ChatColor.GRAY + "";
			}
			if (groups.contains("gold")) {
				return ChatColor.GRAY + "";
			}
			if (groups.contains("diamond")) {
				return ChatColor.RED + "";
			}
			if (groups.contains("owner")) {
				return ChatColor.AQUA + "" + ChatColor.BOLD;
			}
			if (groups.contains("developer")) {
				return ChatColor.AQUA + "" + ChatColor.BOLD;
			}
			if (groups.contains("vip")) {
				return ChatColor.YELLOW + "";
			}
			if (groups.contains("special")) {
				return ChatColor.GOLD + "";
			}
			return ChatColor.GRAY + "";
		}
		return name;
	}
	
	@SuppressWarnings("deprecation")
	public String getName(Player player) {
		String name = player.getName();
		String[] arrayOfString;
		if ((arrayOfString = PermissionsEx.getUser(player).getGroupNames()).length != 0) {
			String groups = arrayOfString[0];
			if (groups.equals("mod")) {
				return ChatColor.RED + player.getName();
			}
			if (groups.contains("srmod")) {
				return ChatColor.DARK_RED + player.getName();
			}
			if (groups.contains("admin")) {
				return ChatColor.DARK_RED + "" + ChatColor.BOLD + player.getName();
			}
			if (groups.contains("iron")) {
				return ChatColor.GRAY + player.getName();
			}
			if (groups.contains("gold")) {
				return ChatColor.GOLD + player.getName();
			}
			if (groups.contains("diamond")) {
				return ChatColor.AQUA + player.getName();
			}
			if (groups.contains("owner")) {
				return ChatColor.DARK_RED + "" + ChatColor.BOLD + player.getName();
			}
			if (groups.contains("vip")) {
				return ChatColor.DARK_PURPLE + player.getName();
			}
			if (groups.contains("special")) {
				return ChatColor.LIGHT_PURPLE + player.getName();
			}
			return ChatColor.BLUE + player.getName();
		}
		return name;
	}
	

}

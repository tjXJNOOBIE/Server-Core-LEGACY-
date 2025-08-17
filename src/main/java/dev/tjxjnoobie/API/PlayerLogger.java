package dev.tjxjnoobie.API;

import org.bukkit.entity.Player;

public class PlayerLogger {
	
	
	
	
	public static String getUUID(String UUID, Player player) {	
		return player.getUniqueId().toString();
	}
	public static String getPlayerExcatIP(Player player) {
		return player.getAddress().getAddress().getHostAddress();
	}
	public static String getPlayerJoinDate(Player player) {
		return ""+Time.getMonthLang() + " " + Time.getDayOfMonth() + " " + Time.getThisYear()
				 + Time.get12HourClock() +":"+ Time.getMinue() + " ";
	}

}



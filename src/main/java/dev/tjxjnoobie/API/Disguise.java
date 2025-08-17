package dev.tjxjnoobie.API;

import java.io.File;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Random;

import dev.tjxjnoobie.Main;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;

import ru.tehkode.permissions.PermissionUser;
import ru.tehkode.permissions.bukkit.PermissionsEx;

public class Disguise {
		public static String dnames;

	   public static Integer getDisguised(String uuid) {
    	   Integer i = Integer.valueOf(0);
    	      try {
    	    	  
    	        ResultSet rs = MySQL.getResult("SELECT * FROM players WHERE UUID='" + uuid + "'");
    	        if ((rs.next()) && (Integer.valueOf(rs.getInt("DISGUISED")) != null)) {}
    	        i = Integer.valueOf(rs.getInt("DISGUISED"));
    	      }
    	      catch (SQLException e) {
    	        e.printStackTrace();
    	      }
    	    
    	    return i;
    	  }
	   public static String getDisguiseName(String uuid) {
		    try {
		        ResultSet rs = MySQL.getResult("SELECT * FROM players WHERE UUID = '" + uuid + "';");
		        if (rs.next()) {
		          return rs.getString("DISGUISEDNAME").replaceAll("c:", "");
		        }
		      }
		      catch (SQLException e) {
		        e.printStackTrace();
		      }
		      return "Error whlist updating";
		    }
	   
	   public static void setDisguised(int i, String uuid) {
			 MySQL.update("UPDATE players SET DISGUISED='" + i+ "' WHERE UUID='" + uuid + "'");
	   }
	
	public static boolean isDisguised(Player player) {
		String playeruuid = player.getUniqueId().toString();
		if(getDisguised(playeruuid) == 1) {
			return true;
		}
		if(getDisguised(playeruuid) == 0) {
		return false;
		}
		return false;
		}
	
	
	public static void setDisguiseName(Player player, String uuid) {
		    List<String> d = getDisguiseFileConfiguration().getStringList("d-names");
			Random random = new Random();
			int index = random.nextInt(d.size());
			 MySQL.update("UPDATE players SET DISGUISEDNAME='" + ChatColor.BLUE +d.get(index) + "' WHERE UUID='" + uuid + "'");
			 player.sendMessage(Main.getPrefix() + "Your disguise name is now " + getDisguiseName(uuid));
			 player.sendMessage(Main.getPrefix() + "To undisguise use " + ChatColor.YELLOW + "/ud");
			 player.setDisplayName(getDisguiseName(uuid));
			 player.setPlayerListName(getDisguiseName(uuid));
			 player.setCustomName(getDisguiseName(uuid));
			 player.setCustomNameVisible(true);
		     Bukkit.dispatchCommand(Bukkit.getConsoleSender(), 
		    	        "odis " + player.getName() + " player " + getDisguiseName(uuid).replaceAll("�9", ""));
		     return;
				
	}

	public static void removeDisguiseName(Player player, String uuid) {
		 MySQL.update("UPDATE players SET DISGUISEDNAME='" + player.getName() + "' WHERE UUID='" + uuid + "'");
			PermissionUser user = PermissionsEx.getUser(player);
			player.sendMessage(Main.getPrefix() + "You have been undisguised");
		     Bukkit.dispatchCommand(Bukkit.getConsoleSender(), 
		    	        "odis " + player.getName() + " player " + player.getName());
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
			player.setPlayerListName(ChatColor.DARK_RED + player.getName());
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
			player.setDisplayName(ChatColor.BLUE + player.getName());
			player.setPlayerListName(ChatColor.BLUE  + player.getName());
			return;
		}
		if(user.inGroup("Builder")) {
			player.setDisplayName(ChatColor.GREEN + player.getName());
			player.setPlayerListName(ChatColor.GREEN  + player.getName());
			return;
	}	
		if(user.inGroup("developer")) {
			if(player.getName().equals("tjXJNOOBIE")) {
			player.setDisplayName(ChatColor.DARK_RED + "" + ChatColor.BOLD + "t" + ChatColor.RED + "" + ChatColor.BOLD + "j" + ChatColor.YELLOW + "" + ChatColor.BOLD + "X" + ChatColor.GOLD + "" + ChatColor.BOLD + "J" + ChatColor.DARK_GREEN + "" + ChatColor.BOLD + "N" + ChatColor.GREEN + ChatColor.BOLD + "O" + ChatColor.DARK_AQUA + ChatColor.BOLD + "O" + ChatColor.AQUA + "" + ChatColor.BOLD+ "B" + ChatColor.LIGHT_PURPLE + "" + ChatColor.BOLD + "I" + ChatColor.DARK_RED + "" + ChatColor.BOLD + "E");
			player.setPlayerListName(player.getDisplayName());
			return;
			}
			if(player.getName().equals("SavageCoder")) {
			player.setDisplayName(ChatColor.DARK_RED + "" + ChatColor.BOLD + "S" + ChatColor.RED + "" + ChatColor.BOLD + "a" + ChatColor.YELLOW + "" + ChatColor.BOLD + "v" + ChatColor.GOLD + "" + ChatColor.BOLD + "a" + ChatColor.DARK_GREEN + "" + ChatColor.BOLD + "g" + ChatColor.GREEN + ChatColor.BOLD + "e" + ChatColor.DARK_AQUA + ChatColor.BOLD + "C" + ChatColor.AQUA + "" + ChatColor.BOLD+ "o" + ChatColor.LIGHT_PURPLE + "" + ChatColor.BOLD + "d" + ChatColor.DARK_RED + "" + ChatColor.BOLD + "e" + ChatColor.RED + "" + ChatColor.BOLD + "r");
			player.setPlayerListName(player.getDisplayName());	
			return;
			}
			if(player.getName().equals("Skinlesspotato")) {
			player.setDisplayName(ChatColor.DARK_RED + "" + ChatColor.BOLD + "S" + ChatColor.RED + "" + ChatColor.BOLD + "k" + ChatColor.YELLOW + "" + ChatColor.BOLD + "i" + ChatColor.GOLD + "" + ChatColor.BOLD + "n" + ChatColor.DARK_GREEN + "" + ChatColor.BOLD + "l" + ChatColor.GREEN + ChatColor.BOLD + "e" + ChatColor.DARK_AQUA + ChatColor.BOLD + "s" + ChatColor.AQUA + "" + ChatColor.BOLD+ "s" + ChatColor.LIGHT_PURPLE + "" + ChatColor.BOLD + "p" + ChatColor.RED + "" + ChatColor.BOLD + "o" + ChatColor.DARK_RED + "" + ChatColor.BOLD + "t" + ChatColor.RED + "" + ChatColor.BOLD + "a" + ChatColor.YELLOW + "" + ChatColor.BOLD + "t" + ChatColor.GOLD + "" + ChatColor.BOLD + "o" );
			player.setPlayerListName(player.getDisplayName());	
			return;
			}
		 
		}
	}
	// ** START FILE CONFIGURATION  ** \\
	public static File getDisguiseFile() {
		    return new File("plugins/ServerCore", "dnames.yml");
		  }
		  
		  public static FileConfiguration getDisguiseFileConfiguration() {
		    return YamlConfiguration.loadConfiguration(getDisguiseFile());
		  }
		  
		  public static void setStandardDisguise() {
		    FileConfiguration cfg = getDisguiseFileConfiguration();
		    cfg.options().copyDefaults(true);
		    cfg.addDefault("d-names", "f");
}
		  public static void readDisguise() {
			    FileConfiguration cfg = getDisguiseFileConfiguration();
			    dnames = cfg.getString("d-names");
			  }
			
		  // ** END FILE CONFIGURATION ** \\
			 public static boolean playerExists(String uuid) {
				    try {
				    	
				      ResultSet rs = MySQL.getResult("SELECT * FROM players WHERE UUID='" + uuid + "'");
				      if (rs.next()) {
				        return rs.getString("UUID") != null;
				      }
				      return true;
				    }
				    catch (SQLException e) {
				      e.printStackTrace();
				    }
				    return false;
				  }
		  public static boolean playerDoesntExists(String uuid) {
			    try {
			    	
			      ResultSet rs = MySQL.getResult("SELECT * FROM players WHERE UUID='" + uuid + "'");
			      if (rs.next()) {
			        return rs.getString("UUID") == null;
			      }
			      return true;
			    }
			    
			    catch (SQLException e) {
			      e.printStackTrace();
			    }
			    return false;
			  }
		  public static void createPlayer(String username, String uuid) {
			  Player p = Bukkit.getPlayer(username);
			  String playeruuid = p.getUniqueId().toString();
		      if (playerDoesntExists(playeruuid) == true){
		      MySQL.update("INSERT INTO players (UUID, DISGUISED, DISGUISEDNAME, SILENTJOIN) VALUES ('" + uuid + "', 0, 'none', 0);");
		    } else{
		    	if(playerExists(playeruuid) == true) {
		    		return;
		    	}
		    }
		    	

		      }

		}


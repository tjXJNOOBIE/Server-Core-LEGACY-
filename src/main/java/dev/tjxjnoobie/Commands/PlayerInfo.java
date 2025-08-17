package dev.tjxjnoobie.Commands;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Damageable;
import org.bukkit.entity.Player;

import ru.tehkode.permissions.PermissionUser;
import ru.tehkode.permissions.bukkit.PermissionsEx;

public class PlayerInfo implements CommandExecutor {
	
	
	public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
		Player player = (Player) sender;
		
		for(Player ap: Bukkit.getOnlinePlayers()) {
		PermissionUser auser = PermissionsEx.getUser(ap);

		

		if(args.length == 1) {
			if(player.hasPermission("Server.admin")) {
				Player tplayer = Bukkit.getServer().getPlayer(args[0]);
				PermissionUser user = PermissionsEx.getUser(tplayer);
				
			player.sendMessage("�7�m�l==========================================");
			player.sendMessage("�d�lCurrent Info for" + tplayer.getName());
			player.sendMessage("�d�lRank�8: �7" + user.getPrefix());
			player.sendMessage("�d�lDisplay Name�8: �7" + tplayer.getDisplayName());
			player.sendMessage("�d�lReal Name�8: �7" + tplayer.getName());
			player.sendMessage("�d�lHealth�8: �7" + getHealth(tplayer));
			player.sendMessage("�d�lHunger�8: �7" + tplayer.getFoodLevel());
			player.sendMessage("�d�lEXP�8 �7"  + tplayer.getExp());
			player.sendMessage("�d�lFlying�8 �7" +tplayer.isFlying());
			player.sendMessage("�d�lWalk Speed (�70.2 Default�d�l)�8: �7" + tplayer.getWalkSpeed());
			player.sendMessage("�d�lWorld�8: �7" + tplayer.getWorld());
			player.sendMessage("�d�lIP�8: �7" + tplayer.getAddress().getAddress().getHostAddress());
			player.sendMessage("�d�lUUID�8: �7" +tplayer.getUniqueId());
			player.sendMessage("�d�lPotion(s) Effects�8: �7" + tplayer.getActivePotionEffects());
			player.sendMessage("�d�lGamemode�8: �7" + tplayer.getGameMode());
			player.sendMessage("�d�lLast Dmg Cause�8: �7" + tplayer.getLastDamageCause());
			player.sendMessage("�7�m�l==========================================");
			if(auser.inGroup("SrAdmin")|| auser.inGroup("Owner") || auser.inGroup("Admin") || auser.inGroup("developer")) {
				ap.sendMessage("�4�lWARNING �c�l " + player.getName() + " �cdid a info look-up for �c�l" + tplayer.getName());
				return true;
			}
		}
		}
		}
		
		return false;
	}




public int getHealth(Player player)
{
  return (int)StrictMath.ceil(damageable(player).getHealth());
}

public Damageable damageable(Player player)
{
  return player;
}
}
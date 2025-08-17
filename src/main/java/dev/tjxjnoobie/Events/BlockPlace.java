package dev.tjxjnoobie.Events;

import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockPlaceEvent;

public class BlockPlace implements Listener{
	
	
	
	@EventHandler
	public void onPlace(BlockPlaceEvent e) {
		if(e.getBlock().getType() == Material.LAVA) {
			e.setCancelled(true);
			e.getPlayer().sendMessage("�cThis block has been deemed unplaceable!");
			e.getPlayer().playSound(e.getPlayer().getLocation(), Sound.GHAST_SCREAM, 10, 10);
			return;
		}
		if(e.getBlock().getType() == Material.LAVA_BUCKET) {
			e.getPlayer().sendMessage("�cThis block has been deemed unplaceable!");
			e.getPlayer().playSound(e.getPlayer().getLocation(), Sound.GHAST_SCREAM, 10, 10);
			e.setCancelled(true);
			return;
		}
		if(e.getBlock().getType() == Material.WATER_BUCKET) {
			e.getPlayer().sendMessage("�cThis block has been deemed unplaceable!");
			e.getPlayer().playSound(e.getPlayer().getLocation(), Sound.GHAST_SCREAM, 10, 10);
			e.setCancelled(true);
			return;
		}
		if(e.getBlock().getType() == Material.TNT) {
			e.getPlayer().sendMessage("�cThis block has been deemed unplaceable!");
			e.getPlayer().playSound(e.getPlayer().getLocation(), Sound.GHAST_SCREAM, 10, 10);
			e.setCancelled(true);
			return;
		}
		if(e.getBlock().getType() == Material.BUCKET) {
			e.getPlayer().sendMessage("�cThis block has been deemed unplaceable!");
			e.getPlayer().playSound(e.getPlayer().getLocation(), Sound.GHAST_SCREAM, 10, 10);
			e.setCancelled(true);
			return;
		}

	
	}

}

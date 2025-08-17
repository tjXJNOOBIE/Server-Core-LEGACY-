package dev.tjxjnoobie.Events;

import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;

public class CMDProcess implements Listener{
	
	
	
	@EventHandler
	public void onPreprocess(PlayerCommandPreprocessEvent event) {
		if ((event.getMessage().equals("bukkit:")) && (!event.getPlayer().isOp())) {
			event.setCancelled(true);
			return;
		}
		if ((event.getMessage().equals("?")) && (!event.getPlayer().isOp())) {

			event.setCancelled(true);
			return;
		}
		if ((event.getMessage().equals("pl")) && (!event.getPlayer().isOp())) {

			event.setCancelled(true);
			return;
		}
		if ((event.getMessage().equals("about")) && (!event.getPlayer().isOp())) {

			event.setCancelled(true);
			return;
		}
		if ((event.getMessage().equals("plugins")) && (!event.getPlayer().isOp())) {

			event.setCancelled(true);
			return;
		}
		 if ((event.getMessage().equals("me")) && (!event.getPlayer().isOp())) {
			event.setCancelled(true);
			return;
				
		}
	}


}

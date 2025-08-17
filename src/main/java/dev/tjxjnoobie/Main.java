package dev.tjxjnoobie;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;

import dev.tjxjnoobie.API.MySQL;
import dev.tjxjnoobie.Commands.*;
import dev.tjxjnoobie.Events.BlockPlace;
import dev.tjxjnoobie.Events.CMDProcess;
import dev.tjxjnoobie.Events.ChatEvent;
import dev.tjxjnoobie.Events.JoinEvent;
import dev.tjxjnoobie.Commands.*;
import main.java.me.tjxjnoobie.Commands.*;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandExecutor;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scoreboard.Scoreboard;
import org.bukkit.scoreboard.ScoreboardManager;
import org.bukkit.scoreboard.Team;

import dev.tjxjnoobie.Commands.ClearChat;
import dev.tjxjnoobie.Commands.Fly;
import dev.tjxjnoobie.Commands.GMC;
import dev.tjxjnoobie.Commands.GMS;
import dev.tjxjnoobie.Commands.Heal;
import dev.tjxjnoobie.Commands.Hub;
import dev.tjxjnoobie.Commands.InvSee;
import dev.tjxjnoobie.Commands.KickAll;
import dev.tjxjnoobie.Commands.Kill;
import dev.tjxjnoobie.Commands.PlayerInfo;
import dev.tjxjnoobie.Commands.Port;
import dev.tjxjnoobie.Commands.SilentJoin;
import dev.tjxjnoobie.Commands.TP;
import dev.tjxjnoobie.Commands.TPAll;
import dev.tjxjnoobie.Commands.TPHere;
import dev.tjxjnoobie.Commands.UnDisguise;

public class Main extends JavaPlugin {
	

	static Team DEV;
	static Plugin plugin;
	
	public static List<UUID> OnlinePlayerListUUID = new LinkedList<UUID>();
	public static List<String> OnlinePlayerListNAME = new LinkedList<String>();
	public static List<String> OnlinePlayerListReportSender = new LinkedList<String>();
	
	MSGManager msg = new MSGManager();
	ArrayList<CommandExecutor> cmds = new ArrayList<CommandExecutor>();
	org.bukkit.plugin.PluginManager pm = Bukkit.getServer().getPluginManager();
	
	@Override
	public void onEnable() {


		getCommand("clearchat").setExecutor(new ClearChat());
		getCommand("cc").setExecutor(new ClearChat());
		getCommand("fly").setExecutor(new Fly());
		getCommand("hub").setExecutor(new Hub());
		getCommand("kill").setExecutor(new Kill());
		getCommand("heal").setExecutor(new Heal());
		getCommand("invsee").setExecutor(new InvSee());
		getCommand("gmc").setExecutor(new GMC());
		getCommand("port").setExecutor(new Port());
		getCommand("tp").setExecutor(new TP());
		getCommand("teleport").setExecutor(new TP());
		getCommand("tpall").setExecutor(new TPAll());
		getCommand("playerinfo").setExecutor(new PlayerInfo());
		getCommand("pi").setExecutor(new PlayerInfo());
		getCommand("kickall").setExecutor(new KickAll());
		getCommand("tphere").setExecutor(new TPHere());
		getCommand("clearinv").setExecutor(new ClearChat());
		getCommand("ci").setExecutor(new ClearChat());
		getCommand("gms").setExecutor(new GMS());
		getCommand("silentjoin").setExecutor(new SilentJoin());
		getCommand("sj").setExecutor(new SilentJoin());
		getCommand("d").setExecutor(new Disguise());
		getCommand("dis").setExecutor(new Disguise());
		getCommand("disguise").setExecutor(new Disguise());
		getCommand("ud").setExecutor(new UnDisguise());
		getCommand("undis").setExecutor(new UnDisguise());
		getCommand("und").setExecutor(new UnDisguise());
		getCommand("undisguise").setExecutor(new UnDisguise());
		pm.registerEvents(new ChatEvent(), this);
		pm.registerEvents(new JoinEvent(), this);
		pm.registerEvents(new CMDProcess(), this);
		pm.registerEvents(new BlockPlace(), this);
	    MySQL.setStandardMySQL();
	    MySQL.readMySQL();
	    MySQL.getMySQLFile();
	    MySQL.getMySQLFileConfiguration();
	    MySQL.createTable();
	    MySQL.connect();
	    dev.tjxjnoobie.API.Disguise.setStandardDisguise();
	    dev.tjxjnoobie.API.Disguise.readDisguise();
	    dev.tjxjnoobie.API.Disguise.getDisguiseFile();
	    dev.tjxjnoobie.API.Disguise.getDisguiseFileConfiguration();
		getServer().getMessenger().registerOutgoingPluginChannel(this, "BungeeCord");
		plugin = this;

		
	}

	@Override
	public void onDisable() {

	}
	

	
	public static String getPrefix() {
		MSGManager msg = new MSGManager();
		return msg.prefix;
	}
	public static Plugin getPlugin(){
		return plugin;
	}
	
	// Method for sending players to other servers
	public static void sendToServer(Player p, String server, Plugin plugin) {
        ByteArrayOutputStream b = new ByteArrayOutputStream();
        DataOutputStream out = new DataOutputStream(b);
        try {
            p.sendMessage(Main.getPrefix() + "Now connecting to " + server);
            out.writeUTF("Connect");
            out.writeUTF(server);
        } catch (Exception e) {
        	e.printStackTrace();
        }
        p.sendPluginMessage(getPlugin(), "BungeeCord", b.toByteArray());
    }
	
	
	// Prefix and Suffix as names to bypass 16 ch limit
	public void getDevNames() {
		ScoreboardManager man;
	    Scoreboard sb;
	   
	    Player player;
	    man = Bukkit.getScoreboardManager();
	    sb =  man.getMainScoreboard();
	    DEV = sb.registerNewTeam("DEV");
	}
	public static String setPrefix(String message) {
		DEV.setPrefix(message);
		return message;
	}
	public static Team getDev() {
		
		return DEV;
	}
}



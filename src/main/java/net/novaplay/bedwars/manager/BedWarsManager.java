package net.novaplay.bedwars.manager;

import java.util.ArrayList;
import java.util.HashMap;

import cn.nukkit.Server;
import net.novaplay.bedwars.BedWars;
import net.novaplay.bedwars.arena.Arena;
import net.novaplay.bedwars.arena.ArenaListener;
import net.novaplay.bedwars.maps.ArenaData;
import net.novaplay.bedwars.maps.MapType;

public abstract class BedWarsManager {

	public BedWars plugin;
	
	public ArrayList<Arena> arenas = new ArrayList<Arena>();
	public HashMap<MapType, HashMap<String, ArenaData>> maps = new HashMap<MapType, HashMap<String, ArenaData>>();
	
	public BedWarsManager(BedWars pl) {
		this.plugin = pl;
		registerArenas();
		registerMapsData();
		registerListener();
	}
	
	public abstract void registerArenas();
	
	public abstract void registerMapsData();
	
	public void registerListener() {
		Server.getInstance().getPluginManager().registerEvents(new ArenaListener(),BedWars.getInstance());
	}
	
	public abstract void registerArena(String id, MapType mode, String[] maps);

}

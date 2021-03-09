package net.novaplay.bedwars.manager;

import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

import cn.nukkit.Server;
import cn.nukkit.utils.Config;
import net.novaplay.api.minigames.ArenaManager;
import net.novaplay.api.minigames.IArena;
import net.novaplay.api.minigames.IArenaData;
import net.novaplay.api.minigames.Minigame;
import net.novaplay.bedwars.BedWars;
import net.novaplay.bedwars.arena.Arena;
import net.novaplay.bedwars.arena.ArenaListener;
import net.novaplay.bedwars.maps.ArenaData;
import net.novaplay.bedwars.maps.ArenaLoader;
import net.novaplay.bedwars.maps.MapType;
import net.novaplay.common.social.Party;

public abstract class BedWarsManager extends ArenaManager{
	
	public BedWarsManager(Minigame plugin) {
		super(plugin);
	}

	public void loadMaps() {
		File file = new File(BedWars.getInstance().getDataFolder() + "/arenas.yml");
		Config cfg = new Config(file, Config.YAML);
		
		if(!file.exists()) {
			ArrayList<String> mapy = new ArrayList<String>();
			mapy.add("bwTest"); mapy.add("bwTest2");
			cfg.set("maps", mapy);
			cfg.save();
		}
		ArrayList<String> mapy = (ArrayList<String>) cfg.getStringList("maps");
		for(String map : mapy) {
			ArenaData mapData = ArenaLoader.loadArenaData(map);
			maps.put(map, mapData);
		}
	}
	
	public void registerListener() {
		Server.getInstance().getPluginManager().registerEvents(new ArenaListener(),BedWars.getInstance());
	}
	
	public abstract Arena generateNewArena(MapType mode);
	
	public Arena getAvailableArena(MapType type) {
		for(IArena aren : getArenas()) {
			Arena arena = (Arena)aren;
			if(arena.playersMode == type) {
				if(arena.isJoinable()) {
					return arena;
				} else {
					return generateNewArena(type);
				}
			}
		}
		return generateNewArena(type);
	}
	
	public Arena getAvailableArena(MapType type, Party party) {
		Arena arena = null;
		int playerCount = 0;
		for(IArena areny : getArenas()) {
			Arena aren = (Arena)areny;
			if(aren.playersMode == type) {
				if(aren.isJoinable() && aren.getMaxPlayers() >= party.getEveryone().size() && playerCount <= aren.players.size()) {
					arena = aren;
					playerCount = aren.players.size();
				}
			}
		}
		if(arena == null) {
			arena = generateNewArena(type);
		}
		return arena;
	}
	
	public ArrayList<String> getRandomMaps(MapType type) {
		HashMap<String, IArenaData> mapy = new HashMap<String, IArenaData>(maps);
		ArrayList<String> mapicky = new ArrayList<String>();
		for(String map : mapy.keySet()) {
			ArenaData data = (ArenaData)maps.get(map);
			if(data.getMapType() == type) {
				mapicky.add(map);
			}
		}
		Collections.shuffle(mapicky);
		
		return mapicky;
		
	}
	

}

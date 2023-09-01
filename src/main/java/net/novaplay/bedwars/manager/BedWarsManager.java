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
import net.novaplay.api.minigames.IArenaData;
import net.novaplay.api.minigames.Minigame;
import net.novaplay.api.minigames.arena.ArenaManager;
import net.novaplay.api.minigames.arena.ArenaParameters;
import net.novaplay.api.minigames.arena.IArena;
import net.novaplay.api.minigames.arena.MapType;
import net.novaplay.bedwars.BWType;
import net.novaplay.bedwars.BedWars;
import net.novaplay.bedwars.arena.Arena;
import net.novaplay.bedwars.arena.ArenaListener;
import net.novaplay.bedwars.arena.BWParams;
import net.novaplay.bedwars.maps.ArenaData;
import net.novaplay.bedwars.maps.ArenaLoader;
import net.novaplay.common.social.Party;

public class BedWarsManager extends ArenaManager{
	
	public BedWarsManager(Minigame plugin) {
		super(plugin);
	}
	
	public int getAllPlayers(BWParams params) {
		int pl = 0;
		for(IArena arenas : getArenas()) {
			if(arenas.getParameters().paramsToString().equals(params.paramsToString())) {
				pl += arenas.players.size();
			}
		}
		return pl;
	}

	public void loadMaps() {
		File file = new File(BedWars.getInstance().getDataFolder() + "/arenas.yml");
		Config cfg = new Config(file, Config.YAML);
		
		if(!file.exists()) {
			ArrayList<String> mapy = new ArrayList<String>();
			mapy.add("bwTest"); mapy.add("bwTest2");
			cfg.set("arenas", mapy);
			cfg.save();
		}
		ArrayList<String> mapy = (ArrayList<String>) cfg.getStringList("arenas");
		for(String map : mapy) {
			ArenaData mapData = ArenaLoader.loadArenaData(map);
			maps.put(map, mapData);
		}
	}
	
	public void registerListener() {
		Server.getInstance().getPluginManager().registerEvents(new ArenaListener(),BedWars.getInstance());
	}
	
	public Arena generateNewArena(ArenaParameters mode) {
		Arena arena = new Arena(this, (BWParams)mode, arenasPlayed, getRandomMaps(mode));
		arenasPlayed++;
		getArenas().add(arena);
		return arena;
	}
	
	public ArrayList<String> getRandomMaps(ArenaParameters type) {
		HashMap<String, IArenaData> mapy = new HashMap<String, IArenaData>(maps);
		ArrayList<String> mapicky = new ArrayList<String>();
		ArrayList<String> mapyyy = new ArrayList<String>();
		for(String map : mapy.keySet()) {
			ArenaData data = (ArenaData)maps.get(map);
			MapType mapType = ((BWParams)type).getMapMode();
			if(mapType == MapType.DOUBLES) {
				mapType = MapType.SOLO;
			} else if(mapType == MapType.TRIOS) {
				mapType = MapType.SQUADS;
			}
			if(data.getRegime().equals(BWType.bwTypeToRegime(((BWParams)type).getBwType())) && data.getMapType().equals(mapType.getStringMode())) {
				mapicky.add(map);
			}
		}
		if(mapicky.size() < 4) {
			return mapicky;
		}
		for(int i = 0; i < 3; i++) {
			int rand = new Random().nextInt(mapicky.size());
			mapyyy.add(mapicky.get(rand));
		}
		Collections.shuffle(mapyyy);
		
		return mapicky;
		
	}

	

}

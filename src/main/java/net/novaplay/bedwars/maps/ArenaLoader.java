package net.novaplay.bedwars.maps;

import net.novaplay.api.minigames.TeamSettings;
import net.novaplay.bedwars.BedWars;
import net.novaplay.bedwars.arena.object.Bed;
import net.novaplay.bedwars.arena.object.MaterialSpawner;
import net.novaplay.bedwars.arena.object.BWTeam;
import net.novaplay.core.Settings;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map.Entry;

import cn.nukkit.item.Item;
import cn.nukkit.math.Vector3;
import cn.nukkit.utils.Config;
import cn.nukkit.utils.ConfigSection;

public class ArenaLoader {
	
	public static ArenaData loadArenaData(String world) {
		Config config = new Config(BedWars.getInstance().getDataFolder() + "/arenas/" + world +".yml", Config.YAML);
		
		String author = config.getString("author");
		String mapType = config.getString("type"); // solo, doubles, trios, squads, octets
		String regime = config.getString("regime"); //classic, material, quick
		String islandsType = config.getString("islands"); //8, 4, 2
		int maxPlayers = config.getInt("maxPlayers"); //16, 8 etc
		
		ArenaData data = new ArenaData(world, maxPlayers);
		data.setAuthor(author);
		data.setMapType(mapType);
		data.setRegime(regime);
		data.setIslandsType(islandsType);
		
		ConfigSection teams = config.getSection("teams");
		for(Entry<String, Object> map : teams.getAll().entrySet()) {
			String teamName = map.getKey();
			TeamSettings settings = TeamSettings.parseColor(teamName);
			ConfigSection teamData = (ConfigSection) map.getValue();
			
			int maxTeamPlayers = teamData.getInt("maxPlayers");
			
			Vector3 spawn = new Vector3(teamData.getInt("spawnX"), teamData.getInt("spawnY"), teamData.getInt("spawnZ"));
			BWTeam team = new BWTeam(settings,spawn,maxTeamPlayers);
			
			String[] bed1String= teamData.getString("bed1").split(";");
			String[] bed2String= teamData.getString("bed2").split(";");
			Vector3 bed1 = new Vector3(Integer.valueOf(bed1String[0]), Integer.valueOf(bed1String[1]), Integer.valueOf(bed1String[2]));
			Vector3 bed2 = new Vector3(Integer.valueOf(bed2String[0]), Integer.valueOf(bed2String[1]), Integer.valueOf(bed2String[2]));
			Bed bed = new Bed(bed1, bed2);
			team.setTeamBed(bed);
			
			List<String> spawners = teamData.getList("spawners");
			for(String spawner : spawners) {
				String[] spawnerData = spawner.split(";");
				String spawnerType = spawnerData[0];
				int spawnerX = Integer.valueOf(spawnerData[1]);
				int spawnerY = Integer.valueOf(spawnerData[2]);
				int spawnerZ = Integer.valueOf(spawnerData[3]);
				
				Item it;
				if(spawnerType.equals("b")) {
					it = Item.get(Item.BRICK);
				} else if(spawnerType.equals("s")) {
					it = Item.get(Item.IRON_INGOT);
				} else if(spawnerType.equals("g")) {
					it = Item.get(Item.GOLD_INGOT);
				}
				MaterialSpawner s = new MaterialSpawner(new Vector3(spawnerX, spawnerY, spawnerZ), it);
				team.addMaterialSpawner(s);
			}
			
			
			
			data.addTeam(team);
		}
		
		ConfigSection generators = config.getSection("generators");
		for(String spawner : generators.) {
			String[] spawnerData = spawner.split(";");
			String spawnerType = spawnerData[0];
			int spawnerX = Integer.valueOf(spawnerData[1]);
			int spawnerY = Integer.valueOf(spawnerData[2]);
			int spawnerZ = Integer.valueOf(spawnerData[3]);
			
			Item it;
			if(spawnerType.equals("b")) {
				it = Item.get(Item.BRICK);
			} else if(spawnerType.equals("s")) {
				it = Item.get(Item.IRON_INGOT);
			} else if(spawnerType.equals("g")) {
				it = Item.get(Item.GOLD_INGOT);
			} else if(spawnerType.equals("c")) {
				it = Item.get(Item.CLOCK);
			}
			MaterialSpawner s = new MaterialSpawner(new Vector3(spawnerX, spawnerY, spawnerZ), it);
			data.addMaterialSpawner(s);
		}
		int goldGenerators = generators.getInt("goldGenerators");
		int clockGenerators = generators.getInt("clockGenerators");
		if(goldGenerators >= 1) {
			for(int bronz = 1; bronz <= goldGenerators; bronz++) {
				MaterialSpawner spawner = new MaterialSpawner(new Vector3(generators.getInt("gold."+bronz+".X"), 
						generators.getInt("gold."+bronz+".Y"), generators.getInt("gold."+bronz+".Z")), Item.get(Item.GOLD_INGOT));
				data.addMaterialSpawner(spawner);
			}
		} 
		if(clockGenerators >= 1) {
			for(int bronz = 1; bronz <= clockGenerators; bronz++) {
				MaterialSpawner spawner = new MaterialSpawner(new Vector3(generators.getInt("clock."+bronz+".X"), 
						generators.getInt("clock."+bronz+".Y"), generators.getInt("clock."+bronz+".Z")), Item.get(Item.CLOCK));
				data.addMaterialSpawner(spawner);
			}
		} 
		
		return data;
	}
	
}
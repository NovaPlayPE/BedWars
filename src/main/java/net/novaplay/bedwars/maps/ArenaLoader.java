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
			int bronzGenerators = teamData.getInt("bronzGenerators");
			int silverGenerators = teamData.getInt("silverGenerators");
			int goldGenerators = teamData.getInt("goldGenerators");
			int clockGenerators = teamData.getInt("clockGenerators");
			int inventoryPos = teamData.getInt("invPos");
			int scoreboardPos = teamData.getInt("scoreboardPos");
			
			Vector3 spawn = new Vector3(teamData.getInt("spawnX"), teamData.getInt("spawnY"), teamData.getInt("spawnZ"));
			BWTeam team = new BWTeam(settings,spawn,maxTeamPlayers);
			team.invPos = inventoryPos;
			team.scoreboardPos = scoreboardPos;
			
			Bed bed = new Bed(new Vector3(teamData.getInt("bed.1.X"), teamData.getInt("bed.1.Y"), teamData.getInt("bed.1.Z")),
					new Vector3(teamData.getInt("bed.2.X"), teamData.getInt("bed.2.Y"), teamData.getInt("bed.2.Z")));
			team.setTeamBed(bed);
			
			
			if(bronzGenerators > 1) {
				for(int bronz = 1; bronz <= bronzGenerators; bronz++) {
					MaterialSpawner spawner = new MaterialSpawner(new Vector3(teamData.getInt("bronz."+bronz+".X"), 
							teamData.getInt("bronz."+bronz+".Y"), teamData.getInt("bronz."+bronz+".Z")), Item.get(Item.BRICK));
					team.addMaterialSpawner(spawner);
				}
			} 
			if(silverGenerators >= 1) {
				for(int bronz = 1; bronz <= silverGenerators; bronz++) {
					MaterialSpawner spawner = new MaterialSpawner(new Vector3(teamData.getInt("silver."+bronz+".X"), 
							teamData.getInt("silver."+bronz+".Y"), teamData.getInt("silver."+bronz+".Z")), Item.get(Item.IRON_INGOT));
					team.addMaterialSpawner(spawner);
				}
			} 
			if(goldGenerators >= 1) {
				for(int bronz = 1; bronz <= goldGenerators; bronz++) {
					MaterialSpawner spawner = new MaterialSpawner(new Vector3(teamData.getInt("gold."+bronz+".X"), 
							teamData.getInt("gold."+bronz+".Y"), teamData.getInt("gold."+bronz+".Z")), Item.get(Item.GOLD_INGOT));
					team.addMaterialSpawner(spawner);
				}
			} 
			if(clockGenerators >= 1) {
				for(int bronz = 1; bronz <= clockGenerators; bronz++) {
					MaterialSpawner spawner = new MaterialSpawner(new Vector3(teamData.getInt("clock."+bronz+".X"), 
							teamData.getInt("clock."+bronz+".Y"), teamData.getInt("clock."+bronz+".Z")), Item.get(Item.CLOCK));
					team.addMaterialSpawner(spawner);
				}
			} 
			
			data.addTeam(team);
		}
		
		ConfigSection generators = config.getSection("generators");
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
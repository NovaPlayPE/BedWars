package net.novaplay.bedwars.maps;

import java.util.*;

import cn.nukkit.Server;
import cn.nukkit.level.Level;
import cn.nukkit.level.Position;
import cn.nukkit.math.Vector3;
import net.novaplay.api.minigames.IArenaData;
import net.novaplay.bedwars.arena.object.*;

public class ArenaData implements IArenaData{
	
	public String id;
	public HashMap<TeamSettings,Team> teams = new HashMap<TeamSettings,Team>();
	public Vector3 spawnPos;
	public Level level;
	public ArrayList<MaterialSpawner> spawners = new ArrayList<>();
	public int maxPlayers;
	public String mode;
	public String playersMode;
	
	public ArenaData(String id,int maxPlayers) {
		this.id = id;
		this.maxPlayers = maxPlayers;
	}
	
	public void addMaterialSpawner(MaterialSpawner spawner) {
		if(!spawners.contains(spawner)) {
			spawners.add(spawner);
		}
	}
	
	public String getMode() {
		return mode;
	}
	
	public void setMode(String mode) {
		this.mode = mode;
	}
	
	public ArrayList<MaterialSpawner> getMaterialSpawners(){
		return spawners;
	}
	
	public void addTeam(TeamSettings s, Team team) {
		if(!teams.containsKey(s)) {
			teams.put(s,team);
		}
	}
	
	public HashMap<TeamSettings, Team> getTeams(){
		return teams;
	}
	
	public int getTeamsCount() {
		return teams.size();
	}
	
	public Vector3 getSpawnPosition() {
		return spawnPos;
		
	}
	
	public void setSpawnPosition(Vector3 r) {
		spawnPos = r;
	}

}

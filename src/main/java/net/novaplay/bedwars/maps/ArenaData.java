package net.novaplay.bedwars.maps;

import java.util.*;

import cn.nukkit.Server;
import cn.nukkit.level.Level;
import cn.nukkit.level.Position;
import cn.nukkit.math.Vector3;
import lombok.Getter;
import lombok.Setter;
import net.novaplay.api.minigames.IArenaData;
import net.novaplay.bedwars.arena.object.*;

public class ArenaData implements IArenaData{
	
	public String id;
	@Getter
	@Setter
	public String mapType;
	private String author;
	public ArrayList<BWTeam> teams = new ArrayList<BWTeam>();
	public ArrayList<MaterialSpawner> spawners = new ArrayList<>();
	public int maxPlayers;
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
	
	public void setAuthor(String author) {
		this.author = author;
	}
	
	public String getAuthor() {
		return this.author;
	}
	
	public ArrayList<MaterialSpawner> getMaterialSpawners(){
		return spawners;
	}
	
	public void addTeam(BWTeam team) {
		if(!teams.contains(team)) {
			teams.add(team);
		}
	}
	
	public ArrayList<BWTeam> getTeams(){
		return teams;
	}
	
	public int getTeamsCount() {
		return teams.size();
	}
	

}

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
import net.novaplay.bedwars.arena.shop.ShopTemplate;

public class ArenaData implements IArenaData, Cloneable{
	
	public static String ISLANDS_TYPE_8 = "8";
	public static String ISLANDS_TYPE_4 = "4";
	public static String ISLANDS_TYPE_2 = "2";
	
	public static String REGIME_NORMAL = "normal";
	public static String REGIME_QUICK = "quick";
	
	public String id;
	@Getter
	@Setter
	public String mapType;
	@Getter
	@Setter
	public String regime;
	private String author;
	public ArrayList<BWTeam> teams = new ArrayList<BWTeam>();
	public ArrayList<MaterialSpawner> spawners = new ArrayList<>();
	public ArrayList<Vector3> villagers = new ArrayList<>();
	@Getter
	@Setter
	public ShopTemplate template;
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
	
	public void addVillager(Vector3 pos) {
		if(!villagers.contains(pos)) {
			villagers.add(pos);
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
	
	public Object clone() throws CloneNotSupportedException
    {
        return super.clone();
    }
	
}

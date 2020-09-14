package net.novaplay.bedwars.arena.object;

import java.util.ArrayList;
import java.util.HashMap;

import cn.nukkit.Player;
import cn.nukkit.level.Position;
import cn.nukkit.math.Vector3;
import cn.nukkit.utils.TextFormat;
import lombok.Getter;
import lombok.Setter;
import net.novaplay.bedwars.BWPlayer;
import net.novaplay.bedwars.BedWars;

public class Team {
	
	@Getter
	@Setter
	public TeamSettings settings;
	
	public Vector3 spawnPos;
	
	@Getter
	@Setter
	public Bed teamBed = null;
	public ArrayList<MaterialSpawner> spawners = new ArrayList<>();

	public boolean canRespawn = true;
	
	public int maxMembers;
	public HashMap<String, Player> players = new HashMap<String, Player>();
	
	public int invPos = 0;
	public int scoreboardPos = 0;
	
	
	public Team(TeamSettings settings, Vector3 pos, int maxPlayers) {
		this.settings = settings;
		this.spawnPos = pos;
		this.maxMembers = maxPlayers;
	}
	
	
	
	public Vector3 getTeamSpawn() {
		return spawnPos;
	}
	
	public void addMaterialSpawner(MaterialSpawner spawner) {
		if(!spawners.contains(spawner)) {
			spawners.add(spawner);
		}
	}
	
	public ArrayList<MaterialSpawner> getMaterialSpawners(){
		return spawners;
	}
	
	public void setMaxMembers(int members) {
		maxMembers = members;
	}
	
	public void addPlayer(Player player) {
		if(!players.containsKey(player.getName())) {
			if(players.size() < maxMembers) {
				players.put(player.getName(), player);
			}
			
		}
	}
	
	public void removePlayer(Player player) {
		if(players.containsKey(player.getName())) {
			players.remove(player.getName());
		}
	}
	
	public String getStatus() {
		String bed = "";
		if(this.getTeamBed().isDestroyed()){
			bed = getColor()+"✘";
		} else {
			bed = getColor()+"♥";
		}
		String team = " " + getColor() + getName() + ": " + players.size();
		String status = "§l"+bed + team + "      ";
		return status;
	}
	
	public String getQuickStatus() {
		String bed = "";
		if(this.getTeamBed().isDestroyed()){
			bed = getColor()+"[✘]";
		} else {
			bed = getColor()+"["+getColoredStatus(this.getTeamBed().time)+getColor()+"]";
		}
		String team = " " + getColor() + getName() + ": " + players.size();
		String status = bed + team + "      ";
		return status;
	}
	
	private String getColoredStatus(int seconds) {
		String timeString = getTime(seconds);
		String coloredTime = "";
		if(seconds > 120) {
			coloredTime = TextFormat.GREEN + timeString;
		} else if(seconds <= 120 && seconds >= 60) {
			coloredTime = TextFormat.GOLD + timeString;
		} else if(seconds < 60) {
			coloredTime = TextFormat.RED + timeString;
		}
		return coloredTime;
	}
	
	private String getTime(int seconds) {
		int h = seconds/ 3600;
	    int m = (seconds % 3600) / 60;
	    int s = seconds % 60;
	    String sh = (h > 0 ? String.valueOf(h) + ":" : "");
	    String sm = (m < 10 && m > 0 && h > 0 ? "0" : "") + (m > 0 ? (h > 0 && s == 0 ? String.valueOf(m) : String.valueOf(m) + ":") : "");
	    String ss = (s == 0 && (h > 0 || m > 0) ? "" : (s < 10 && (h > 0 || m > 0) ? "0" : "") + String.valueOf(s) + "");
	    //return sh + (h > 0 ? " " : "") + sm + (m > 0 ? " " : "") + ss;
	    return String.format("%02d:%02d", m, s);
	}
	
	public String getName() {
		return getSettings().getName();
	}
	
	public TextFormat getColor() {
		return getSettings().getColor();
	}
	
	
}

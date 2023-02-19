package net.novaplay.bedwars.arena.object;

import java.util.ArrayList;
import java.util.HashMap;

import cn.nukkit.Player;
import cn.nukkit.level.Position;
import cn.nukkit.math.Vector3;
import cn.nukkit.utils.TextFormat;
import lombok.Getter;
import lombok.Setter;
import net.novaplay.api.minigames.team.TeamSettings;
import net.novaplay.bedwars.BWPlayer;
import net.novaplay.bedwars.BedWars;

public class BWTeam extends net.novaplay.api.minigames.team.Team{

	@Getter
	@Setter
	public Bed teamBed = null;
	public ArrayList<MaterialSpawner> spawners = new ArrayList<>();
	@Getter
	public ArrayList<Upgrade> upgrades = new ArrayList<Upgrade>();

	public boolean canRespawn = true;
	
	
	public BWTeam(TeamSettings settings, Vector3 pos, int maxPlayers) {
		super(settings, pos, maxPlayers);
	}
	
	public boolean addUpgrade(Upgrade upgrade) {
		for(Upgrade u : getUpgrades()) {
			if(u.getCode() == upgrade.getCode()) {
				return false;
			}
			this.upgrades.add(upgrade);
			return true;
		}
		return false;
	}
	
	public boolean hasUpgrade(int code) {
		for(Upgrade upgrade : getUpgrades()) {
			if(upgrade.getCode() == code) {
				return true;
			}
		}
		return false;
	}
	
	public void addMaterialSpawner(MaterialSpawner spawner) {
		if(!spawners.contains(spawner)) {
			spawners.add(spawner);
		}
	}
	
	public ArrayList<MaterialSpawner> getMaterialSpawners(){
		return spawners;
	}
	
	public String getFirstLetter() {
		String letter = "";
		switch(getSettings()) {
		case RED: letter = TextFormat.RED + "R"; break;
		case BLUE: letter = TextFormat.BLUE + "B"; break;
		case GREEN: letter = TextFormat.GREEN + "G"; break;
		case YELLOW: letter = TextFormat.YELLOW + "Y"; break;
		case BLACK: letter = TextFormat.BLACK + "H"; break;
		case WHITE: letter = TextFormat.WHITE + "W"; break;
		case GRAY: letter = TextFormat.GRAY + "S"; break;
		case PINK: letter = TextFormat.LIGHT_PURPLE + "P"; break;
		case AQUA: letter = TextFormat.AQUA + "A"; break;
		}
		return letter;
	}
	
	public String getScoreStatus() {
		String bed = "";
		if(this.getTeamBed().isDestroyed()){
			if(this.players.size() > 0) {
				bed = getFirstLetter() + TextFormat.WHITE + " " +getName() + TextFormat.RESET + TextFormat.GREEN + "     " + String.valueOf(players.size());
			} else {
				bed = getFirstLetter() + TextFormat.WHITE + " " +getName() + TextFormat.RESET + TextFormat.RED+"     ✘";
			}
		} else {
			//bed = TextFormat.GREEN+"♥";
			bed = getFirstLetter() + TextFormat.WHITE + " " +getName() + TextFormat.RESET +  TextFormat.GREEN+"     ♥";
		}
		return bed;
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
	
	public String getTimeScore() {
		return this.getColoredStatus(this.getTeamBed().time);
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
	
}

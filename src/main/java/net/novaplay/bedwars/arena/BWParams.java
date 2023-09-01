package net.novaplay.bedwars.arena;

import lombok.Getter;
import net.novaplay.api.minigames.arena.ArenaParameters;
import net.novaplay.api.minigames.arena.MapType;
import net.novaplay.bedwars.BWType;

public class BWParams extends ArenaParameters {
	
	@Getter
	private BWType bwType;
	@Getter
	private MapType mapMode;
	
	public BWParams(BWType type, MapType mapMode) {
		this.bwType = type;
		this.mapMode = mapMode;
	}
	
	@Override
	public String paramsToString() {
		String type = "";
		switch(bwType) {
		case CLASSIC -> type = "classic";
		case QUICK -> type = "quick";
		default -> type = "undefined";
		}
		
		return type + "AND" + this.mapMode.getStringMode();
	}

}

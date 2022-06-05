package net.novaplay.bedwars.arena;

import lombok.Getter;
import net.novaplay.api.minigames.arena.ArenaParameters;
import net.novaplay.bedwars.BWType;
import net.novaplay.bedwars.maps.MapType;

public class BWParams extends ArenaParameters {
	
	@Getter
	private BWType bwType;
	@Getter
	private MapType playerMode;
	
	public BWParams(BWType type, MapType playerMode) {
		this.bwType = type;
		this.playerMode = playerMode;
	}
	
	@Override
	public String paramsToString() {
		String type = "";
		switch(bwType) {
		case CLASSIC -> type = "classic";
		case MATERIAL -> type = "material";
		case QUICK -> type = "quick";
		default -> type = "undefined";
		}
		
		return type + "AND" + this.playerMode.getStringMode();
	}

}

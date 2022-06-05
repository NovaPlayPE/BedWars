package net.novaplay.bedwars.maps;

import lombok.Getter;
import net.novaplay.bedwars.BWType;

public enum MapType {
	
	SOLO("solo", "8"), //8x1
	DOUBLES("doubles", "8"), //8x2
	TRIOS("trios", "4"), //4x4
	SQUADS("squads", "4"), //4x4
	OCTETS("octets", "2"), // 2x8
	
	DUELS_SOLO("1v1", "2"),
	DUELS_DOUBLES("2v2", "2"),
	DUELS_SQUADS("4v4", "2");
	
	MapType(String playersMode, String islandsType){
		this.playersMode = playersMode;
		this.islandsType = islandsType;
	}
	
	@Getter
	private String islandsType;
	private String playersMode;
	
	public String getStringMode() {
		return this.playersMode;
	}
	
	public static MapType parseType(String typeString) {
		for(MapType type : MapType.values()) {
			if(type.getStringMode().equalsIgnoreCase(typeString)) {
				return type;
			}
		}
		return null;
	}
	
	public static String bwTypeToRegime(BWType type) {
		if(type == BWType.CLASSIC || type == BWType.MATERIAL) {
			return "normal";
		} else if (type == BWType.QUICK) {
			return "quick";
		} else {
			return "normal";
		}
	}
}
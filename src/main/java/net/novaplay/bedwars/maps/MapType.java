package net.novaplay.bedwars.maps;

public enum MapType {
	
	SOLO("solo"), //1x8
	DOUBLES("doubles"), //2x9
	TRIOS("trios"), //3x4
	SQUADS("squads"), //4x4
	
	DUELS_SOLO("1v1"),
	DUELS_DOUBLES("2v2"),
	DUELS_SQUADS("4v4"),
	DUELS_OCTATS("8v8");
	
	MapType(String playersMode){
		this.playersMode = playersMode;
	}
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
}
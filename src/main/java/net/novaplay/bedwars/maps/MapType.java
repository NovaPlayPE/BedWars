package net.novaplay.bedwars.maps;

public enum MapType {
	
	FOUR_X_FOUR("4x4"),
	FOUR_X_TWO("4x2"),
	TWO_X_FOUR("2x4"),
	TWO_X_EIGHT("2x8"),
	EIGHT_X_ONE("8x1"),
	TWO_X_ONE("2x1");
	
	MapType(String playersMode){
		this.playersMode = playersMode;
	}
	private String playersMode;
	
	public String getStringMode() {
		return this.playersMode;
	}
	
	public static MapType parseType(String typeString) {
		for(MapType type : MapType.values()) {
			if(type.getStringMode().equals(typeString)) {
				return type;
			}
		}
		return null;
	}
}
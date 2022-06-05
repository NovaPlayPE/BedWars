package net.novaplay.bedwars;

import cn.nukkit.utils.TextFormat;
import lombok.Getter;

public enum BWType {
	
	CLASSIC("classic", TextFormat.YELLOW + "CLASSIC", new String[] {
			"&eSOLO: &f%0 &bplayers\n&eDOUBLES: &f%1 &bplayers\n &eTRIO: &f%2 &bplayers\n &eSQUADS: &f%3 &bplayers\n &eOCTETS: &f%4 &bplayers",
			
			"&eSOLO: &f%0 &bигроков\n&eDOUBLES: &f%1 &bигроков\n &eTRIO: &f%2 &bигроков\n &eSQUADS: &f%3 &bигроков\n &eOCTETS: &f%4 &bигроков"
	}),
	MATERIAL("material", TextFormat.DARK_GRAY + "MATERIAL", new String[] {
			"&eSOLO: &f%0 &bplayers\n&eDOUBLES: &f%1 &bplayers\n &eTRIO: &f%2 &bplayers\n &eSQUADS: &f%3 &bplayers\n &eOCTETS: &f%4 &bplayers",
			
			"&eSOLO: &f%0 &bигроков\n&eDOUBLES: &f%1 &bигроков\n &eTRIO: &f%2 &bигроков\n &eSQUADS: &f%3 &bигроков\n &eOCTETS: &f%4 &bигроков"
	}),
	QUICK("quick", "§l§4Q§cU§6I§eC§aK", new String[] {
			"&eSOLO: &f%0 &bplayers\n&eDOUBLES: &f%1 &bplayers\n &eTRIO: &f%2 &bplayers\n &eSQUADS: &f%3 &bplayers\n &eOCTETS: &f%4 &bplayers",
			
			"&eSOLO: &f%0 &bигроков\n&eDOUBLES: &f%1 &bигроков\n &eTRIO: &f%2 &bигроков\n &eSQUADS: &f%3 &bигроков\n &eOCTETS: &f%4 &bигроков"
	}),
	UNDEFINED("undefined", "", new String[0]);
	
	@Getter
	private String formTitle;
	@Getter
	private String id;
	@Getter
	private String[] translations;

	BWType(String id, String formTitle, String[] translations){
		this.id = id;
		this.formTitle = formTitle;
		this.translations = translations;
	}
	
	public static BWType searchType(String id) {
		if(id.equals("classic")) {
			return BWType.CLASSIC;
		} else if(id.equals("material")) {
			return BWType.MATERIAL;
		} else if(id.equals("quick")) {
			return BWType.QUICK;
		} else {
			return BWType.UNDEFINED;
		}
	}
	
}
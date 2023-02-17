package net.novaplay.bedwars.arena.object;

import lombok.Getter;

public class Upgrade {
	
	public static final int SHARPNESS = 0;
	
	public static final int PROTECTION = 1;
	
	public static final int TRAP_BLINDNESS = 2;
	public static final int TRAP_MINING_FATIQUE = 3;
	
	public static final int HEAL_POOL = 4;
	
	@Getter
	private int code;
	
	public Upgrade(int code) {
		this.code = code;
	}
	
	public static Upgrade get(int code) {
		return new Upgrade(code);
	}
	
}
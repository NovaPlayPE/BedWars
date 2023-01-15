package net.novaplay.bedwars.arena.object;

import cn.nukkit.item.Item;
import lombok.Getter;

public class Material {
	
	public static final int TIER_BASIC = 1;
	public static final int TIER_BETTER = 2;
	public static final int TIER_UPGRADE = 3;
	public static final int TIER_EXTRA = 4;
	public static final int CLOCK = -1;
	
	@Getter
	public Item material;
	public int tier;
	
	public Material(Item material, int tier) {
		this.material = material;
		this.tier = tier;
	}
	
}
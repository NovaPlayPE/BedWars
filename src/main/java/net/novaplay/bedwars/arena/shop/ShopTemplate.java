package net.novaplay.bedwars.arena.shop;

import cn.nukkit.item.Item;
import cn.nukkit.item.ItemDye;
import lombok.Getter;
import net.novaplay.bedwars.BedWars;
import net.novaplay.bedwars.arena.object.Material;

public class ShopTemplate {
	
	@Getter
	private Material[] template;
	
	public ShopTemplate(String template) {
		String[] items = template.split("/");
		this.template = new Material[] {convertItemToMaterial(items[0],Material.TIER_BASIC),
				convertItemToMaterial(items[1],Material.TIER_BETTER),
				convertItemToMaterial(items[2],Material.TIER_UPGRADE),
				convertItemToMaterial(items[3],Material.TIER_EXTRA)};
	}
	
	public Material convertItemToMaterial(String item, int tier) {
		return new Material(BedWars.getInstance().convertFromString(item), tier);
	}
	
}
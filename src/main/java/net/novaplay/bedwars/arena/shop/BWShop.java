package net.novaplay.bedwars.arena.shop;

import cn.nukkit.Player;
import cn.nukkit.item.Item;
import cn.nukkit.item.ItemBootsLeather;
import cn.nukkit.item.ItemChestplateLeather;
import cn.nukkit.item.ItemHelmetLeather;
import cn.nukkit.item.ItemLeggingsLeather;
import net.novaplay.api.minigames.TeamSettings;
import net.novaplay.bedwars.BedWars;
import net.novaplay.bedwars.arena.Arena;
import net.novaplay.bedwars.arena.shop.ShopPrice.PriceItem;

public abstract class BWShop {
	
	protected ShopCategory[] categories = new ShopCategory[9];
	
	public BWShop() {
		loadCategories();
	}
	
	public void loadCategories() {
		ShopCategory blocks = new ShopCategory(this, ShopCategory.BLOCK);
		blocks.addShopItem(new ShopItem(Item.get(Item.SANDSTONE, 0, 2), new ShopPrice(PriceItem.BRONZ, 1, 3)));
		blocks.addShopItem(new ShopItem(Item.get(Item.SANDSTONE, 0, 16), new ShopPrice(PriceItem.BRONZ, 8, 24)));
		blocks.addShopItem(new ShopItem(Item.get(Item.END_STONE, 0, 1), new ShopPrice(PriceItem.BRONZ, 7, 20)));
		categories[ShopCategory.BLOCK]  = blocks;
		
		ShopCategory swords = new ShopCategory(this, ShopCategory.WEAPONS);
		swords.addShopItem(new ShopItem(Item.get(Item.STONE_SWORD, 0, 1), new ShopPrice(PriceItem.SILVER, 3, 25)));
		swords.addShopItem(new ShopItem(Item.get(Item.IRON_SWORD, 0, 1), new ShopPrice(PriceItem.SILVER, 10, 50)));
		swords.addShopItem(new ShopItem(Item.get(Item.DIAMOND_SWORD, 0, 1), new ShopPrice(PriceItem.GOLD, 5, 100)));
		swords.addShopItem(new ShopItem(Item.get(Item.NETHERITE_SWORD, 0, 1), new ShopPrice(PriceItem.GOLD, 15, 300)));
		categories[ShopCategory.WEAPONS] = swords;
	}
	
	public void checkForArmor(Player p, Item[] items) {
		TeamSettings settings = BedWars.getPlayer(p.getName()).getArena().getTeam(p).getSettings();
		for(Item item : items) {
			if(item instanceof ItemHelmetLeather) {
				ItemHelmetLeather i2 = (ItemHelmetLeather)item;
				i2.setColor(settings.getMeta());
			}
			if(item instanceof ItemChestplateLeather) {
				ItemChestplateLeather i2 = (ItemChestplateLeather)item;
				i2.setColor(settings.getMeta());
			}
			if(item instanceof Item) {
				ItemLeggingsLeather i2 = (ItemLeggingsLeather)item;
				i2.setColor(settings.getMeta());
			}
			if(item instanceof ItemChestplateLeather) {
				ItemBootsLeather i2 = (ItemBootsLeather)item;
				i2.setColor(settings.getMeta());
			}
		}
	}
	
	public abstract void onOpen(Player player, Arena a);
	
}
package net.novaplay.bedwars.arena.shop;

import cn.nukkit.Player;
import cn.nukkit.item.Item;
import net.novaplay.bedwars.arena.Arena;
import net.novaplay.bedwars.arena.shop.ShopPrice.PriceItem;

public abstract class BWShop {
	
	protected ShopCategory[] categories = new ShopCategory[10];
	
	public BWShop() {
		loadCategories();
	}
	
	public void loadCategories() {
		ShopCategory blocks = new ShopCategory(this, ShopCategory.BLOCK);
		blocks.addShopItem(new ShopItem(Item.get(Item.SANDSTONE, 0, 2), new ShopPrice(PriceItem.BRONZ, 1, 3)).addNBT("playerBuild", true));
		blocks.addShopItem(new ShopItem(Item.get(Item.SANDSTONE, 0, 16), new ShopPrice(PriceItem.BRONZ, 8, 24)).addNBT("playerBuild", true));
		categories[ShopCategory.BLOCK]  = blocks;
	}
	
	public abstract void onOpen(Player player, Arena a);
	
}
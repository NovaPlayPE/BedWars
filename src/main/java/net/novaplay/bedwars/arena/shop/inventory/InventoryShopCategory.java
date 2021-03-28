package net.novaplay.bedwars.arena.shop.inventory;

import cn.nukkit.Player;
import cn.nukkit.item.Item;
import net.novaplay.bedwars.arena.shop.BWShop;
import net.novaplay.bedwars.arena.shop.ShopCategory;
import net.novaplay.core.lang.Lang;
import ru.ragnok123.menuAPI.inventory.InventoryMenu;
import ru.ragnok123.menuAPI.inventory.InventoryMenuHandler;
import ru.ragnok123.menuAPI.inventory.item.ItemData;

public class InventoryShopCategory extends ShopCategory {

	protected Item item;
	protected String[] translations;
	
	public InventoryShopCategory(BWShop shop, int categoryId) {
		super(shop, categoryId);
		// TODO Auto-generated constructor stub
	}
	
	public void setItem(Item data) {
		this.item = data;
	}
	
	public void setTranslations(String[] trans) {
		this.translations = trans;
	}
	
	public ItemData getItemData(Player p) {
		ItemData data = new ItemData(item.getId(), item.getDamage(), item.getCount(), Lang.send(p, translations));
		return data;
	}

	@Override
	public void openCategory(Player player) {
		InventoryMenu menu = InventoryMenuHandler.getMenuByPlayer(player.getUniqueId());
		menu.openCategory(String.valueOf(this.categoryId), player);
	}

}

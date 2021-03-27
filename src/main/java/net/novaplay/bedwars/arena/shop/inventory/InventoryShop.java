package net.novaplay.bedwars.arena.shop.inventory;

import net.novaplay.bedwars.BedWars;
import net.novaplay.bedwars.arena.shop.*;
import net.novaplay.core.lang.Lang;
import ru.ragnok123.menuAPI.inventory.InventoryCategory;
import ru.ragnok123.menuAPI.inventory.InventoryMenu;
import ru.ragnok123.menuAPI.inventory.item.ItemClick;
import ru.ragnok123.menuAPI.inventory.item.ItemData;
import cn.nukkit.Player;
import cn.nukkit.inventory.Inventory;
import cn.nukkit.item.Item;

public class InventoryShop extends BWShop {

	@Override
	public void loadCategories() {


	}
	
	public void onOpen(Player player) {
		InventoryMenu menu = new InventoryMenu();
		menu.setName(Lang.send(player, new String[] {"&l&eSHOP", "&l&eМАГАЗИН"}));
		menu.setOnlyRead(true);
		for(int i = 1; i <= 9; i++) {
			InventoryShopCategory ctg = (InventoryShopCategory) categories[i];
			menu.addCategory(String.valueOf(i), convert(player, menu, ctg));
		}
		menu.show(player);
		
	}
	
	private InventoryCategory convert(Player player, InventoryMenu menu, InventoryShopCategory ctg) {
		InventoryCategory category = new InventoryCategory();
		switch(BedWars.bwType) {
		case CLASSIC:
		case QUICK:
			int i = 0;
			for(ShopItem items : ctg.items) {
				Item item = items.getItem();
				ShopPrice price = items.getPrice();
				Item priceItem = price.getItemPrice();
				String stringPrice = Lang.send(player, new String[] {"Price: %0 %1", "Цена: %0 %1"}, new String[] {String.valueOf(price.getPrice()), price.getPriceData().getTranslated(player)});
				category.addElement(i, new ItemData(item.getId(), item.getDamage(), item.getCount(), stringPrice, item.getLore()), new ItemClick() {
					@Override
					public void onClick(Player player, Item item) {
						Inventory inv = player.getInventory();
						if(inv.contains(priceItem)) {
							inv.removeItem(priceItem);
							inv.addItem(item);
						}
					}
				});
				i++;
			}
			category.addElement(20, new ItemData(Item.WOOL,14,1,Lang.send(player, new String[] {"&cBACK","&cНАЗАД"})), new ItemClick() {
				public void onClick(Player player, Item it) {
					menu.openMainCategory(player);
				}
			});
			return category;
		case MATERIAL:
			int i2 = 0;
			for(ShopItem items : ctg.items) {
				Item item = items.getItem();
				ShopPrice price = items.getPrice();
				String stringPrice = Lang.send(player, new String[] {"Price: %0 materials", "Цена: &0 материалов"}, new String[] {String.valueOf(price.getMaterialPrice())});
				category.addElement(i2, new ItemData(item.getId(), item.getDamage(), item.getCount(), stringPrice, item.getLore()), new ItemClick() {
					@Override
					public void onClick(Player player, Item item) {
						Inventory inv = player.getInventory();
						if(BedWars.getPlayer(player.getName()).getGameData().resources >= price.getMaterialPrice()) {
							inv.addItem(item);
							BedWars.getPlayer(player.getName()).getGameData().resources -= price.getMaterialPrice();
							return;	
						}
					}
				});
				i2++;
			}
			category.addElement(20, new ItemData(Item.WOOL,14,1,Lang.send(player, new String[] {"&cBACK","&cНАЗАД"})), new ItemClick() {
				public void onClick(Player player, Item it) {
					menu.openMainCategory(player);
				}
			});
			return category;
		}
		return null;
	}

}

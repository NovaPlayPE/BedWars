package net.novaplay.bedwars.arena.shop;

import net.novaplay.bedwars.BedWars;
import net.novaplay.bedwars.arena.Arena;
import net.novaplay.bedwars.arena.BWParams;
import net.novaplay.bedwars.arena.shop.ShopPrice.PriceItem;
import net.novaplay.core.lang.Lang;
import ru.ragnok123.menuAPI.inventory.InventoryCategory;
import ru.ragnok123.menuAPI.inventory.InventoryMenu;
import ru.ragnok123.menuAPI.inventory.InventoryMenuHandler;
import ru.ragnok123.menuAPI.inventory.item.ItemClick;
import ru.ragnok123.menuAPI.inventory.item.ItemData;
import cn.nukkit.Player;
import cn.nukkit.inventory.Inventory;
import cn.nukkit.item.Item;

public class InventoryShop extends BWShop {
	
	/*
	*	xxxxxxxxx
	*	         
	*	xxxxxxxxx
	*	xxxxxxxxx
	*	xxxxxxxxx
	*	    x
	*/
	
	public void onOpen(Player player, Arena a) {
		InventoryMenu menu = new InventoryMenu();
		menu.setName(Lang.send(player, new String[] {"&l&eSHOP", "&l&eМАГАЗИН"}));
		menu.setOnlyRead(true);
		menu.setDoubleChest();
		menu.setMainCategory(new InventoryCategory() {{
			for(int it = 0; it <= 8; it++) {
				ShopCategory category = categories[it];
				addElement(it, ItemData.fromItem(category.getInventoryIcon(player)), new ItemClick() {
					@Override
					public void onClick(Player player, Item item) {
						openInventoryCategory(player, category);
					}
				});
			}
		}});
		for(int i = 0; i <= 8; i++) {
			ShopCategory ctg = categories[i];
			menu.addCategory(String.valueOf(i), convert(player, menu, ctg, a));
		}
		menu.show(player);
		
	}
	
	private void openInventoryCategory(Player player, ShopCategory ctg) {
		InventoryMenu menu = InventoryMenuHandler.getMenuByPlayer(player.getUniqueId());
		menu.openCategory(String.valueOf(ctg.getCategoryId()), player);
	}
	
	private InventoryCategory convert(Player player, InventoryMenu menu, ShopCategory ctg, Arena a) {
		InventoryCategory category = new InventoryCategory();
		switch(((BWParams)a.getParameters()).getBwType()) {
		case CLASSIC:
		case QUICK:
			int i = 18;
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
							return;
						}
						player.sendMessage(BedWars.get().getPrefix("c") + Lang.send(player, new String[] {
								"You don't have enough ", "У тебя недостаточно"	
						}) + price.getPriceData().getTranslated(player));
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
			int i2 = 18;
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
						player.sendMessage(BedWars.get().getPrefix("c") + Lang.send(player, new String[] {
								"You don't have enough materials", "У тебя недостаточно материалов"	
						}));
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

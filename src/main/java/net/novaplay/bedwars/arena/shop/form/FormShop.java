package net.novaplay.bedwars.arena.shop.form;

import cn.nukkit.Player;
import cn.nukkit.inventory.Inventory;
import cn.nukkit.item.Item;
import net.novaplay.bedwars.BedWars;
import net.novaplay.bedwars.arena.shop.BWShop;
import net.novaplay.bedwars.arena.shop.ShopCategory;
import net.novaplay.bedwars.arena.shop.ShopItem;
import net.novaplay.bedwars.arena.shop.ShopPrice;
import net.novaplay.bedwars.arena.shop.ShopPrice.PriceItem;
import net.novaplay.core.lang.Lang;
import ru.ragnok123.menuAPI.form.impl.SimpleFormMenu;
import ru.ragnok123.menuAPI.form.impl.elements.Button;
import ru.ragnok123.menuAPI.form.impl.response.ButtonResponse;

public class FormShop extends BWShop {

	@Override
	public void loadCategories() {
		FormShopCategory blocks = new FormShopCategory(this, FormShopCategory.BLOCK);
		blocks.setTranslations(new String[] {"&l&eBLOCKS", "&l&eБЛОКИ"});
		blocks.addShopItem(new ShopItem(Item.get(Item.SANDSTONE, 0, 2), new ShopPrice(PriceItem.BRONZ, 1, 3)));
		blocks.addShopItem(new ShopItem(Item.get(Item.SANDSTONE, 0, 16), new ShopPrice(PriceItem.BRONZ, 8, 24)));
		categories[ShopCategory.BLOCK] = blocks;
		
	}
	
	public void onOpen(Player player) {
		SimpleFormMenu menu = new SimpleFormMenu(Lang.send(player, new String[] {"&l&eSHOP", "&l&eМАГАЗИН"}), "");
		for(int i = 0; i <=8; i++) {
			FormShopCategory category = (FormShopCategory)categories[i];
			menu.addButton(category.getMessage(player), new ButtonResponse() {
				@Override
				public void onResponse(Player player, Button button) {
					convert(player, category).show(player);
				}
				
			});
		}
		menu.show(player);
	}
	
	private SimpleFormMenu convert(Player player, FormShopCategory ctg) {
		SimpleFormMenu menu = new SimpleFormMenu(ctg.getMessage(player), "");
		switch(BedWars.bwType) {
		case CLASSIC:
		case QUICK:
			for(ShopItem items : ctg.items) {
				Item item = items.getItem();
				ShopPrice price = items.getPrice();
				String itemName = item.getCustomName().toUpperCase() + " x" + String.valueOf(item.getCount());
				String stringPrice = Lang.send(player, new String[] {"Price: %0 %1", "Цена: %0 %1"}, new String[] {String.valueOf(price.getPrice()), price.getPriceData().getTranslated(player)});
				String finalItem = itemName + " | " + stringPrice;
				menu.addButton(finalItem, new ButtonResponse() {
					public void onResponse(Player player, Button button) {
						Inventory inv = player.getInventory();
						if(inv.contains(price.getItemPrice())) {
							inv.removeItem(price.getItemPrice());
							inv.addItem(item);
							menu.show(player);
							return;
						}
						player.sendMessage(BedWars.get().getPrefix("c") + Lang.send(player, new String[] {
							"You don't have enough ", "У тебя недостаточно"	
						}) + price.getPriceData().getTranslated(player));
					}
				});
			}
			return menu;
		case MATERIAL:
			for(ShopItem items : ctg.items) {
				Item item = items.getItem();
				ShopPrice price = items.getPrice();
				String itemName = item.getCustomName().toUpperCase() + " x" + String.valueOf(item.getCount());
				String stringPrice = Lang.send(player, new String[] {"Price: %0 materials", "Цена: &0 материалов"}, new String[] {String.valueOf(price.getMaterialPrice())});
				String finalItem = itemName + " | " + stringPrice;
				menu.addButton(finalItem, new ButtonResponse() {
					public void onResponse(Player player, Button button) {
						Inventory inv = player.getInventory();
						if(BedWars.getPlayer(player.getName()).getGameData().resources >= price.getMaterialPrice()) {
							inv.addItem(item);
							BedWars.getPlayer(player.getName()).getGameData().resources -= price.getMaterialPrice();
							menu.show(player);
							return;	
						}
						player.sendMessage(BedWars.get().getPrefix("c") + Lang.send(player, new String[] {
								"You don't have enough materials", "У тебя недостаточно материалов"	
						}));
					}
				});
			}
			return menu;
		}
		return null;
	}

}

package net.novaplay.bedwars.arena.shop;

import cn.nukkit.Player;
import cn.nukkit.inventory.Inventory;
import cn.nukkit.item.Item;
import net.novaplay.bedwars.BedWars;
import net.novaplay.bedwars.arena.Arena;
import net.novaplay.bedwars.arena.BWParams;
import net.novaplay.bedwars.arena.shop.ShopPrice.PriceItem;
import net.novaplay.core.lang.Lang;
import ru.ragnok123.menuAPI.form.impl.SimpleFormMenu;
import ru.ragnok123.menuAPI.form.impl.elements.Button;
import ru.ragnok123.menuAPI.form.impl.response.ButtonResponse;

public class FormShop extends BWShop {

	
	public void onOpen(Player player, Arena a) {
		SimpleFormMenu menu = new SimpleFormMenu(Lang.send(player, new String[] {"&l&eSHOP", "&l&eМАГАЗИН"}), "");
		for(int i = 0; i <=8; i++) {
			ShopCategory category = categories[i];
			menu.addButton(Lang.send(player, category.getTranslations()), new ButtonResponse() {
				@Override
				public void onResponse(Player player, Button button) {
					convert(player, category, a).show(player);
				}
				
			});
		}
		menu.show(player);
	}
	
	private SimpleFormMenu convert(Player player, ShopCategory ctg, Arena a) {
		SimpleFormMenu menu = new SimpleFormMenu(Lang.send(player, ctg.getTranslations()), "");
		switch(((BWParams)a.getParameters()).getBwType()) {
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
			menu.addButton(Lang.send(player, new String[] {"&cBack", "&cНазад"}), new ButtonResponse() {
				@Override
				public void onResponse(Player player, Button button) {
					onOpen(player, a);
				}
			});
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
			menu.addButton(Lang.send(player, new String[] {"&cBack", "&cНазад"}), new ButtonResponse() {
				@Override
				public void onResponse(Player player, Button button) {
					onOpen(player, a);
				}
			});
			return menu;
		}
		return null;
	}

}

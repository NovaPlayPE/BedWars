package net.novaplay.bedwars.arena.shop;

import cn.nukkit.Player;
import cn.nukkit.Server;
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

	
	public FormShop(ShopTemplate template) {
		super(template);
	}

	public void onOpen(Player player, Arena a) {
		SimpleFormMenu menu = new SimpleFormMenu(Lang.send(player, new String[] {"&l&eSHOP", "&l&eМАГАЗИН"}), "");
		for(int i = 0; i < categories.size(); i++) {
			ShopCategory category = categories.get(i);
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
		menu.addButton(Lang.send(player, new String[] {"&cBack", "&cНазад"}), new ButtonResponse() {
			@Override
			public void onResponse(Player player, Button button) {
				onOpen(player, a);
			}
		});
		switch(((BWParams)a.getParameters()).getBwType()) {
		case CLASSIC:
		case QUICK:
			for(ShopItem items : ctg.items) {
				Item item = items.getItem();            // block
				ShopPrice price = items.getPrice();     // 2
				Item material = template.getTemplate()[price.priceTier-1].getMaterial();  //     bronze
				Item priceItem = Item.get(material.getId(),material.getDamage(),price.getPrice());  // 2 bronzes
				String itemName = item.getCustomName().toUpperCase() + " x" + String.valueOf(item.getCount()); // BLOCKS X2
				String stringPrice = Lang.send(player, new String[] {"Price: %0 %1", "Цена: %0 %1"}, new String[] {String.valueOf(price.getPrice()), PriceItem.matchItem(priceItem).getTranslated(player)});
				String finalItem = itemName + " | " + stringPrice;      // BLOCKS x2 | Price: 2 bronzes

				menu.addButton(finalItem, new ButtonResponse() {
					public void onResponse(Player player, Button button) {
						Inventory inv = player.getInventory();
						if(inv.contains(priceItem)) {
							ShopBuyEvent ev = new ShopBuyEvent(player, item, priceItem, items.getReveiceValues());
							Server.getInstance().getPluginManager().callEvent(ev);
							if(!ev.isCancelled()) {
								inv.removeItem(priceItem);
								inv.addItem(items.getReveiceValues());
							}
							menu.show(player);
							return;
						}
						player.sendMessage(BedWars.get().getPrefix("c") + Lang.send(player, new String[] {
							"You don't have enough ", "У тебя недостаточно"	
						}) + PriceItem.matchItem(priceItem).getTranslated(player));
					}
				});
			}
			return menu;
		}
		return null;
	}

}

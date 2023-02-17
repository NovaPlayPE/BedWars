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
import cn.nukkit.Player;
import cn.nukkit.Server;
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
	
	public InventoryShop(ShopTemplate template) {
		super(template);
		// TODO Auto-generated constructor stub
	}

	public void onOpen(Player player, Arena a) {
		InventoryMenu menu = new InventoryMenu();
		menu.setName(Lang.send(player, new String[] {"&l&eSHOP", "&l&eМАГАЗИН"}));
		menu.setDoubleChest();
		menu.setMainCategory(new InventoryCategory() {{
			setOnlyRead(true);
			for(int it = 0; it < categories.size(); it++) {
				ShopCategory category = categories.get(it);
				addElement(it, category.getInventoryIcon(player), new ItemClick() {
					@Override
					public void onClick(Player player, Item item) {
						openInventoryCategory(player, category);
					}
				});
			}
		}});
		for(int i = 0; i < categories.size(); i++) {
			ShopCategory ctg = categories.get(i);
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
		category.setOnlyRead(true);
		for(int it = 0; it < categories.size(); it++) {
			ShopCategory c = categories.get(it);
			category.addElement(it, c.getInventoryIcon(player), new ItemClick() {
				@Override
				public void onClick(Player player, Item item) {
					openInventoryCategory(player, c);
				}
			});
		}
		switch(((BWParams)a.getParameters()).getBwType()) {
		case CLASSIC:
		case QUICK:
			int i = 18;
			for(ShopItem items : ctg.items) {
				Item item = items.getItem();            // SWORD
				ShopPrice price = items.getPrice();     //5
				//Item priceItem = price.getItemPrice();
				Item material = template.getTemplate()[price.priceTier-1].getMaterial();  //     Iron
				Item priceItem = Item.get(material.getId(),material.getDamage(),price.getPrice());  // 5 irons
				String stringPrice = Lang.send(player, new String[] {"Price: %0 %1", "Цена: %0 %1"}, new String[] {String.valueOf(price.getPrice()), PriceItem.matchItem(priceItem).getTranslated(player)});
				category.addElement(i, item, new ItemClick() {
					@Override
					public void onClick(Player player, Item itemm) {
						Inventory inv = player.getInventory();
						if(inv.contains(priceItem)) {
							ShopBuyEvent ev = new ShopBuyEvent(player, item, priceItem, items.getReveiceValues());
							Server.getInstance().getPluginManager().callEvent(ev);
							if(!ev.isCancelled()) {
								inv.removeItem(priceItem);
								inv.addItem(items.getReveiceValues());
							}
							return;
						}
						player.sendMessage(BedWars.get().getPrefix("c") + Lang.send(player, new String[] {
								"You don't have enough ", "У тебя недостаточно"	
						}) + PriceItem.matchItem(priceItem).getTranslated(player));
					}
				});
				i++;
			}
			category.addElement(49, Item.get(Item.WOOL,14,1).setCustomName(Lang.send(player, new String[] {"&cBACK","&cНАЗАД"})), new ItemClick() {
				public void onClick(Player player, Item it) {
					menu.openMainCategory(player);
				}
			});
			return category;
		}
		return null;
	}

}

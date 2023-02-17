package net.novaplay.bedwars.arena.shop;

import java.util.*;
import cn.nukkit.Player;
import cn.nukkit.item.Item;
import cn.nukkit.item.ItemPotion;
import net.novaplay.core.lang.Lang;

public class ShopCategory {
	
	public ArrayList<ShopItem> items = new ArrayList<ShopItem>();
	
	public static int MAIN = 0;
	public static int BLOCK = 0;
	public static int WEAPONS = 1;
	public static int ARMOR = 2;
	public static int BOWS = 3;
	public static int PICKAXES = 4;
	public static int POTIONS = 5;
	public static int CHESTS = 6;
	public static int SPECIAL_ITEMS = 7;
	public static int UPGRADES = 8;
	
	public BWShop shop;
	protected int categoryId;
	
	public ShopCategory(BWShop shop, int categoryId) {
		this.shop = shop;
		this.categoryId = categoryId;
	}
	
	public int getCategoryId() {
		return categoryId;
	}
	
	public String[] getTranslations() {
		switch(categoryId) {
		case 0:
			return new String[] {"&l&eBLOCKS", "&l&eБЛОКИ"};
		case 1:
			return new String[] {"&l&2WEAPONS", "&l&2ОРУЖИЕ"};
		case 2:
			return new String[] {"&l&9ARMOR", "&l&9БРОНЯ"};
		case 3:
			return new String[] {"&l&4BOWS", "&l&4ЛУКИ"};
		case 4:
			return new String[] {"&l&dPICKAXES", "&l&dКИРКИ"};
		case 5:
			return new String[] {"&l&fPOTIONS", "&l&fЗЕЛЬЯ"};
		case 6:
			return new String[] {"&l&aCHESTS", "&l&aСУНДУКИ"};
		case 7:
			return new String[] {"&l&bSPECIAL ITEMS", "&l&bСПЕЦИАЛЬНЫЕ ВЕШИ"};
		case 8:
			return new String[] {"&l&9U&bP&gG&aR&8A&eD&4E&2S", "&l&9У&bЛ&gУ&aЧ&8Ш&eЕ&4Г&2И&6Я"};
		}
		return null;
	}
	
	public Item getInventoryIcon(Player p) {
		switch(categoryId) {
		case 0:
			return Item.get(Item.SANDSTONE).setCustomName(Lang.send(p, getTranslations()));
		case 1:
			return Item.get(Item.IRON_SWORD).setCustomName(Lang.send(p, getTranslations()));
		case 2:
			return Item.get(Item.DIAMOND_CHESTPLATE).setCustomName(Lang.send(p, getTranslations()));
		case 3:
			return Item.get(Item.BOW).setCustomName(Lang.send(p, getTranslations()));
		case 4:
			return Item.get(Item.GOLDEN_PICKAXE).setCustomName(Lang.send(p, getTranslations()));
		case 5:
			return Item.get(Item.POTION, ItemPotion.INSTANT_HEALTH).setCustomName(Lang.send(p, getTranslations()));
		case 6:
			return Item.get(Item.CHEST).setCustomName(Lang.send(p, getTranslations()));
		case 7:
			return Item.get(Item.TNT).setCustomName(Lang.send(p, getTranslations()));
		case 8:
			return Item.get(Item.ANVIL).setCustomName(Lang.send(p, getTranslations()));
		}
		return null;
	}
	
	public void addShopItem(ShopItem item) {
		items.add(item);
	}
	
}
package net.novaplay.bedwars.arena.shop;

import java.util.*;
import cn.nukkit.Player;

public abstract class ShopCategory {
	
	public ArrayList<ShopItem> items = new ArrayList<ShopItem>();
	
	public static int MAIN = 0;
	public static int BLOCK = 1;
	public static int WEAPONS = 2;
	public static int ARMOR = 3;
	public static int BOWS = 4;
	public static int PICKAXES = 5;
	public static int FOOD = 6;
	public static int POTIONS = 7;
	public static int CHESTS = 8;
	public static int SPECIAL_ITEMS = 9;
	
	public BWShop shop;
	protected int categoryId;
	
	public ShopCategory(BWShop shop, int categoryId) {
		this.shop = shop;
		this.categoryId = categoryId;
	}
	
	public void addShopItem(ShopItem item) {
		items.add(item);
	}
	
	public abstract void openCategory(Player player);
	
}
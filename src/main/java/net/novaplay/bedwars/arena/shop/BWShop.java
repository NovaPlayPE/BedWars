package net.novaplay.bedwars.arena.shop;

import cn.nukkit.Player;

public abstract class BWShop {
	
	protected ShopCategory[] categories = new ShopCategory[10];
	
	public BWShop() {
		loadCategories();
	}
	
	public abstract void loadCategories();
	
	public void addCategory(ShopCategory category) {
		
	}
	
	
}
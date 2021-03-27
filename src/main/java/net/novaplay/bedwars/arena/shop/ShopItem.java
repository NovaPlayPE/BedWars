package net.novaplay.bedwars.arena.shop;

import cn.nukkit.item.Item;

public class ShopItem {
	
	private Item item;
	private ShopPrice price;
	
	public ShopItem(Item item, ShopPrice price) {
		this.item = item;
		this.price = price;
	}
	
	public Item getItem() {
		return this.item;
	}
	
	public ShopPrice getPrice() {
		return this.price;
	}
	
}
package net.novaplay.bedwars.arena.shop;

import cn.nukkit.item.Item;

public class ShopItem {
	
	private Item item;
	private ShopPrice price;
	private Item[] give;
	
	public ShopItem(Item item, ShopPrice price) {
		this(item, price, new Item[] {item});
	}
	
	public ShopItem(Item item, ShopPrice price, Item[] give) {
		this.item = item;
		this.price = price;
		this.give = give;
	}
	
	public ShopItem addNBT(String key, Object value) {
		if(value instanceof String) {
			this.item.getNamedTag().putString(key, (String)value);
		} else if(value instanceof Integer) {
			this.item.getNamedTag().putInt(key, (int)value);
		} else if(value instanceof Boolean) {
			this.item.getNamedTag().putBoolean(key, (boolean)value);
		}
		//this.item.getNamedTag().put
		return this;
	}
	
	public Object getNBT(String key) {
		return this.item.getNamedTag().get(key).parseValue();
	}
	
	public Item getItem() {
		return this.item;
	}
	
	public ShopPrice getPrice() {
		return this.price;
	}
	
	public Item[] getReveiceValues() {
		return this.give;
	}
	
}
package net.novaplay.bedwars.arena.shop;

import cn.nukkit.Player;
import cn.nukkit.item.Item;
import net.novaplay.core.NovaCore;
import net.novaplay.core.player.NPlayer;

public class ShopPrice {
	
	public enum PriceItem{
		BRONZ("Bronze", "Бронз"), SILVER("Silver", "Железо"), GOLD("Gold","Золото"), CLOCK("",""), REDSTONE("","");
		PriceItem(String eng, String rus){
			this.eng = eng;
			this.rus = rus;
		}
		private String eng;
		private String rus;
		
		public String getTranslated(Player p) {
			NPlayer pl = NovaCore.getPlayer(p.getName());
			if(pl.getLanguage().equals("rus")) {
				return rus;
			} else {
				return eng;
			}
		}
	}
	
	protected PriceItem item;
	protected int price;
	protected int materialPrice;
	
	public ShopPrice(PriceItem item, int price, int materialPrice) {
		this.item = item;
		this.price = price;
		this.materialPrice = materialPrice;
	}
	
	public int getPrice() {
		return this.price;
	}
	
	public int getMaterialPrice() {
		return this.materialPrice;
	}
	
	public PriceItem getPriceData() {
		return item;
	}
	
	public Item getItemPrice() {
		switch(item) {
		case BRONZ:
			return new Item(Item.BRICK, 0 ,getPrice());
		case SILVER:
			return new Item(Item.IRON_INGOT, 0, getPrice());
		case GOLD:
			return new Item(Item.GOLD_INGOT, 0, getPrice());
		}
		return null;
	}
	
}
package net.novaplay.bedwars.arena.shop;

import cn.nukkit.Player;
import cn.nukkit.item.Item;
import cn.nukkit.item.ItemDye;
import net.novaplay.core.NovaCore;
import net.novaplay.core.player.NPlayer;

public class ShopPrice {
	
	public enum PriceItem{
		BRONZ("Bronze", "Бронз"),
		IRON("Iron", "Железо"),
		GOLD("Gold","Золото"),
		CLOCK("",""),
		REDSTONE("",""),
		DIAMOND("Diamond", "Алмаз"),
		EMERALD("Emerald","Изумруд"),
		LAPIS("Lapis", "Лапис"),
		UNDEFINED("","");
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
		
		public static PriceItem matchItem(Item item) {
			if(item.getId() == Item.BRICK) {
				return PriceItem.BRONZ;
			} else if(item.getId() == Item.IRON_INGOT) {
				return PriceItem.IRON;
			} else if(item.getId() == Item.GOLD_INGOT) {
				return PriceItem.GOLD;
			} else if(item.getId() == Item.DIAMOND) {
				return PriceItem.DIAMOND;
			} else if(item.getId() == Item.REDSTONE_DUST) {
				return PriceItem.REDSTONE;
			} else if(item.getId() == Item.EMERALD) {
				return PriceItem.EMERALD;
			} else if(item.getId() == Item.DYE && item.getDamage() == ItemDye.LAPIS_LAZULI) {
				return PriceItem.LAPIS;
			} else if(item.getId() == Item.CLOCK) {
				return PriceItem.CLOCK;
			} else {
				return PriceItem.UNDEFINED;
			}
		}
	}
	
	protected int priceTier;
	protected int price;
	protected int materialPrice;
	
	public ShopPrice(int priceTier, int price, int materialPrice) {
		this.priceTier = priceTier;
		this.price = price;
		this.materialPrice = materialPrice;
	}
	
	public int getPrice() {
		return this.price;
	}
	
	public int getMaterialPrice() {
		return this.materialPrice;
	}
	
	/*public Item getItemPrice() {
		switch(item) {
		case BRONZ:
			return new Item(Item.BRICK, 0 ,getPrice());
		case IRON:
			return new Item(Item.IRON_INGOT, 0, getPrice());
		case GOLD:
			return new Item(Item.GOLD_INGOT, 0, getPrice());
		}
		return null;
	}*/
	
}
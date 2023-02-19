package net.novaplay.bedwars.arena.shop;

import cn.nukkit.Player;
import cn.nukkit.event.Cancellable;
import cn.nukkit.event.Event;
import cn.nukkit.event.HandlerList;
import cn.nukkit.item.Item;
import lombok.Getter;

public class ShopBuyEvent extends Event implements Cancellable {
	
	private static final HandlerList handlers = new HandlerList();
	public static HandlerList getHandlers() {
        return handlers;
    }
	@Getter
	private Player player;
	@Getter
	private Item mainItem;
	@Getter
	private Item priceItem;
	@Getter
	private Item[] items;
	
	public ShopBuyEvent(Player p, Item mainItem, Item priceItem, Item[] items) {
		this.player = p;
		this.mainItem = mainItem;
		this.priceItem = priceItem;
		this.items = items;
	}
	
}
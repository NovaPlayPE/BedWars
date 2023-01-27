package net.novaplay.bedwars.arena.shop;

import cn.nukkit.Player;
import cn.nukkit.event.Cancellable;
import cn.nukkit.event.Event;
import cn.nukkit.event.HandlerList;
import cn.nukkit.item.Item;

public class ShopBuyEvent extends Event implements Cancellable {
	
	private static final HandlerList handlers = new HandlerList();
	private Player player;
	private Item[] item;
	
	public ShopBuyEvent(Player p, Item[] i) {
		this.player = p;
		this.item = i;
	}
	
}
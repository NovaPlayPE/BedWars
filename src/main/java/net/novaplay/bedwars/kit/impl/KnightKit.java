package net.novaplay.bedwars.kit.impl;

import cn.nukkit.Player;
import cn.nukkit.event.entity.EntityDamageByEntityEvent;
import cn.nukkit.event.player.PlayerInteractEvent;
import cn.nukkit.item.Item;
import cn.nukkit.item.enchantment.Enchantment;
import net.novaplay.api.kits.Kit;
import net.novaplay.core.lang.Lang;

public class KnightKit implements Kit {

	public String getName() {
		return "KNIGHT";
	}
	
	public String getDescription(Player p) {
		String description = Lang.send(p, new String[] {
				"&aWhen you buy kit Knight, you get this:\n&e- stone sword\n&e- knockback stick\n&- chain chestplate x1\n&bPrice: &f5000&ecoins",
				"&aЕсли ты купишь класс Рыцарь, ты получишь:\n&e- Каменный меч\n&e- Палку для откидывания\n&- Кольчужную броню x1\n&bЦена: &f5000&eмонет"
		});
		return description;
	}
	
	@Override
	public void giveKit(Player p) {
		Item stick = Item.get(Item.STICK);
		stick.addEnchantment(Enchantment.getEnchantment(Enchantment.ID_KNOCKBACK).setLevel(2));
		p.getInventory().addItem(Item.get(Item.STONE_SWORD),stick);
		p.getInventory().setArmorItem(1, Item.get(Item.CHAIN_CHESTPLATE));

	}

	@Override
	public void useItem(PlayerInteractEvent e) {
		// TODO Auto-generated method stub

	}

	@Override
	public void useDanage(EntityDamageByEntityEvent e) {
		// TODO Auto-generated method stub

	}

	@Override
	public void kill(Player damager, Player target) {
		// TODO Auto-generated method stub

	}
	
	public Kit clone(){
		return new KnightKit();
	}

	@Override
	public void respawn(Player p) {
		// TODO Auto-generated method stub
		
	}

}

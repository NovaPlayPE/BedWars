package net.novaplay.bedwars.kit.impl;

import cn.nukkit.Player;
import cn.nukkit.event.entity.EntityDamageByEntityEvent;
import cn.nukkit.event.player.PlayerInteractEvent;
import cn.nukkit.item.Item;
import cn.nukkit.item.enchantment.Enchantment;
import net.novaplay.api.minigames.kits.Kit;
import net.novaplay.bedwars.BedWars;
import net.novaplay.bedwars.arena.Arena;
import net.novaplay.bedwars.arena.object.BWTeam;
import net.novaplay.bedwars.arena.object.Upgrade;
import net.novaplay.bedwars.util.Constants;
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
		Arena a = (Arena) BedWars.get().getArenaManager().getArenaByPlayer(p);
		BWTeam team = a.getTeam(p);
		Item stick = Item.get(Item.STICK).setCustomName(Constants.KNOCKBACK_STICK);
		//stick.addEnchantment(Enchantment.getEnchantment(Enchantment.ID_KNOCKBACK).setLevel(2));
		Item sword = Item.get(Item.STONE_SWORD);
		if(team.hasUpgrade(Upgrade.SHARPNESS)) {
			sword.addEnchantment(Enchantment.get(Enchantment.ID_DAMAGE_ALL).setLevel(2));
		}
		p.getInventory().setItem(0, sword);
		p.getInventory().addItem(stick);
		p.getInventory().setArmorItem(1, Item.get(Item.CHAIN_CHESTPLATE));
		p.getInventory().setArmorItem(2, Item.get(Item.CHAIN_LEGGINGS));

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
		giveKit(p);
	}

}

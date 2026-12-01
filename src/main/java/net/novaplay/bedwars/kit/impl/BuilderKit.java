package net.novaplay.bedwars.kit.impl;

import cn.nukkit.Player;
import cn.nukkit.item.Item;
import cn.nukkit.event.entity.EntityDamageByEntityEvent;
import cn.nukkit.event.player.PlayerInteractEvent;
import net.novaplay.api.minigames.kits.Kit;
import net.novaplay.core.lang.Lang;

public class BuilderKit implements Kit {

	public String getName() {
		return "BUILDER";
	}
	
	@Override
	public String getDescription(Player p) {
		String description = Lang.send(p, new String[] {
				"&aIf you buy kit &dBuilder&a, you get this:\n&e- wooden pickaxe\n&e- blocks x64\n&e- apple x4\n&bPrice: &f5000&ecoins",
				"&aЕсли ты купишь класс &dBuilder&a, ты получишь:\n&e- деревянная кирка\n&e- блоки x64\n&e- яблоко x4\n&bЦена: &f5000&eмонет"
		});
		return description;
	}
	
	@Override
	public void giveKit(Player p) {
		p.getInventory().addItem(Item.get(Item.WOODEN_PICKAXE),Item.get(Item.SANDSTONE,0,32),Item.get(Item.APPLE,0,4));
	}

	@Override
	public void useItem(PlayerInteractEvent e) {
	}

	@Override
	public void useDanage(EntityDamageByEntityEvent e) {
	}

	@Override
	public void kill(Player damager, Player target) {
	}
	
	public Kit clone() {
		return new BuilderKit();
	}

	@Override
	public void respawn(Player p) {
		// TODO Auto-generated method stub
		
	}

}

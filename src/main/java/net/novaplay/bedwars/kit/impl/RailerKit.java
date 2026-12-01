package net.novaplay.bedwars.kit.impl;

import cn.nukkit.Player;
import cn.nukkit.event.entity.EntityDamageByEntityEvent;
import cn.nukkit.event.player.PlayerInteractEvent;
import cn.nukkit.item.Item;
import net.novaplay.api.minigames.kits.Kit;
import net.novaplay.bedwars.util.Constants;
import net.novaplay.core.lang.Lang;

public class RailerKit implements Kit {

	public String getName() {
		return "RAILER";
	}
	
	public String getDescription(Player p) {
		String description = Lang.send(p, new String[] {
				"&aWhen you buy kit &4Railer&a, you get this:\n&e- builder egg x2\n&e- apple x4\n&cOnly for VIP and above",
				"&aЕсли ты купишь класс &4Рельщик&a, ты получишь:\n&e- Яйцо строителя x2\n&e- Яблоко x4\n&cТолько для VIP и выше"
		});
		return description;
	}
	
	@Override
	public void giveKit(Player p) {
		Item item = new Item(Item.PRISMARINE_CRYSTALS,0,2);
		item.setCustomName(Constants.BRIDGE);
		p.getInventory().addItem(item, Item.get(Item.APPLE,0,4));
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

	@Override
	public void respawn(Player p) {
		// TODO Auto-generated method stub

	}

	@Override
	public Kit clone() {
		// TODO Auto-generated method stub
		return null;
	}

}

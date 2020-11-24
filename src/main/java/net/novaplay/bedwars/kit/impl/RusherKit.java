package net.novaplay.bedwars.kit.impl;

import cn.nukkit.Player;
import cn.nukkit.event.entity.EntityDamageByEntityEvent;
import cn.nukkit.event.player.PlayerInteractEvent;
import cn.nukkit.item.Item;
import net.novaplay.api.kits.Kit;
import net.novaplay.core.lang.Lang;

public class RusherKit implements Kit {

	public String getName() {
		return "RUSHER";
	}
	
	public String getDescription(Player p) {
		String description = Lang.send(p, new String[] {
				"&aWhen you buy kit &6Rusher&a, you get this:\n&e- Builder egg x1\n&e- Wooden sword x1\n&e- Wooden pickaxe x1\n&e- Sandstone x16\n&e- Apple x2\n&bPrice: &f3000&ecoins",
				"&aЕсли ты купишь класс &6Рашер&a, ты получишь:\n&e- Яйцо строителя x1\n&e- Деревянный меч x1\n&e- Деревянная кирка x1\n&e- Песочный камень x16\n&e- Яблоко x2\n&bЦена: &f3000&eмонет"
		});
		return description;
	}
	
	@Override
	public void giveKit(Player p) {
		Item item = new Item(Item.PRISMARINE_CRYSTALS,0,2);
		item.setCustomName("§6Bridge Builder");
		p.getInventory().addItem(Item.get(Item.WOODEN_SWORD,0,1), Item.get(Item.SANDSTONE,0,5), Item.get(Item.WOODEN_PICKAXE,0,1),item);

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

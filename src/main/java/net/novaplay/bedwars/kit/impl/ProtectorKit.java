package net.novaplay.bedwars.kit.impl;

import cn.nukkit.Player;
import cn.nukkit.event.entity.EntityDamageByEntityEvent;
import cn.nukkit.event.player.PlayerInteractEvent;
import cn.nukkit.item.Item;
import cn.nukkit.item.enchantment.Enchantment;
import net.novaplay.api.minigames.kits.Kit;
import net.novaplay.bedwars.util.Constants;
import net.novaplay.core.lang.Lang;

public class ProtectorKit implements Kit {

	public String getName() {
		return "PROTECTOR";
	}
	
	public String getDescription(Player p) {
		String description = Lang.send(p, new String[] {
				"&aWhen you buy kit &cProtector&a, you get this:\n&e- sandstone x16\n&e- end blocks x32\n&e- Knockback stick x1\n&e- Apple x4\n&cOnly for VIP and above",
				"&aЕсли ты купишь класс &cЗащитник&a, ты получишь:\n&e- Песочный камень x16\n&e- Камент края x32\n&e- Палка для откидывания x1\n&e- Яблоко x4\n&cТолько для VIP и выше"
		});
		return description;
	}
	
	@Override
	public void giveKit(Player p) {
		Item stick = Item.get(Item.STICK).setCustomName(Constants.KNOCKBACK_STICK);
		p.getInventory().addItem(Item.get(Item.SANDSTONE,0,16), Item.get(Item.END_STONE,0,32),stick ,Item.get(Item.APPLE,0,4));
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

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
		item.setCustomName(Constants.BRIDGE);
		Arena a = (Arena) BedWars.get().getArenaManager().getArenaByPlayer(p);
		BWTeam team = a.getTeam(p);
		Item sword = Item.get(Item.STONE_SWORD);
		if(team.hasUpgrade(Upgrade.SHARPNESS)) {
			sword.addEnchantment(Enchantment.get(Enchantment.ID_DAMAGE_ALL).setLevel(2));
		}
		p.getInventory().setItem(0, sword);
		p.getInventory().addItem(Item.get(Item.SANDSTONE,0,5), Item.get(Item.WOODEN_PICKAXE,0,1),item);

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

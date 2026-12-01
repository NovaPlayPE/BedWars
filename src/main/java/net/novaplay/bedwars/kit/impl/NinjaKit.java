package net.novaplay.bedwars.kit.impl;

import cn.nukkit.Player;
import cn.nukkit.event.entity.EntityDamageByEntityEvent;
import cn.nukkit.event.player.PlayerInteractEvent;
import cn.nukkit.potion.Effect;
import net.novaplay.api.minigames.kits.Kit;
import net.novaplay.core.lang.Lang;

public class NinjaKit implements Kit {

	public String getName() {
		return "NINJA";
	}
	
	public String getDescription(Player p) {
		String description = Lang.send(p, new String[] {
				"&aWhen you buy kit &eNinja&a, you get this:\n&e- speex 1.2x\n&e- every third hit is critical\n&cOnly for VGP",
				"&aЕсли ты купишь класс &eНиндзя&a, ты получишь:\n&e- Скорость 1.2x\n&e- Каждый 3 удар летальный\n&cТолько для VGP"
		});
		return description;
	}
	
	@Override
	public void giveKit(Player p) {
		p.addEffect(Effect.getEffect(Effect.SPEED).setDuration(9999999));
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
	public Kit clone() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void respawn(Player p) {
		p.addEffect(Effect.getEffect(Effect.SPEED).setDuration(9999999));
	}

}

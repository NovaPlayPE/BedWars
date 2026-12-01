package net.novaplay.bedwars.kit.impl;

import cn.nukkit.Player;
import cn.nukkit.event.entity.EntityDamageByEntityEvent;
import cn.nukkit.event.player.PlayerInteractEvent;
import net.novaplay.api.minigames.kits.Kit;
import net.novaplay.core.lang.Lang;

public class SlayerKit implements Kit {
	
	private int minHP = 10;
	private int maxHP = 30;
	
	private int HP = 14;
	
	public String getName() {
		return "SLAYER";
	}
	
	public String getDescription(Player p) {
		String description = Lang.send(p, new String[] {
				"&aWhen you buy kit &2Slayer&a, you get this:\n&e-at beginning you have &c5 &ehearts\n&e- every kill you will gain &c1 &eheart\n&cOnly for MVP and above",
				"&aЕсли ты купишь класс &2Убийца&a, ты получишь:\n&e- В начале у тебя &c5 &eсердец\n&e- За каждое убийство ты получишь &c0.5 &eсердечка\n&cТолько для MVP и выше"
		});
		return description;
	}
	
	@Override
	public void giveKit(Player p) {
		p.setMaxHealth(minHP);
		p.setHealth(HP);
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
		if(HP < maxHP) {
			HP += 2;
			damager.setHealth(HP);
			damager.setMaxHealth(HP);
		}

	}

	@Override
	public void respawn(Player p) {

	}

	@Override
	public Kit clone() {
		// TODO Auto-generated method stub
		return null;
	}

}

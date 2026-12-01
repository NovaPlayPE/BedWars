package net.novaplay.bedwars.kit.impl;

import cn.nukkit.Player;
import cn.nukkit.event.entity.EntityDamageByEntityEvent;
import cn.nukkit.event.player.PlayerInteractEvent;
import cn.nukkit.item.Item;
import cn.nukkit.potion.Effect;
import net.novaplay.api.minigames.kits.Kit;
import net.novaplay.api.utils.ActivableItem;
import net.novaplay.api.utils.Utils;
import net.novaplay.bedwars.BedWars;
import net.novaplay.bedwars.arena.object.GameData;
import net.novaplay.core.lang.Lang;

public class GhostKit implements Kit {

	private int hits = 0;
	
	public String getName() {
		return "GHOST";
	}
	
	@Override
	public String getDescription(Player p) {
		String description = Lang.send(p, new String[] {
				"&aWhen you buy kit &fGhost&a, you get this:\n&e- for every 5 kills you get gtick for being invisible for 5 seconds\n&bPrice: &f10000&ecoins",
				"&aЕсли ты купишь класс &fПризрак&a, ты получишь:\n&e- За каждые 5 убийств ты получишь предмет для становления невидимым на 5 секунд\n&bЦена: &f10000&eмонет"
		});
		return description;
	}
	
	@Override
	public void giveKit(Player p) {
		// TODO Auto-generated method stub

	}

	@Override
	public void useItem(PlayerInteractEvent e) {

	}

	@Override
	public void useDanage(EntityDamageByEntityEvent e) {
		if(e.getDamager() instanceof Player) {	
			Player p = (Player)e.getDamager();
			GameData data = BedWars.getPlayer(p.getName().toLowerCase()).getGameData();
			if(data.getKills() % 5 == 0) {
				ActivableItem item = new ActivableItem(Item.STICK, new String[] {"&l&fMake me invisible", "&l&fСтать невидимым"}, pl -> {
					Utils.reduceItem(p, p.getInventory().getItemInHand());
					Effect invis = Effect.getEffect(Effect.INVISIBILITY);
					invis.setAmplifier(1);
					invis.setDuration(100);
					p.addEffect(invis);
					Item[] items = new Item[4];
					for(int i = 0; i <=3; i++) {
						items[i] = p.getInventory().getArmorItem(i);
						p.getInventory().setArmorItem(0, Item.get(Item.AIR));
					}
					p.getServer().getScheduler().scheduleDelayedTask(new Runnable() {
						public void run() {
							for(int i = 0; i <=3; i++) {
								p.getInventory().setArmorItem(i, items[i]);
							}
						}
					},100);
				});
				item.giveItem(p);
			}
		}
	}

	@Override
	public void kill(Player damager, Player target) {
		// TODO Auto-generated method stub

	}
	
	public Kit clone(){
		return new GhostKit();
	}

	@Override
	public void respawn(Player p) {
		// TODO Auto-generated method stub
		
	}

}

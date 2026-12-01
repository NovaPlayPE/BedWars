package net.novaplay.bedwars.kit.impl;

import cn.nukkit.Player;
import cn.nukkit.entity.projectile.EntitySnowball;
import cn.nukkit.item.Item;
import cn.nukkit.item.enchantment.Enchantment;
import cn.nukkit.nbt.tag.CompoundTag;
import cn.nukkit.nbt.tag.DoubleTag;
import cn.nukkit.nbt.tag.FloatTag;
import cn.nukkit.nbt.tag.ListTag;
import cn.nukkit.event.entity.EntityDamageByEntityEvent;
import cn.nukkit.event.player.PlayerInteractEvent;
import net.novaplay.bedwars.BWPlayer;
import net.novaplay.bedwars.BedWars;
import net.novaplay.bedwars.arena.Arena;
import net.novaplay.bedwars.entity.FireballEntity;
import net.novaplay.bedwars.util.Constants;
import net.novaplay.api.minigames.kits.Kit;
import net.novaplay.api.utils.ActivableItem;
import net.novaplay.core.lang.Lang;

public class WizzardKit implements Kit {

	private boolean reloaded = true;
	private ActivableItem posoch = new ActivableItem(Item.BLAZE_ROD, new String[] {"&l&aMAGIC ROD", "&l&aВОЛШЕБНЫЙ ПОСОХ"}, pl -> {
		Arena a = (Arena) BedWars.getInstance().getArenaManager().getArenaByPlayer(pl);
		BWPlayer d = BedWars.getPlayer(pl.getName());
		if(reloaded) {
			reloaded = false;
			CompoundTag nbt = new CompoundTag()
					.putList(new ListTag<DoubleTag>("Pos")
							.add(new DoubleTag("", pl.x))
							.add(new DoubleTag("", pl.y + pl.getEyeHeight()))
							.add(new DoubleTag("", pl.z)))
			        .putList(new ListTag<DoubleTag>("Motion")
			        		.add(new DoubleTag("", -Math.sin(pl.yaw / 180 * Math.PI) * Math.cos(pl.pitch / 180 * Math.PI)))
			        		.add(new DoubleTag("", -Math.sin(pl.pitch / 180 * Math.PI)))
			        		.add(new DoubleTag("", Math.cos(pl.yaw / 180 * Math.PI) * Math.cos(pl.pitch / 180 * Math.PI))))
			        .putList(new ListTag<FloatTag>("Rotation")
			        		.add(new FloatTag("", (float) pl.yaw))
			        		.add(new FloatTag("", (float) pl.pitch)))
			        .putString("kit_id", "wizard")
			        .putString("player",pl.getName())
			        .putString("team", a.getTeam(pl).getName());
			FireballEntity snowball = new FireballEntity(pl.chunk,nbt,pl);
			snowball.setMotion(snowball.getMotion().multiply(1.8));
			snowball.spawnToAll();
			pl.getServer().getScheduler().scheduleDelayedTask(new Runnable() {
				public void run() {
					reloaded = true;
					pl.sendMessage(Lang.send(pl, new String[] {
							"&aMagic rod was reloaded",
							"&aПосох зарядился"}));
				}
			},20*40);
		} else {
			pl.sendMessage(Lang.send(pl, new String[] {
					"&cMagic rod needs to charge to launch",
					"&cПосох нуждается в зарядке для выстрела"
			}));
		}
	});
	
	public String getName() {
		return "WIZZARD";
	}
	
	public String getDescription(Player p) {
		String description = Lang.send(p, new String[] {
				"&aWhen you buy kit &9Wizzard&a, you get this:\n&e- Ghast weapon x1\n&e- Knockback stick x1\n&bPrice: &f50&agems",
				"&aЕсли ты купишь класс &9Колдун&a, ты получишь:\n&e- Оружие гаста x1\n&e- Палка для откидывания x1\n&bЦена: &f50&aгемов"
		});
		return description;
	}
	
	@Override
	public void giveKit(Player p) {
		BWPlayer d = BedWars.getPlayer(p.getName());
		
		Item stick = Item.get(Item.STICK).setCustomName(Constants.KNOCKBACK_STICK);
		p.getInventory().addItem(posoch,stick);

	}

	@Override
	public void useItem(PlayerInteractEvent e) {
		Player p = e.getPlayer();
		BWPlayer d = BedWars.getPlayer(p.getName());
		Item item = e.getItem();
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
		return new WizzardKit();
	}

	@Override
	public void respawn(Player p) {
		BWPlayer d = BedWars.getPlayer(p.getName());
		Item stick = Item.get(Item.STICK).setCustomName(Constants.KNOCKBACK_STICK);
		p.getInventory().addItem(posoch,stick);
	}

}

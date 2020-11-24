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
import net.novaplay.bedwars.BWLang;
import net.novaplay.bedwars.BWPlayer;
import net.novaplay.bedwars.BedWars;
import net.novaplay.bedwars.entity.FireballEntity;
import net.novaplay.api.kits.Kit;
import net.novaplay.core.lang.Lang;
import net.novaplay.core.utils.ActivableItem;

public class WizzardKit implements Kit {

	private boolean reloaded = true;
	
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
		
		Item stick = Item.get(Item.STICK);
		stick.addEnchantment(Enchantment.getEnchantment(Enchantment.ID_KNOCKBACK).setLevel(2));
		
		ActivableItem posoch = new ActivableItem(Item.BLAZE_ROD, new String[] {}, pl -> {
			if(reloaded) {
				reloaded = false;
				CompoundTag nbt = new CompoundTag()
						.putList(new ListTag<DoubleTag>("Pos")
								.add(new DoubleTag("", p.x))
								.add(new DoubleTag("", p.y + p.getEyeHeight()))
								.add(new DoubleTag("", p.z)))
				        .putList(new ListTag<DoubleTag>("Motion")
				        		.add(new DoubleTag("", -Math.sin(p.yaw / 180 * Math.PI) * Math.cos(p.pitch / 180 * Math.PI)))
				        		.add(new DoubleTag("", -Math.sin(p.pitch / 180 * Math.PI)))
				        		.add(new DoubleTag("", Math.cos(p.yaw / 180 * Math.PI) * Math.cos(p.pitch / 180 * Math.PI))))
				        .putList(new ListTag<FloatTag>("Rotation")
				        		.add(new FloatTag("", (float) p.yaw))
				        		.add(new FloatTag("", (float) p.pitch)))
				        .putString("kit_id", "wizard")
				        .putString("player",p.getName())
				        .putString("team", d.getArena().getTeam(p).getName());
				FireballEntity snowball = new FireballEntity(p.chunk,nbt,p);
				snowball.setMotion(snowball.getMotion().multiply(1));
				snowball.spawnToAll();
				p.getServer().getScheduler().scheduleDelayedTask(new Runnable() {
					public void run() {
						reloaded = true;
						p.sendMessage(Lang.send(p, new String[] {
								"&aMagic rod was reloaded",
								"&aПосох зарядился"}));
					}
				},20*40);
			} else {
				p.sendMessage(Lang.send(p, new String[] {
						"&cMagic rod needs to charge to launch",
						"&cПосох нуждается в зарядке для выстрела"
				}));
			}
		});
		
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
		ActivableItem posoch = new ActivableItem(Item.BLAZE_ROD, new String[] {}, pl -> {
			if(reloaded) {
				reloaded = false;
				CompoundTag nbt = new CompoundTag()
						.putList(new ListTag<DoubleTag>("Pos")
								.add(new DoubleTag("", p.x))
								.add(new DoubleTag("", p.y + p.getEyeHeight()))
								.add(new DoubleTag("", p.z)))
				        .putList(new ListTag<DoubleTag>("Motion")
				        		.add(new DoubleTag("", -Math.sin(p.yaw / 180 * Math.PI) * Math.cos(p.pitch / 180 * Math.PI)))
				        		.add(new DoubleTag("", -Math.sin(p.pitch / 180 * Math.PI)))
				        		.add(new DoubleTag("", Math.cos(p.yaw / 180 * Math.PI) * Math.cos(p.pitch / 180 * Math.PI))))
				        .putList(new ListTag<FloatTag>("Rotation")
				        		.add(new FloatTag("", (float) p.yaw))
				        		.add(new FloatTag("", (float) p.pitch)))
				        .putString("kit_id", "wizard")
				        .putString("player",p.getName())
				        .putString("team", d.getArena().getTeam(p).getName());
				FireballEntity snowball = new FireballEntity(p.chunk,nbt,p);
				snowball.setMotion(snowball.getMotion().multiply(1));
				snowball.spawnToAll();
				p.getServer().getScheduler().scheduleDelayedTask(new Runnable() {
					public void run() {
						reloaded = true;
						p.sendMessage(Lang.send(p, new String[] {
								"&aMagic rod was reloaded",
								"&aПосох зарядился"}));
					}
				},20*40);
			} else {
				p.sendMessage(Lang.send(p, new String[] {
						"&cMagic rod needs to charge to launch",
						"&cПосох нуждается в зарядке для выстрела"
				}));
			}
		});
		p.getInventory().addItem(posoch);
	}

}

package net.novaplay.bedwars.util;

import java.util.HashMap;

import cn.nukkit.Player;
import cn.nukkit.block.Block;
import cn.nukkit.entity.Entity;
import cn.nukkit.entity.projectile.EntityEgg;
import cn.nukkit.level.Position;
import cn.nukkit.scheduler.NukkitRunnable;
import net.novaplay.bedwars.BedWars;
import net.novaplay.bedwars.arena.Arena;
import net.novaplay.bedwars.entity.EggBuilderEntity;
import net.novaplay.core.NovaCore;

public class EggBuilderUtil {

	public EggBuilderUtil() {
		new NukkitRunnable() {
			public void run() {
				if(!EggBuilderUtil.bridges.isEmpty()) {
					for(Entity entity : EggBuilderUtil.bridges.keySet()) {
						if(entity instanceof EggBuilderEntity) {
							EggBuilderEntity egg = (EggBuilderEntity)entity;
							Player player = (Player)egg.shootingEntity;
							Position pos = egg.getPosition().clone();
							Arena a = (Arena) BedWars.getInstance().getArenaManager().getArenaByPlayer(player);
							if(!(player.getPosition().distance(pos) > 4.0)) continue;
							pos.clone().subtract(0.0,2.0,0.0).getLevel().setBlock(pos.clone().subtract(0.0,2.0,0.0),EggBuilderUtil.bridges.get(egg)); a.placedBlocks.add(pos.clone().subtract(0.0,2.0,0.0));
							pos.clone().subtract(0.0,2.0,0.0).subtract(0.0,0.0,1.0).getLevel().setBlock(pos.clone().subtract(0.0,2.0,0.0).subtract(0.0,0.0,1.0),EggBuilderUtil.bridges.get(egg));  a.placedBlocks.add(pos.clone().subtract(0.0,2.0,0.0).subtract(0.0,0.0,1.0));
							pos.clone().subtract(0.0,2.0,0.0).subtract(1.0,0.0,0.0).getLevel().setBlock(pos.clone().subtract(0.0,2.0,0.0).subtract(1.0,0.0,0.0),EggBuilderUtil.bridges.get(egg));  a.placedBlocks.add(pos.clone().subtract(0.0,2.0,0.0).subtract(1.0,0.0,0.0));
							pos.clone().subtract(0.0,2.0,0.0).add(0.0,0.0,1.0).getLevel().setBlock(pos.clone().subtract(0.0,2.0,0.0).add(0.0,0.0,1.0),EggBuilderUtil.bridges.get(egg)); a.placedBlocks.add(pos.clone().subtract(0.0,2.0,0.0).add(0.0,0.0,1.0));
							pos.clone().subtract(0.0,2.0,0.0).add(1.0,0.0,0.0).getLevel().setBlock(pos.clone().subtract(0.0,2.0,0.0).add(1.0,0.0,0.0),EggBuilderUtil.bridges.get(egg)); a.placedBlocks.add(pos.clone().subtract(0.0,2.0,0.0).add(1.0,0.0,0.0));
						}
					}
				}
			}
		}.runTaskTimer(NovaCore.getInstance(),(int)0L,(int)1L);
	}

	public static HashMap<Entity,Block> bridges = new HashMap<Entity,Block>();
	
}

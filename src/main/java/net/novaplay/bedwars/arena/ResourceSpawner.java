package net.novaplay.bedwars.arena;

import cn.nukkit.Server;
import cn.nukkit.entity.item.EntityItem;
import cn.nukkit.item.Item;
import cn.nukkit.nbt.tag.CompoundTag;
import net.novaplay.bedwars.BWType;
import net.novaplay.bedwars.BedWars;
import net.novaplay.bedwars.arena.object.MaterialSpawner;
import net.novaplay.bedwars.arena.object.BWTeam;
import net.novaplay.bedwars.arena.object.Material;

public class ResourceSpawner {
	
	public Arena arena = null;
	
	public ResourceSpawner(Arena arena) {
		this.arena = arena;
	}
	
	@SuppressWarnings("deprecation")
	public void spawnResources() {
		Server.getInstance().getScheduler().scheduleRepeatingTask(new Runnable() {
			@Override
			public void run() {
				if(arena.PHASE == Arena.GAME) {
					for(MaterialSpawner spawner : arena.getData().getMaterialSpawners()) {
						if(spawner.getMaterial().tier == Material.TIER_BASIC) {
							CompoundTag nbt = BedWars.getInstance().getItemNBT(spawner);
							EntityItem item = new EntityItem(arena.level.getChunk((int)spawner.getMaterializer().x >> 4,(int)spawner.getMaterializer().z >> 4), nbt);
							item.spawnToAll();
							Server.getInstance().getScheduler().scheduleDelayedTask(new Runnable() {
								public void run() {
									item.kill();
								}
							},spawner.delay());
						}
					}
					for(BWTeam team : arena.getTeams()) {
						if(team.players.size() > 0) {
							for(MaterialSpawner spawner : team.getMaterialSpawners()) {
								if(spawner.getMaterial().tier == Material.TIER_BASIC) {
									CompoundTag nbt = BedWars.getInstance().getItemNBT(spawner);
									EntityItem item = new EntityItem(arena.level.getChunk((int)spawner.getMaterializer().x >> 4,(int)spawner.getMaterializer().z >> 4), nbt);
									item.spawnToAll();
									Server.getInstance().getScheduler().scheduleDelayedTask(new Runnable() {
										public void run() {
											item.kill();
										}
									},spawner.delay());
								}
							}
						}
					}
				}
			}
		}, 20);
		Server.getInstance().getScheduler().scheduleRepeatingTask(new Runnable() {
			@Override
			public void run() {
				if(arena.PHASE == Arena.GAME) {
					for(MaterialSpawner spawner : arena.getData().getMaterialSpawners()) {
						if(spawner.getMaterial().tier == Material.TIER_BETTER) {
							CompoundTag nbt = BedWars.getInstance().getItemNBT(spawner);
							EntityItem item = new EntityItem(arena.level.getChunk((int)spawner.getMaterializer().x >> 4,(int)spawner.getMaterializer().z >> 4), nbt);
							item.spawnToAll();
							Server.getInstance().getScheduler().scheduleDelayedTask(new Runnable() {
								public void run() {
									item.kill();
								}
							},spawner.delay());
						}
					}
					for(BWTeam team : arena.getTeams()) {
						if(team.players.size() > 0) {
							for(MaterialSpawner spawner : team.getMaterialSpawners()) {
								if(spawner.getMaterial().tier == Material.TIER_BETTER) {
									CompoundTag nbt = BedWars.getInstance().getItemNBT(spawner);
									EntityItem item = new EntityItem(arena.level.getChunk((int)spawner.getMaterializer().x >> 4,(int)spawner.getMaterializer().z >> 4), nbt);
									item.spawnToAll();
									Server.getInstance().getScheduler().scheduleDelayedTask(new Runnable() {
										public void run() {
											item.kill();
										}
									},spawner.delay());
								}
							}
						}
					}
			}
			}
		}, 200);
		Server.getInstance().getScheduler().scheduleRepeatingTask(new Runnable() {
			@SuppressWarnings("deprecation")
			@Override
			public void run() {
				if(arena.PHASE == Arena.GAME) {
					for(MaterialSpawner spawner : arena.getData().getMaterialSpawners()) {
						if(spawner.getMaterial().tier == Material.TIER_UPGRADE) {
							CompoundTag nbt = BedWars.getInstance().getItemNBT(spawner);
							EntityItem item = new EntityItem(arena.level.getChunk((int)spawner.getMaterializer().x >> 4,(int)spawner.getMaterializer().z >> 4), nbt);
							item.spawnToAll();
							Server.getInstance().getScheduler().scheduleDelayedTask(new Runnable() {
								public void run() {
									item.kill();
								}
							},spawner.delay());
						}
					}
					for(BWTeam team : arena.getTeams()) {
						if(team.players.size() > 0) {
							for(MaterialSpawner spawner : team.getMaterialSpawners()) {
								if(spawner.getMaterial().tier == Material.TIER_UPGRADE) {
									CompoundTag nbt = BedWars.getInstance().getItemNBT(spawner);
									EntityItem item = new EntityItem(arena.level.getChunk((int)spawner.getMaterializer().x >> 4,(int)spawner.getMaterializer().z >> 4), nbt);
									item.spawnToAll();
									Server.getInstance().getScheduler().scheduleDelayedTask(new Runnable() {
										public void run() {
											item.kill();
										}
									},spawner.delay());
								}
							}
						}
					}
			}
			}
		}, 20*60);
		Server.getInstance().getScheduler().scheduleRepeatingTask(new Runnable() {
			@SuppressWarnings("deprecation")
			@Override
			public void run() {
				if(arena.PHASE == Arena.GAME) {
					for(MaterialSpawner spawner : arena.getData().getMaterialSpawners()) {
						if(spawner.getMaterial().tier == Material.TIER_EXTRA) {
							CompoundTag nbt = BedWars.getInstance().getItemNBT(spawner);
							EntityItem item = new EntityItem(arena.level.getChunk((int)spawner.getMaterializer().x >> 4,(int)spawner.getMaterializer().z >> 4), nbt);
							item.spawnToAll();
						}
					}
					for(BWTeam team : arena.getTeams()) {
						if(team.players.size() > 0) {
							for(MaterialSpawner spawner : team.getMaterialSpawners()) {
								if(spawner.getMaterial().tier == Material.TIER_EXTRA) {
									CompoundTag nbt = BedWars.getInstance().getItemNBT(spawner);
									EntityItem item = new EntityItem(arena.level.getChunk((int)spawner.getMaterializer().x >> 4,(int)spawner.getMaterializer().z >> 4), nbt);
									item.spawnToAll();
								}
							}
						}
					}
			}
			}
		}, 20*60);
		if(((BWParams)arena.getParameters()).getBwType() == BWType.QUICK) {
			Server.getInstance().getScheduler().scheduleRepeatingTask(new Runnable() {
				public void run() {
					if (arena.PHASE == Arena.GAME) {
						for (MaterialSpawner spawner : arena.getData().getMaterialSpawners()) {
							if (spawner.getMaterial().tier == Material.CLOCK) {
								CompoundTag nbt = BedWars.getInstance().getItemNBT(spawner);
								EntityItem item = new EntityItem(
										arena.level.getChunk((int) spawner.getMaterializer().x >> 4,
												(int) spawner.getMaterializer().z >> 4),
										nbt);
								item.spawnToAll();
								Server.getInstance().getScheduler().scheduleDelayedTask(new Runnable() {
									public void run() {
										item.kill();
									}
								}, spawner.delay());
							}
						}
					}
				}
			},20*15);
		}
	}
	
}
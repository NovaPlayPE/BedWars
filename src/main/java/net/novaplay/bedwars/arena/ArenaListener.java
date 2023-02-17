package net.novaplay.bedwars.arena;

import java.util.ArrayList;
import java.util.Map;

import cn.nukkit.Player;
import cn.nukkit.Server;
import cn.nukkit.block.Block;
import cn.nukkit.block.BlockPressurePlateBase;
import cn.nukkit.entity.Entity;
import cn.nukkit.entity.data.EntityMetadata;
import cn.nukkit.entity.item.EntityItem;
import cn.nukkit.entity.passive.EntityVillager;
import cn.nukkit.event.EventHandler;
import cn.nukkit.event.Listener;
import cn.nukkit.event.block.BlockBreakEvent;
import cn.nukkit.event.block.BlockPlaceEvent;
import cn.nukkit.event.entity.EntityDamageByEntityEvent;
import cn.nukkit.event.entity.EntityDamageEvent;
import cn.nukkit.event.entity.EntityDespawnEvent;
import cn.nukkit.event.entity.EntityExplodeEvent;
import cn.nukkit.event.entity.ProjectileHitEvent;
import cn.nukkit.event.entity.ProjectileLaunchEvent;
import cn.nukkit.event.inventory.CraftItemEvent;
import cn.nukkit.event.inventory.InventoryPickupItemEvent;
import cn.nukkit.event.player.PlayerBedEnterEvent;
import cn.nukkit.event.player.PlayerChatEvent;
import cn.nukkit.event.player.PlayerDeathEvent;
import cn.nukkit.event.player.PlayerDropItemEvent;
import cn.nukkit.event.player.PlayerFoodLevelChangeEvent;
import cn.nukkit.event.player.PlayerInteractEvent;
import cn.nukkit.event.player.PlayerMoveEvent;
import cn.nukkit.event.player.PlayerQuitEvent;
import cn.nukkit.event.player.PlayerRespawnEvent;
import cn.nukkit.item.Item;
import cn.nukkit.item.enchantment.Enchantment;
import cn.nukkit.level.GlobalBlockPalette;
import cn.nukkit.level.Position;
import cn.nukkit.level.Sound;
import cn.nukkit.math.Vector3;
import cn.nukkit.nbt.tag.CompoundTag;
import cn.nukkit.nbt.tag.DoubleTag;
import cn.nukkit.nbt.tag.FloatTag;
import cn.nukkit.nbt.tag.ListTag;
import cn.nukkit.network.protocol.UpdateBlockPacket;
import cn.nukkit.potion.Effect;
import net.novaplay.api.minigames.SmartDeathManager;
import net.novaplay.api.minigames.death.impl.EngDeathMessages;
import net.novaplay.api.minigames.death.impl.RuDeathMessages;
import net.novaplay.api.minigames.event.SmartDeathEvent;
import net.novaplay.api.utils.Utils;
import net.novaplay.bedwars.BWPlayer;
import net.novaplay.bedwars.BWType;
import net.novaplay.bedwars.BedWars;
import net.novaplay.bedwars.arena.object.BWTeam;
import net.novaplay.bedwars.arena.object.GameData;
import net.novaplay.bedwars.arena.object.Trap;
import net.novaplay.bedwars.arena.object.Upgrade;
import net.novaplay.bedwars.arena.object.trap.BlindMine;
import net.novaplay.bedwars.arena.object.trap.ExplosiveMine;
import net.novaplay.bedwars.arena.shop.ShopBuyEvent;
import net.novaplay.bedwars.entity.EggBuilderEntity;
import net.novaplay.bedwars.entity.FireballEntity;
import net.novaplay.bedwars.manager.BedWarsManager;
import net.novaplay.bedwars.util.Constants;
import net.novaplay.bedwars.util.EggBuilderUtil;
import net.novaplay.bedwars.util.ExplosionUtil;
import net.novaplay.core.lang.Lang;
import net.novaplay.core.player.NPlayer;

public class ArenaListener implements Listener {

	@EventHandler
	public void interact(PlayerInteractEvent event) {
		Player player = event.getPlayer();
		BedWarsManager mgr = (BedWarsManager) BedWars.get().getArenaManager();
		Item item = event.getItem();
		Block block = event.getBlock();
		BWPlayer pl = BedWars.getPlayer(player.getName());
		if (mgr.inArena(pl)) {
			Arena a = (Arena) mgr.getArenaByPlayer(player);
			if (a != null) {
				if (a.PHASE < 2) {
					if (event.getAction() == PlayerInteractEvent.Action.PHYSICAL) {
						if (event.getBlock() instanceof BlockPressurePlateBase) {
							event.setCancelled();
							return;
						}
					}
				} else if (a.PHASE >= 2 && a.PHASE <= 4 && player.getLevel().getName().equals(a.level.getName())) {
					if (pl.getGameData().hasKit()) {
						pl.getGameData().getKit().useItem(event);
					}
					if (((BWParams) a.getParameters()).getBwType() == BWType.QUICK) {
						a.getTeams().forEach(team -> {
							if ((block.equals(team.getTeamBed().getPos1()) || block.equals(team.getTeamBed().getPos2()))
									&& player.getInventory().getItemInHand().getId() == Item.CLOCK) {
								if (team == a.getTeam(player)) {
									event.setCancelled();
									Utils.reduceItem(player, item);
									team.getTeamBed().time += 10;
									player.sendMessage(Lang.send(player,
											new String[] {
													BedWars.get().getPrefix("a")
															+ "You've added &b+10 &aseconds to your bed",
													BedWars.get().getPrefix("a")
															+ "Ты добавил &b+10 &aсекунд своей кровати" }));
								} else {
									event.setCancelled();
									player.sendMessage(Lang.send(player,
											new String[] {
													BedWars.get().getPrefix("c")
															+ "Are you crazy helping to enemy team??",
													BedWars.get().getPrefix("c")
															+ "Ты совсем поехал, помогая своим врагам??" }));
								}
							}
						});
					}
					if (item.getCustomName().equals(Constants.BRIDGE)) {
						event.setCancelled();
						Utils.reduceItem(player, item);
						CompoundTag nbt = new CompoundTag()
								.putList(new ListTag<DoubleTag>("Pos").add(new DoubleTag("", player.x))
										.add(new DoubleTag("", player.y + player.getEyeHeight())).add(
												new DoubleTag("", player.z)))
								.putList(new ListTag<DoubleTag>("Motion")
										.add(new DoubleTag("",
												-Math.sin(player.yaw / 180 * Math.PI)
														* Math.cos(player.pitch / 180 * Math.PI)))
										.add(new DoubleTag("", -Math.sin(player.pitch / 180 * Math.PI)))
										.add(new DoubleTag("",
												Math.cos(player.yaw / 180 * Math.PI)
														* Math.cos(player.pitch / 180 * Math.PI))))
								.putList(new ListTag<FloatTag>("Rotation").add(new FloatTag("", (float) player.yaw))
										.add(new FloatTag("", (float) player.pitch)));
						EggBuilderEntity e = new EggBuilderEntity(player.chunk, nbt, player);
						e.setMotion(e.getMotion().multiply(1));
						e.spawnToAll();
						EggBuilderUtil.bridges.put(e, Block.get(Block.SANDSTONE));
					} else if (item.getCustomName().equals(Constants.TELEPORTER)) {
						event.setCancelled();
						Utils.reduceItem(player, item);
						Effect nausea = Effect.getEffect(Effect.NAUSEA);
						nausea.setAmplifier(100);
						nausea.setDuration(100);
						player.addEffect(nausea);
						Server.getInstance().getScheduler().scheduleDelayedTask(new Runnable() {
							public void run() {
								player.teleport(a.getTeam(player).getTeamSpawn());
							}
						}, 100);
						player.teleport(a.getTeam(player).getTeamSpawn());
					} else if (item.getCustomName().equals(Constants.TELEPORTER)) {
						event.setCancelled(); // xx0
						Utils.reduceItem(player, item); // xxx
						Vector3 vec = player.clone().subtract(0, 7, 0); // xx0
						Vector3 vecx1 = vec.clone().add(1, 0, 0);
						Vector3 vecx2 = vec.clone().subtract(1, 0, 0);
						Vector3 vecz1 = vec.clone().add(0, 0, 1);
						Vector3 vecz2 = vec.clone().subtract(0, 0, 1);
						Vector3 vecxz1 = vec.clone().add(1, 0, 1);
						Vector3 vecxz2 = vec.clone().add(-1, 0, -1);
						Vector3 vecxz3 = vec.clone().add(1, 0, -1);
						Vector3 vecxz4 = vec.clone().add(-1, 0, 1);
						pl.isRescuePlatformUsed = true;
						ArrayList<Vector3> v = new ArrayList<Vector3>() {
							{
								add(vec);
								add(vecx1);
								add(vecx2);
								add(vecz1);
								add(vecz2);
								add(vecxz1);
								add(vecxz2);
								add(vecxz3);
								add(vecxz4);
							}
						};
						for (Vector3 s : v) {
							UpdateBlockPacket pk = new UpdateBlockPacket();
							pk.x = (int) s.x;
							pk.y = (int) s.y;
							pk.z = (int) s.z;
							pk.blockRuntimeId = GlobalBlockPalette.getOrCreateRuntimeId(Block.WOOL, 0);
							pk.flags = UpdateBlockPacket.FLAG_NONE;
							a.players.forEach((id, gamers) -> {
								gamers.getLevel().setBlock(s, Block.get(Block.WOOL));
							});
							Server.getInstance().getScheduler().scheduleDelayedTask(new Runnable() {
								public void run() {
									pl.isRescuePlatformUsed = false;
								}
							}, 100);
							Server.getInstance().getScheduler().scheduleDelayedTask(new Runnable() {
								public void run() {
									a.players.forEach((id, gamers) -> {
										gamers.getLevel().setBlock(s, Block.get(Block.AIR));
										/* sendBlocks(new Player[] {gamers},new Vector3[] {s}); */});
								}
							}, 200);
						}
					}
				}
			}
		}
	}

	@EventHandler
	public void onHit(ProjectileHitEvent event) {
		if (event.getEntity() instanceof EggBuilderEntity) {
			EggBuilderEntity egg = (EggBuilderEntity) event.getEntity();
			if (EggBuilderUtil.bridges.containsKey(egg)) {
				EggBuilderUtil.bridges.remove(egg);
			}
		}
	}

	@EventHandler
	public void lUNCH(ProjectileLaunchEvent event) {
		if (event.getEntity() instanceof EggBuilderEntity) {
			EggBuilderEntity egg = (EggBuilderEntity) event.getEntity();
			if (egg.shootingEntity instanceof Player) {
				Player player = (Player) egg.shootingEntity;
				if (thrownEggs.contains(player)) {
					thrownEggs.remove(player);
					EggBuilderUtil.bridges.put(egg, Block.get(Block.SANDSTONE));
				}
			}
		}
	}

	public ArrayList<Player> thrownEggs = new ArrayList<Player>();

	@EventHandler
	public void drop(PlayerDropItemEvent e) {
		Player p = e.getPlayer();
		BWPlayer d = BedWars.getPlayer(p.getName());
		BedWarsManager mgr = (BedWarsManager) BedWars.get().getArenaManager();
		if (mgr.inArena(d)) {
			Arena a = (Arena) mgr.getArenaByPlayer(p);
			if (a.game(p)) {
				if (a.PHASE != Arena.GAME) {
					e.setCancelled();
				}
			}
		}
	}
	
	@EventHandler
	public void shopBuy(ShopBuyEvent e) {
		Player p = e.getPlayer();
		GameData data = BedWars.getPlayer(p.getName()).getGameData();
		BWTeam team = ((Arena) BedWars.get().getArenaManager().getArenaByPlayer(p)).getTeam(p);
		
		Item price = e.getPriceItem();
		//Firstly handle upgrades
		if(e.getMainItem().getCustomName().equals(Constants.UPGRADE_SHARPNESS)) {
			e.setCancelled();
			if(team.hasUpgrade(Upgrade.SHARPNESS)) {
				p.sendMessage(BedWars.get().getPrefix("a") + Lang.send(p, new String[] {"You already have that upgrade", "У вас уже есть это улучшение"}));
				return;
			}
			team.addUpgrade(Upgrade.get(Upgrade.SHARPNESS));
			p.getInventory().removeItem(price);
			
			Enchantment sharpness = Enchantment.get(Enchantment.ID_DAMAGE_ALL).setLevel(2);
			for(Player pla : team.players.values()) {
				for(Map.Entry<Integer,Item> map : pla.getInventory().slots.entrySet()) {
					Item it = map.getValue();
					if(it.getId() == Item.WOODEN_SWORD || it.getId() == Item.STONE_SWORD || it.getId() == Item.IRON_SWORD
							|| it.getId() == Item.DIAMOND_SWORD || it.getId() == Item.NETHERITE_SWORD) {
					Item itemNew = Item.get(it.getId(), it.getDamage(), it.getCount());
					itemNew.addEnchantment(sharpness);
					pla.getInventory().removeItem(it);
					pla.getInventory().setItem(map.getKey(), itemNew);
					}
				}
				pla.sendMessage(BedWars.get().getPrefix("a") + Lang.send(pla, new String[] {
						"%0 &r&abought &bSHARPNESS II &eupgrade&a.",
						"%0 &r&aкупил &eапгрейд &bSHARPNESS II&a."
				}, new String[] {data.getPlayer().getGameNick()}));
			}
			
		} else if(e.getMainItem().getCustomName().equals(Constants.UPGRADE_HEAL_POOL)) {
			if(team.hasUpgrade(Upgrade.HEAL_POOL)) {
				p.sendMessage(BedWars.get().getPrefix("a") + Lang.send(p, new String[] {"You already have that upgrade", "У вас уже есть это улучшение"}));
				return;
			}
			team.addUpgrade(Upgrade.get(Upgrade.HEAL_POOL));
			p.getInventory().removeItem(price);
			for(Player pla : team.players.values()) {
				pla.sendMessage(BedWars.get().getPrefix("a") + Lang.send(pla, new String[] {
						"%0 &r&abought &cHEAL POOL&a.",
						"%0 &r&aкупил &cHEAL POOL&a."
				}, new String[] {data.getPlayer().getGameNick()}));
			}
		} else if(e.getMainItem().getCustomName().equals(Constants.UPGRADE_PROTECTION)) {
			if(team.hasUpgrade(Upgrade.PROTECTION)) {
				p.sendMessage(BedWars.get().getPrefix("a") + Lang.send(p, new String[] {"You already have that upgrade", "У вас уже есть это улучшение"}));
				return;
			}
			team.addUpgrade(Upgrade.get(Upgrade.PROTECTION));
			p.getInventory().removeItem(price);
		}
		
		///now other items
		else if(e.getMainItem().getId() == Item.STONE_SWORD || e.getMainItem().getId() == Item.IRON_SWORD
							|| e.getMainItem().getId() == Item.DIAMOND_SWORD || e.getMainItem().getId() == Item.NETHERITE_SWORD) {
			if(team.hasUpgrade(Upgrade.SHARPNESS)) {
				e.setCancelled();
				Enchantment sharpness = Enchantment.get(Enchantment.ID_DAMAGE_ALL).setLevel(2);
				Item newSword = new Item(e.getMainItem().getId(), e.getMainItem().getDamage(), e.getMainItem().getCount());
				newSword.addEnchantment(sharpness);
				p.getInventory().removeItem(price);
				p.getInventory().addItem(newSword);
			}
		}
	}

	@EventHandler
	public void quit(PlayerQuitEvent e) {
		Player p = e.getPlayer();
		BWPlayer d = BedWars.getPlayer(p.getName());
		BedWarsManager mgr = (BedWarsManager) BedWars.get().getArenaManager();
		if (mgr.inArena(d)) {
			Arena a = (Arena) mgr.getArenaByPlayer(p);
			d.getArena().getTeam(p).removePlayer(p);
			a.leave(p, "quit");
		}
	}

	@EventHandler
	public void hunger(PlayerFoodLevelChangeEvent event) {
		Player p = event.getPlayer();
		BWPlayer d = BedWars.getPlayer(p.getName());
		BedWarsManager mgr = (BedWarsManager) BedWars.get().getArenaManager();
		if (mgr.inArena(d)) {
			Arena a = (Arena) mgr.getArenaByPlayer(p);
			if (a.PHASE < Arena.GAME) {
				event.setCancelled();
			}
		}
	}

	@EventHandler
	public void voidkill(PlayerMoveEvent e) {
		Player p = e.getPlayer();
		BWPlayer d = BedWars.getPlayer(p.getName());
		BedWarsManager mgr = (BedWarsManager) BedWars.get().getArenaManager();
		if (mgr.inArena(d)) {
			Arena a = (Arena) mgr.getArenaByPlayer(p);
			BWTeam team = a.getTeam(p);
			if (a.PHASE >= Arena.GAME && a.game(p)) {
				if (p.getY() < 5) {
					if (d.getGameData().damager == null) {
						kill(p, a, "void");
					} else {
						Player damager = d.getGameData().damager;
						BWPlayer hitter = BedWars.getPlayer(damager.getName());
						kill(p, damager, a, "kill");
					}
				} else {
					Block block = e.getTo().getLevelBlock();
					ArrayList<Trap> traps = new ArrayList<Trap>(a.traps);
					for (Trap trap : traps) {
						if (trap.getTrap().equals(block)) {
							if (!trap.getTeam().getName().equals(a.getTeam(p).getName())) {
								trap.activate(p);
								a.traps.remove(trap);
							}
						}
					}
					if(team.hasUpgrade(Upgrade.HEAL_POOL)) {
						if(team.getTeamSpawn().distance(p) <= 30) {
							if(!p.hasEffect(Effect.REGENERATION)) {
								p.addEffect(Effect.getEffect(Effect.REGENERATION).setDuration(20));
							}
						}
					}
				}
			}
		}
	}

	@EventHandler
	public void handleBreak(BlockBreakEvent event) {
		Player player = event.getPlayer();
		BWPlayer p = BedWars.getPlayer(player.getName());
		BedWarsManager mgr = (BedWarsManager) BedWars.get().getArenaManager();
		if (mgr.inArena(p)) {
			Arena a = (Arena) mgr.getArenaByPlayer(player);
			if (a.PHASE < Arena.GAME) {
				event.setCancelled();
			} else {
				/*
				 * OLD
				 * 
				 * if(!a.allowedBlocks.contains(event.getBlock().getId())) {
				 * event.setCancelled(); }
				 */

				/*
				 * NEW
				 */
				if (!a.placedBlocks.contains(event.getBlock().asBlockVector3().asVector3())) {
					event.setCancelled();
				}

				a.getTeams().forEach(team -> {
					if (event.getBlock().equals(team.getTeamBed().getPos1())
							|| event.getBlock().equals(team.getTeamBed().getPos2())) {
						if (team.getName() != a.getTeam(player).getName()) {
							team.getTeamBed().destroyBed();
							event.setDrops(new Item[] {});
							p.addBeds(1);
							p.getBaseData().addExperience(50);
							p.getBaseData().addMoney(50);
							team.players.forEach((s, teammates) -> {
								String title = Lang.send(teammates,
										new String[] { "&cBED DESTROYED", "&cКРОВАТЬ УНИЧТОЖЕНА" });
								String subtitle = Lang.send(teammates,
										new String[] { "&eBe careful", "&eБудь осторожнее" });
								teammates.sendTitle(title, subtitle);
							});
							a.players.forEach((s, pla) -> {
								pla.getLevel().addSound(pla, Sound.MOB_ENDERDRAGON_DEATH);
								pla.sendMessage(Lang.send(pla,
										new String[] {
												BedWars.get().getPrefix("f") + "BED OF TEAM " + team.getColor()
														+ team.getName() + " &fWAS DESTROYED BY " + p.getGameNick(),
												BedWars.get().getPrefix("f") + "КРОВАТЬ КОМАНДЫ " + team.getColor()
														+ team.getName() + " &fБЫЛА УНИЧТОЖЕНА " + p.getGameNick() }));
							});
						} else {
							event.setCancelled();
						}
					}
				});
			}

		}
	}

	@EventHandler
	public void handleBlockPlace(BlockPlaceEvent event) {
		Player player = event.getPlayer();
		BWPlayer p = BedWars.getPlayer(player.getName());
		BedWarsManager mgr = (BedWarsManager) BedWars.get().getArenaManager();
		if (mgr.inArena(p)) {
			Arena a = (Arena) mgr.getArenaByPlayer(player);
			if (a.PHASE < Arena.GAME && a.game(player)) {
				event.setCancelled();
			} else if (a.PHASE >= 2 && a.PHASE <= 4 && a.game(player)) {

				a.placedBlocks.add(event.getBlock().asBlockVector3().asVector3());

				Item item = event.getItem();
				if (item.getCustomName().equals("§eBlinding Mine")) {
					Trap trap = new BlindMine(event.getBlock(), a.getTeam(player));
					a.traps.add(trap);
				} else if(item.getCustomName().equals("§4Explosive Mine")) {
					Trap mine2 = new ExplosiveMine(event.getBlock(), a.getTeam(player), player, a);
					a.traps.add(mine2);
				}
			}
		}
	}

	@EventHandler
	public void chat(PlayerChatEvent e) {
		Player p = e.getPlayer();
		BWPlayer d = BedWars.getPlayer(p.getName());
		BedWarsManager mgr = (BedWarsManager) BedWars.get().getArenaManager();
		if (mgr.inArena(d)) {
			Arena a = (Arena) mgr.getArenaByPlayer(p);
			if (a.game(p)) {
				e.setCancelled();
				if (a.getTeam(p) == null) {
					a.players.forEach((n, pla) -> {
						pla.sendMessage("§7[§dLOBBY§7] " + p.getDisplayName() + " §l§7> " + e.getMessage());
					});
				} else {
					if (e.getMessage().startsWith("!")) {
						a.players.forEach((n, pla) -> {
							pla.sendMessage("§7[" + a.getTeam(p).getColor() + "ALL§7] " + p.getDisplayName() + " §7> "
									+ e.getMessage().substring(1));
						});
					} else {
						a.getTeam(p).players.forEach((n, pla) -> {
							pla.sendMessage("§7[" + a.getTeam(p).getColor() + "TEAM§7] " + p.getDisplayName() + " §7> "
									+ e.getMessage());
						});
					}
				}
			}
		}
	}

	@EventHandler
	public void handleExplosion(EntityExplodeEvent e) {
	}

	@EventHandler
	public void handleDespawn(EntityDespawnEvent e) {
		Entity entity = e.getEntity();
		if (entity instanceof FireballEntity) {
			FireballEntity snowball = (FireballEntity) entity;
			if (snowball.namedTag.getString("kit_id").equals("wizard")) {
				Player player = Server.getInstance().getPlayerExact(snowball.namedTag.getString("player"));
				if (player != null) {
					BWPlayer p = BedWars.getPlayer(player.getName());
					BedWarsManager mgr = (BedWarsManager) BedWars.get().getArenaManager();
					if (mgr.inArena(p)) {
						Arena a = (Arena) mgr.getArenaByPlayer(player);
						ExplosionUtil explo = new ExplosionUtil(entity.getPosition(), 0.8, null);
						explo.explode(a, entity.namedTag.getString("team"), false);
					}
				}
			}
		}
	}

	@EventHandler
	public void pickup(InventoryPickupItemEvent e) {
		EntityItem itemEntity = e.getItem();
		Item item = itemEntity.getItem();
		if (e.getInventory().getHolder() instanceof Player) {
			Player p = (Player) e.getInventory().getHolder();
			BWPlayer d = BedWars.getPlayer(p.getName());
			BedWarsManager mgr = (BedWarsManager) BedWars.get().getArenaManager();
			if (mgr.inArena(d)) {
				Arena a = (Arena) mgr.getArenaByPlayer(p);
			}
		}
	}

	@EventHandler
	public void handleBedEnter(PlayerBedEnterEvent e) {
		e.setCancelled();
	}

	@EventHandler
	public void craftItem(CraftItemEvent e) {
		e.setCancelled();
	}
	
	/*
	 * 
	 * TODO: Finish that
	 */
	public void handleDamageNew(EntityDamageEvent event) {
		Entity entity = event.getEntity();
		if(entity instanceof Player) {
			Player p = (Player)entity;
			BWPlayer data = BedWars.getPlayer(((Player) entity).getName());
			if(BedWars.get().getArenaManager().inArena(data)) {
				Arena a = (Arena) BedWars.get().getArenaManager().getArenaByPlayer(p);
				if(a.PHASE != Arena.GAME) {
					event.setCancelled();
				} else {
					SmartDeathManager.onEntityDamage(event);
					if(event instanceof EntityDamageByEntityEvent) {
						EntityDamageByEntityEvent e = (EntityDamageByEntityEvent)event;
					}
				}
			}
		}
	}
	
	@EventHandler
	public void onDeath(SmartDeathEvent e) {
		Player victim = e.getPlayer();
		BWPlayer target = BedWars.getPlayer(victim.getName());
		Arena a = (Arena) BedWars.get().getArenaManager().getArenaByPlayer(victim);
		if(e.getDamager() != null) {
			Player damager = (Player)e.getDamager();
			BWPlayer attacker = BedWars.getPlayer(damager.getName());
			a.players.forEach((s,p) -> {
				Lang.send(p,
						new String[] {new EngDeathMessages().getKillMessage(e.getCause(), true),
				                        new RuDeathMessages().getKillMessage(e.getCause(), true)},
						new String[] {target.getGameNick(),attacker.getGameNick()}
						);
			});
		} else {
			a.players.forEach((s,p) -> {
				Lang.send(p,
						new String[] {new EngDeathMessages().getKillMessage(e.getCause(), false),
				                        new RuDeathMessages().getKillMessage(e.getCause(), false)},
						new String[] {target.getGameNick()}
						);
			});
		}
	}
	
	/*
	 * 
	 * 
	 */
	
	@EventHandler
	public void handleDamage(EntityDamageEvent event) {
		Entity entity = event.getEntity();
		if (entity instanceof Player) {
			BWPlayer data = BedWars.getPlayer(((Player) entity).getName());
			BedWarsManager mgr = (BedWarsManager) BedWars.get().getArenaManager();
			if (mgr.inArena(data)) {
				Arena a = (Arena) mgr.getArenaByPlayer((Player) entity);
				if (a.PHASE < 2) {
					event.setCancelled();
				} else if (a.PHASE >= 2 && a.PHASE <= 4) {
					if (data.isRescuePlatformUsed) {
						event.setCancelled();
					}
				}
			}
		}
		if (event instanceof EntityDamageByEntityEvent) {
			EntityDamageByEntityEvent e = (EntityDamageByEntityEvent) event;
			if (e.getEntity() instanceof EntityVillager && e.getDamager() instanceof Player) {
				e.setCancelled();
				Player damager = (Player) e.getDamager();
				BWPlayer p = BedWars.getPlayer(damager.getName());
				BedWarsManager mgr = (BedWarsManager) BedWars.get().getArenaManager();
				if (mgr.inArena(p)) {
					Arena a = (Arena) mgr.getArenaByPlayer(damager);
					if (a.PHASE >= Arena.GAME && a.game(damager)) {
						if(p.getShopSystem().equals(BWPlayer.SHOP_CHEST)) {
							a.chestShop.onOpen(damager, a);
						} else {
							a.formShop.onOpen(damager,a);
						}
						//p.getGameData().getShop().onOpen(damager, a);
						// a.getShopManager().openShop(damager);
					}
				}
			} else if (e.getEntity() instanceof Player && e.getDamager() instanceof Player) {
				Player target = (Player) e.getEntity();
				Player damager = (Player) e.getDamager();
				BWPlayer p = BedWars.getPlayer(target.getName());
				BWPlayer at = BedWars.getPlayer(damager.getName());
				BedWarsManager mgr = (BedWarsManager) BedWars.get().getArenaManager();
				if (mgr.inArena(p) && mgr.inArena(at)) {
					Arena a = (Arena) mgr.getArenaByPlayer(target);
					if (a.PHASE > Arena.GAME) {
						if (damager.getInventory().getItemInHand().getCustomName().equals("§l§7Knockback stick")) {
							if (!e.isCancelled()) {
								e.setKnockBack(1);
							}
						}
						if (a.game(target) && a.game(damager)) {
							if (a.getTeam(target).getName() != a.getTeam(damager).getName()) {
								at.getGameData().target = target;
								p.getGameData().damager = damager;
								if (p.getGameData().hasKit()) {
									p.getGameData().getKit().useDanage((EntityDamageByEntityEvent) event);
								}
								if (at.getGameData().hasKit()) {
									at.getGameData().getKit().useDanage((EntityDamageByEntityEvent) event);
								}
								if ((target.getHealth() - event.getFinalDamage()) < 1) {
									kill(target, damager, a, "kill");
									event.setCancelled();
								}
							} else {
								event.setCancelled();
							}
						} else {
						}
					} else {
						event.setCancelled();
					}
				}
			}
		}
	}

	@EventHandler
	public void unexpectedDeath(PlayerDeathEvent e) {
		Player p = e.getEntity();
		BWPlayer b = BedWars.getPlayer(p.getName());
		BedWarsManager mgr = (BedWarsManager) BedWars.get().getArenaManager();
		if (mgr.inArena(b)) {
			Arena a = (Arena) mgr.getArenaByPlayer(p);
			GameData d = b.getGameData();
			d.dead = true;
		}
	}

	@EventHandler
	public void unexpectedRespawn(PlayerRespawnEvent e) {
		Player p = e.getPlayer();
		BWPlayer b = BedWars.getPlayer(p.getName());
		BedWarsManager mgr = (BedWarsManager) BedWars.get().getArenaManager();
		if (mgr.inArena(b)) {
			Arena a = (Arena) mgr.getArenaByPlayer(p);
			GameData d = b.getGameData();
			d.dead = false;
			if (a.getTeam(p).getTeamBed().isDestroyed()) {
				p.setMaxHealth(20);
				p.setHealth(20);
				p.removeAllEffects();
				a.getTeam(p).removePlayer(p);
				// target.teleport(NovaCore.LEVEL.getSafeSpawn());
				p.getFoodData().setLevel(20);
				p.getInventory().clearAll();
				a.leave(p, "lobby");
				b.addLoses(1);
			} else {
				Vector3 v = a.getTeam(p).getTeamSpawn();
				p.setHealth(p.getPlayer().getMaxHealth());
				p.teleport(new Position(v.x, v.y, v.z, a.level));
				p.getFoodData().setLevel(20);
				p.removeAllEffects();
			}
		}
	}

	public void kill(Player target, Arena a, String reason) {
		kill(target, null, a, reason);
	}

	public void kill(Player target, Player damager, Arena a, String reason) {
		BWPlayer targeter = BedWars.getPlayer(target.getName());
		if (damager != null) {
			BWPlayer attacker = BedWars.getPlayer(damager.getName());
			if (reason.equals("kill")) {
				a.players.forEach((s, p) -> {
					p.sendMessage(Lang.send(p, new String[] {
							BedWars.get().getPrefix("a") + "Player " + attacker.getGameNick() + " &asmashed player "
									+ targeter.getGameNick() + " &ainto cocktail",
							BedWars.get().getPrefix("a") + "Игрок " + attacker.getGameNick() + " &aраздавил игрока "
									+ targeter.getGameNick() + " &aв хороший коктейль" }));
				});
				if (attacker.getGameData().hasKit()) {
					attacker.getGameData().getKit().kill(damager, target);
				}
				NPlayer dat = attacker.getBaseData();
				dat.addMoney(5);
				dat.addExperience(5);
				attacker.addKills(1);
				attacker.addRound(1);
				targeter.getGameData().damager = null;
				attacker.getGameData().target = null;
			}
		}
		BWPlayer player = BedWars.getPlayer(target.getName());
		player.addDeaths(1);
		if (reason.equals("void")) {
			a.players.forEach((s, p) -> {
				p.sendMessage(Lang.send(p,
						new String[] {
								BedWars.get().getPrefix("a") + "Player " + player.getGameNick()
										+ " &ajust died, continue fight",
								BedWars.get().getPrefix("a") + "Игрок " + player.getGameNick()
										+ " &aчто-то приуныл, продолжайте драться" }));
			});
		}
		if (!a.getTeam(target).getTeamBed().isDestroyed()) { // postel neni znicena
			Vector3 v = a.getTeam(target).getTeamSpawn();
			player.getPlayer().setHealth(player.getPlayer().getMaxHealth());
			player.getPlayer().teleport(new Position(v.x, v.y, v.z, a.level));
			player.getPlayer().getFoodData().setLevel(20);
			player.getPlayer().removeAllEffects();
			Effect invis = Effect.getEffect(Effect.INVISIBILITY);
			invis.setAmplifier(5);
			invis.setDuration(80);
			invis.setVisible(false);
			target.addEffect(invis);
			Effect clowness = Effect.getEffect(Effect.SLOWNESS);
			clowness.setAmplifier(3);
			clowness.setDuration(80);
			Effect effect = Effect.getEffect(Effect.BLINDNESS);
			effect.setAmplifier(100);
			effect.setDuration(80);
			target.addEffect(effect);
			target.addEffect(clowness);
			target.getInventory().clearAll();
			target.getServer().getScheduler().scheduleDelayedTask(new Runnable() {
				public void run() {
					if (player.getGameData().hasKit()) {
						player.getGameData().getKit().respawn(target);
					}
				}
			}, 80);
		} else { // tady uz je znicena
			player.getPlayer().setMaxHealth(20);
			player.getPlayer().setHealth(20);
			player.getPlayer().removeAllEffects();
			player.getArena().getTeam(target).removePlayer(target);
			// target.teleport(NovaCore.LEVEL.getSafeSpawn());
			target.getFoodData().setLevel(20);
			target.getInventory().clearAll();
			a.leave(target, "lobby");
			player.addLoses(1);
		}
	}

}
package net.novaplay.bedwars;

import cn.nukkit.plugin.PluginBase;
import cn.nukkit.scheduler.NukkitRunnable;
import cn.nukkit.utils.Config;
import cn.nukkit.utils.ConfigSection;
import cn.nukkit.Player;
import cn.nukkit.Server;
import cn.nukkit.blockentity.BlockEntity;
import cn.nukkit.command.Command;
import cn.nukkit.command.CommandSender;
import cn.nukkit.entity.Entity;
import cn.nukkit.event.EventHandler;
import cn.nukkit.event.Listener;
import cn.nukkit.event.entity.EntityDamageByEntityEvent;
import cn.nukkit.event.entity.EntityDamageEvent;
import cn.nukkit.event.entity.EntityLevelChangeEvent;
import cn.nukkit.event.player.PlayerInteractEvent;
import cn.nukkit.event.player.PlayerJoinEvent;
import cn.nukkit.event.player.PlayerLoginEvent;
import cn.nukkit.event.player.PlayerPreLoginEvent;
import cn.nukkit.event.player.PlayerQuitEvent;
import cn.nukkit.event.server.DataPacketReceiveEvent;
import cn.nukkit.event.level.ThunderChangeEvent;
import cn.nukkit.event.level.WeatherChangeEvent;
import cn.nukkit.item.Item;
import cn.nukkit.level.Position;
import cn.nukkit.math.Vector3;
import cn.nukkit.nbt.tag.CompoundTag;
import cn.nukkit.nbt.tag.DoubleTag;
import cn.nukkit.nbt.tag.FloatTag;
import cn.nukkit.nbt.tag.ListTag;
import cn.nukkit.network.protocol.LevelEventPacket;
import cn.nukkit.network.protocol.SetLocalPlayerAsInitializedPacket;
import net.novaplay.api.minigames.Minigame;
import net.novaplay.bedwars.arena.*;
import net.novaplay.bedwars.arena.object.*;
import net.novaplay.bedwars.entity.BlindingTrapBlockEntity;
import net.novaplay.bedwars.entity.EggBuilderEntity;
import net.novaplay.bedwars.entity.FireballEntity;
import net.novaplay.bedwars.kit.KitManager;
import net.novaplay.bedwars.manager.ArenaWorldManager;
import net.novaplay.bedwars.manager.BedWarsManager;
import net.novaplay.bedwars.manager.ClassicBedWarsManager;
import net.novaplay.bedwars.manager.MaterialBedWarsManager;
import net.novaplay.bedwars.manager.QuickBedWarsManager;
import net.novaplay.bedwars.maps.ArenaData;
import net.novaplay.bedwars.maps.MapType;
import net.novaplay.bedwars.util.EggBuilderUtil;
import net.novaplay.common.server.ServerType;
import net.novaplay.common.social.Party;
import net.novaplay.core.NovaCore;
import net.novaplay.core.Settings;
import net.novaplay.core.bossbar.BossBar;
import net.novaplay.core.entity.BasicNPC;
import net.novaplay.core.lang.Lang;
import net.novaplay.core.player.NPlayer;
import net.novaplay.core.utils.ActivableItem;
import ru.ragnok123.gtscoreboard.GTScoreboard;
import ru.ragnok123.gtscoreboard.scoreboard.Criteria;
import ru.ragnok123.gtscoreboard.scoreboard.DisplaySlot;
import ru.ragnok123.gtscoreboard.scoreboard.Scoreboard;
import ru.ragnok123.gtscoreboard.scoreboard.ScoreboardObjective;
import ru.ragnok123.menuAPI.form.impl.SimpleFormMenu;
import ru.ragnok123.menuAPI.form.impl.elements.Button;
import ru.ragnok123.menuAPI.form.impl.response.ButtonResponse;
import ru.ragnok123.menuAPI.form.impl.response.FormGlobalResponse;
import ru.ragnok123.menuAPI.inventory.InventoryCategory;
import ru.ragnok123.menuAPI.inventory.InventoryMenu;
import ru.ragnok123.menuAPI.inventory.InventoryMenuHandler;
import ru.ragnok123.menuAPI.inventory.item.ItemClick;
import ru.ragnok123.menuAPI.inventory.item.ItemData;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.*;

public class BedWars extends Minigame implements Listener{
	
	public static BWType bwType = BWType.UNDEFINED;
	
	public static BedWars instance;
	public static String prefix = "§f[§cBed§fWars§f]";
	public ArenaWorldManager worldMgr;
	public BedWarsManager bedWarsManager;
	public Config bwConfig = null;
	public static BossBar mainBossbar;
	public static HashMap<String, BWPlayer> bw_players = new HashMap<String, BWPlayer>();
	
	
	
	@Override
	public void onEnable() {
		instance = this;
		//worlds
		worldMgr = new ArenaWorldManager();
		//loadWorlds();
		new File(getServer().getDataPath() + "arenas/").mkdirs();
		getServer().getPluginManager().registerEvents(this,this);

		checkBedWarsType();
		
		mainBossbar = new BossBar();
		Entity.registerEntity("NPC",NPC.class);
		new EggBuilderUtil();
	}
	
	public void registerEntities() {
		Entity.registerEntity("EggBuilder",EggBuilderEntity.class);
		Entity.registerEntity("Fireball",FireballEntity.class);
		BlockEntity.registerBlockEntity("BlindingTrap",BlindingTrapBlockEntity.class);
	}
	
	public BedWarsManager getBedWars() {
		return this.bedWarsManager;
	}
	
	public void checkConfig() {
		Config mainCfg = new Config(getDataFolder() + "/config.yml", Config.YAML);
		File mainCfgFile = new File(getDataFolder() + "/config.yml");
		if(!mainCfgFile.exists()) {
			ArrayList<String> maps = new ArrayList<String>();
			maps.add("test1");
			maps.add("test2");
			mainCfg.set("arenas", maps);
			mainCfg.save();
			
			Config aC = new Config(getDataFolder()+"/arenas/test1.yml", Config.YAML);
			
			aC.set("author", "Ragnok123");
			aC.set("type", "4x4");
			aC.set("maxPlayers", 16);
			
			ConfigSection teams = new ConfigSection();		
			ConfigSection greenTeam = new ConfigSection();
			greenTeam.set("maxPlayers", 4);
			greenTeam.set("bronzGenerators",1);
			greenTeam.set("silvergenerators", 1);
			greenTeam.set("goldGenerators",0);
			greenTeam.set("clockGenerators",0);
			greenTeam.set("invPos", 2);
			greenTeam.set("scoreboardPos",3);
			
			greenTeam.set("bed.1.X",0);
			greenTeam.set("bed.1.Y",0);
			greenTeam.set("bed.1.Z",0);
			greenTeam.set("bed.2.X",0);
			greenTeam.set("bed.2.Y",0);
			greenTeam.set("bed.2.Z",0);
			
			greenTeam.set("bronz.1.X", 0);
			greenTeam.set("bronz.1.Y", 0);
			greenTeam.set("bronz.1.Z", 0);
			greenTeam.set("silver.1.X", 0);
			greenTeam.set("silver.1.Y", 0);
			greenTeam.set("silver.1.Z", 0);
			
			teams.set("green", greenTeam);
			
			ConfigSection generators = new ConfigSection();
			generators.set("goldGenerators", 1);
			generators.set("clockGenerators",1);
			
			generators.set("gold.1.X",0);
			generators.set("gold.1.Y",0);
			generators.set("gold.1.Z",0);
			generators.set("clock.1.X",0);
			generators.set("clock.1.Y",0);
			generators.set("clock.1.Z",0);
			
			aC.set("teams", teams);
			aC.set("generators", generators);
		}
		
		for(String map : mainCfg.getStringList("arenas")) {
			//getBedWars().loadArena(map);
		}
	}
	
	public void checkBedWarsType() {
		ServerType typ = Settings.SERVER_TYPE;
		if(typ == ServerType.BEDWARS_CLASSIC) {
			bwType = BWType.CLASSIC;
			bedWarsManager = new ClassicBedWarsManager(this);
		} else if(typ == ServerType.BEDWARS_MATERIAL) {
			bwType = BWType.MATERIAL;
			bedWarsManager = new MaterialBedWarsManager(this);
		} else if(typ == ServerType.BEDWARS_QUICK) {
			bwType = BWType.QUICK;
			bedWarsManager = new QuickBedWarsManager(this);
		}
	}
	
	public static BossBar getBossBar() {
		return mainBossbar;
	}
	
	public static BedWars getInstance() {
		return instance;
	}
	
	public static String getPrefix(String s) {
		return prefix + " §" +s;
	}
	
	public static BWPlayer getPlayer(String nick) {
		return bw_players.get(nick.toLowerCase());
	}
	
	public static void addPlayer(String nick, BWPlayer p) {
		bw_players.put(nick.toLowerCase(), p);
	}
	
	public void removePlayer(String nick) {
		bw_players.remove(nick.toLowerCase());
	}
	
	@EventHandler
	public void preLogin(PlayerLoginEvent e) {
		Player p = e.getPlayer();
		BWPlayer data = new BWPlayer(p);
		try {
			new NukkitRunnable() {
				@Override
				public void run() {
					data.setBaseData(NovaCore.getPlayer(p.getName()));
					addPlayer(p.getName(), data);
					if(!data.isRegistered()){
						data.createData();
					}
				}
			}.runTaskLater(this,10);
			
		} catch (NullPointerException ex) {
			
		}
	}
	
	public String getLobbyBossText() {
		return "§a" + Settings.SERVER_TYPE + " §7| §fPlayers: §b"+String.valueOf(getServer().getOnlinePlayers().size());
	}
	
	public CompoundTag getItemNBT(MaterialSpawner spawner) {
		double rand = (double)mt_rand(-100,100)*0.001;
		double x = (double)spawner.getMaterializer().getX();
		double y = (double)spawner.getMaterializer().getY();
		double z = (double)spawner.getMaterializer().getZ();
		CompoundTag nbt = new CompoundTag()
				.putList(new ListTag<DoubleTag>("Pos")
						.add(new DoubleTag("", x))
						.add(new DoubleTag("", y))
						.add(new DoubleTag("", z)))
		        .putList(new ListTag<DoubleTag>("Motion")
		        		.add(new DoubleTag("", rand))
		        		.add(new DoubleTag("", rand))
		        		.add(new DoubleTag("", rand)))
		        .putList(new ListTag<FloatTag>("Rotation")
		        		.add(new FloatTag("", (float) 0))
		        		.add(new FloatTag("", (float) 0)))
		        .putShort("Health",5)
		        .putCompound("Item", new CompoundTag()
		        		.putShort("id", spawner.getMaterial().getId())
		        		.putShort("Damage", 0)
		        		.putShort("Count", 1))
		        .putShort("PickupDelay", 0);
		return nbt;
	}
	
	public int mt_rand(int min, int max) {
 		return (int) (Math.random()*(max-min))+min;
 	}
	
	/*
	 * 
	 *                          LISTENER
	 * 
	 */
	
	
	@SuppressWarnings("deprecation")
	@EventHandler
	public void onJoin(PlayerJoinEvent e) {
		Player p = e.getPlayer();
		BWPlayer d = getPlayer(p.getName());
		p.getFoodData().setLevel(20);
		Server.getInstance().getScheduler().scheduleDelayedTask(new Runnable() {
			public void run() {
				d.setupLobbyDisplayName();
				getBossBar().addPlayer(e.getPlayer());
				getBossBar().setText(getLobbyBossText());
				Scoreboard board = new Scoreboard();
				ScoreboardObjective obj = board.registerNewObjective("bw_main",Criteria.DUMMY);
				obj.setDisplaySlot(DisplaySlot.SIDEBAR);
				obj.setDisplayName("§l§6> §cBed§fWars §6<");
				obj.registerScore("scoreboard_rank", Lang.send(p, new String[] {
						"&7>> Rank: "+d.getPrefix(),
						"&7>> Ранк: "+d.getPrefix()
				}),8);
				obj.registerScore("scoreboard_wins", Lang.send(p, new String[] {
						"&7>> Wins: &f" + String.valueOf(d.getWins()),
						"&7>> Побед: &f" + String.valueOf(d.getWins())
				}),7);
				obj.registerScore("scoreboard_kills", Lang.send(p, new String[] {
						"&7>> Kills: &f"+String.valueOf(d.getKills()),
						"&7>> Убийств: &f"+String.valueOf(d.getKills())
				}),6);
				obj.registerScore("scoreboard_deaths", Lang.send(p, new String[] {
						"&7>> Deaths: &f"+String.valueOf(d.getDeaths()),
						"&7>> Смертей: &f" + String.valueOf(d.getDeaths())
				}),5);
				obj.registerScore("scoreboard_games", Lang.send(p, new String[] {
						"&7>> Games: &f" + String.valueOf(d.getGames()),
						"&7>> Игр: &f" + String.valueOf(d.getGames())
				}),4);
				obj.registerScore("scoreboard_beds", Lang.send(p, new String[] {
						"&7>> Beds: &f" + String.valueOf(d.getBeds()),
						"&7>> Кроватей: &f" + String.valueOf(d.getBeds())
				}),3);
				obj.registerScore("scoreboard_progress", Lang.send(p, new String[] {
						"&7>> Progress: " +d.getProgress(),
						"&7>> Прогресс: " + d.getProgress()
				}),2);
				obj.registerScore("scoreboard_line_1", " ",1);
				obj.registerScore("scoreboard_web", "§e  www.nova-play.eu",0);
				board.addUpdater(b -> {
					if(d.getBaseData().isInLobby()) {
						obj.setScoreText("scoreboard_rank", Lang.send(p, new String[] {
								"&7>> Rank: "+d.getPrefix(),
								"&7>> Ранк: "+d.getPrefix()
						}));
						obj.setScoreText("scoreboard_wins", Lang.send(p, new String[] {
								"&7>> Wins: &f" + String.valueOf(d.getWins()),
								"&7>> Побед: &f" + String.valueOf(d.getWins())
						}));
						obj.setScoreText("scoreboard_kills", Lang.send(p, new String[] {
								"&7>> Kills: &f"+String.valueOf(d.getKills()),
								"&7>> Убийств: &f"+String.valueOf(d.getKills())
						}));
						obj.setScoreText("scoreboard_deaths", Lang.send(p, new String[] {
								"&7>> Deaths: &f"+String.valueOf(d.getDeaths()),
								"&7>> Смертей: &f" + String.valueOf(d.getDeaths())
						}));
						obj.setScoreText("scoreboard_games", Lang.send(p, new String[] {
								"&7>> Games: &f" + String.valueOf(d.getGames()),
								"&7>> Игр: &f" + String.valueOf(d.getGames())
						}));
						obj.setScoreText("scoreboard_beds", Lang.send(p, new String[] {
								"&7>> Beds: &f" + String.valueOf(d.getBeds()),
								"&7>> Кроватей: &f" + String.valueOf(d.getBeds())
						}));
						obj.setScoreText("scoreboard_progress", Lang.send(p, new String[] {
								"&7>> Progress: " +d.getProgress(),
								"&7>> Прогресс: " + d.getProgress()
						}));
						obj.setScoreText("scoreboard_line_1", " ");
						obj.setScoreText("scoreboard_web", "§e  www.nova-play.eu");
					}
				});
				GTScoreboard.sendScoreboard(p,board);
				d.setMainBoard(board);

				String[] args = {"§eKill, win and have fun ;P", "§aBeds are better than treasures","Be pro, or you will hear your death", "§dCrates incoming"};
				String message = args[new Random().nextInt(args.length)];
				LevelEventPacket pk = new LevelEventPacket();
				pk.evid = LevelEventPacket.EVENT_GUARDIAN_CURSE;
				pk.data = 0;
				pk.x = (float) p.x;
				pk.y = (float) p.y;
				pk.z = (float) p.z;
				p.dataPacket(pk);
				p.sendTitle("§l§cBed§fWars",message);
				p.getInventory().clearAll();
				giveItems(p);
				
			}
		},20);
	}
	
	public static void giveItems(Player p) {
		p.getInventory().setItem(0, new ActivableItem(Item.BOOK, new String[] {"&bSTATS","&bСТАТИСТИКИ"}, pl ->{
			BWPlayer d = BedWars.getPlayer(p.getName());
			
			String currentRank = d.getPrefix();
			String rankToUpdate = String.valueOf(d.getExp()) + "/"+String.valueOf(d.getRequiredExp(d.getRank()));
			
			String games = String.valueOf(d.getGames());
			String wins = String.valueOf(d.getWins());
			String loses = String.valueOf(d.getLoses());
			
			String kills = String.valueOf(d.getKills());
			String deaths = String.valueOf(d.getDeaths());
			String kd = String.valueOf((double)d.getKills()/(double)d.getDeaths());
			String beds = String.valueOf(d.getBeds());
			SimpleFormMenu simple = new SimpleFormMenu(Lang.send(p, new String[] {"&bSTATS","&bТАТИСТИКА"}),
					Lang.send(p, new String[] {"&eYour game stats","&eВаши игровые статистики"}) + "\n\n" +
					Lang.send(p, new String[] {"&cCurrent rank: "+currentRank, "&cНынешний ранк: "+currentRank}) + "\n" +
					Lang.send(p, new String[] {"&cProgress: &a"+rankToUpdate+" &eexp","&cПрогресс: &a"+rankToUpdate+ " &eexp"}) + "\n\n" +
					Lang.send(p, new String[] {"&aGames played: &b"+games, "&aИгр сыграно: &b"+games}) + "\n"+
					Lang.send(p, new String[] {"&aGames won: &b"+wins, "&aИгр выиграно: &b"+wins}) + "\n" +
					Lang.send(p, new String[] {"&aGames lose: &b"+loses, "&aИгр проиграно: &b"+loses}) +"\n\n" +
					Lang.send(p, new String[] {"&fKills: &b" + kills, "&fУбийств: &b"+kills}) + "\n" +
					Lang.send(p, new String[] {"&fDeaths: &b"+deaths,"&fСмертей: &b"+deaths}) + "\n" +
					"§fK/D: §b" + kd + "\n\n" +
					Lang.send(p, new String[] {"&cBeds destroyed: &f"+beds,"&cКроватей уничтожено: &f"+beds})
					);
			simple.show(p);
		}));
		p.getInventory().setItem(8, new ActivableItem(Item.COMPASS, new String[] {"&eBACK TO HUB","&bНАЗАД В ХАБ"}, pl ->{
			NPlayer d = NovaCore.getPlayer(p.getName());
			String[] lobbies = {"Lobby-1", "Lobby-2"};
			String lobby = lobbies[new Random().nextInt(lobbies.length)];
			d.transfer(lobby);
		}));
	}
	
	@EventHandler
	public void antiRain(WeatherChangeEvent e) {
		if(e.toWeatherState()) {
			e.setCancelled();
		}
	}
	
	@EventHandler
	public void antiThunder(ThunderChangeEvent e) {
		if(e.toThunderState()) {
			e.setCancelled();
		}
	}
	
	@EventHandler
	public void quit(PlayerQuitEvent e) {
		getBossBar().removePlayer(e.getPlayer());
		if(getPlayer(e.getPlayer().getName()) != null) {
			BWPlayer data = getPlayer(e.getPlayer().getName());
			try {
				Arena a = data.getArena();
				if(a != null) {
					a.leave(e.getPlayer(),"quit");
				}
			}catch(NullPointerException ex) {}
			data.save();
			removePlayer(e.getPlayer().getName());
		}
	}
	
	@EventHandler
	public void joinToArena(EntityDamageEvent event) {
		if(event instanceof EntityDamageByEntityEvent) {
			if(event.getEntity() instanceof BasicNPC) {
				event.setCancelled();
				BasicNPC npc = (BasicNPC)event.getEntity();
				Player p = (Player) ((EntityDamageByEntityEvent)event).getDamager();
				BWPlayer d = getPlayer(p.getName());
				if(npc.getNpcId().equals("kit")) {
					d.kitMgr.showBuyMainMenu(d);
				} else if(npc.getNpcId().contains("bwtype")) {
					String t = npc.getNpcId().split("_")[1];
					MapType type = MapType.parseType(t);
					if(NovaCore.getInstance().getPartyManager().isInParty(p)) {
						Party party = NovaCore.getInstance().getPartyManager().getPartyByPlayer(p);
						if(!party.isOwner(p.getName())) {
							p.sendMessage(BedWars.getPrefix("c") + Lang.send(p, new String[] {
									"Sorry, but only party leader can decide to join the game",
									"Увы, но только владелец парти может присоединить к игре"
							}));
						} else {
							Arena arena = this.bedWarsManager.getAvailableArena(type, party);
							arena.addParty(party);
						}
					} else {
						Arena arena = this.bedWarsManager.getAvailableArena(type);
						arena.addPlayer(p);
					}
				}
			}
			/*if(event.getEntity() instanceof BasicNPC) {
				BasicNPC vlg = (BasicNPC) event.getEntity();
				Player p = (Player) ((EntityDamageByEntityEvent)event).getDamager();
				event.setCancelled();
				
				SimpleFormMenu simple = new SimpleFormMenu(getNpcMode(vlg.getGamemodeId()), "");
				for(Arena arena : this.bedWarsManager.arenas) {
					if(arena.playersMode == getTypeByString(vlg.getGamemodeId())) {
						simple.addButton("§l§aArena: "+getArenaStatus(arena)+arena.id+" §b"+String.valueOf(arena.players.size()) + "§7/§b" + String.valueOf(arena.maxPlayers) + "\n§l§eMap: "+arena.map, new ButtonResponse() {
							@Override
							public void onResponse(Player player, Button button) {
								boolean join = arena.addPlayer(player);
								if(!join) {
									player.sendMessage(Lang.send(player, new String[] {
											BedWars.getPrefix("c")+"Sorry, but this arena is not joinable",
											BedWars.getPrefix("c")+"Извините, но эта арена недоступна"
									}));
								}
							}
						});
					}
				}
				simple.show(p);
			}*/
		}
	}
	
	public MapType getTypeByString(String str) {
		if(str.equals("solo")) {
			return MapType.SOLO;
		} else if(str.equals("doubles")) {
			return MapType.DOUBLES;
		} else if(str.equals("trios")) {
			return MapType.TRIOS;
		} else if(str.equals("squads")) {
			return MapType.SQUADS;
		}
		return MapType.SQUADS;
	}
	
	public String getArenaStatus(Arena a) {
		String status = "";
		if(a.PHASE == 0 || a.PHASE == 1 && a.time > 30) {
			status = "§2";
		} else if(a.PHASE == 1 && a.time <= 30) {
			status = "§6";
		} else if(a.PHASE >= 2) {
			status = "§4";
		}
		return status;
	}
	
	public String getNpcMode(String mode) {
		String regime = "";
		switch(mode) {
		case "4x4":
			regime = "§l§b4 §eTEAMS OF §b4\n§7TAP TO JOIN";
			break;
		case "4x2":
			regime = "§l§b4 §eTEAMS OF §b2\n§7TAP TO JOIN";
			break;
		case "8x1":
			regime = "§l§cSOLO MODE\n§l§b8 §eTEAMS OF §b1\n§7TAP TO JOIN";
			break;
		case "2x1":
			regime = "§l§c1V1 MODE\n§l§b2 §eTEAMS OF §b1\n§7TAP TO JOIN";
			break;
		case "2x8":
			regime = "§l§b2 §eTEAMS OF §b8\n§7TAP TO JOIN";
			break;
		case "2x4":
			regime = "§l§b2 §eTEAMS OF §b4\n§7TAP TO JOIN";
			break;
		}
		return regime;
	}
	
	public CompoundTag getPlayerNBT(Player pos, Vector3 vector, String id, String gamemode) {
		CompoundTag nbt = new CompoundTag()
				.putList(new ListTag<DoubleTag>("Pos")
						.add(new DoubleTag("", pos.getX()))
						.add(new DoubleTag("", pos.getY())) //maybe work?
						.add(new DoubleTag("", pos.getZ())))
		        .putList(new ListTag<DoubleTag>("Motion")
		        		.add(new DoubleTag("", vector.x))
		        		.add(new DoubleTag("", vector.y))
		        		.add(new DoubleTag("", vector.z)))
		        .putList(new ListTag<FloatTag>("Rotation")
		        		.add(new FloatTag("", (float) pos.getYaw()))
		        		.add(new FloatTag("", (float) pos.getPitch())))
		        .putString("NpcId", id)
		        .putString("GamemodeId",gamemode)
		        .putCompound("Skin", new CompoundTag()
						.putByteArray("Data", pos.getSkin().getSkinData().data)
						.putString("ModelId",UUID.randomUUID().toString())
						.putString("GeometryName", "geometry.humanoid.custom")
						.putByteArray("GeometryData",pos.getSkin().getGeometryData().getBytes(StandardCharsets.UTF_8)))
				.putBoolean("Sneak", pos.isSneaking());
		return nbt;
	}
	
	public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
		switch(cmd.getName()) {
		case "hub":
			Player pl = (Player)sender;
			NPlayer np = NovaCore.getPlayer(pl.getName());
			BWPlayer da= getPlayer(pl.getName());
			try {
				Arena ar = da.getArena();
				ar.leave(pl,"lobby");
			} catch(NullPointerException e) {}
			break;
		case "bw":
			Player player = (Player)sender;
			NPlayer p = NovaCore.getPlayer(player.getName());
			BWPlayer data = getPlayer(player.getName());
			if(player.hasPermission("novaplay.admin")) {
			if(args[0].equals("npc")) {
				if(args.length == 2) {
					String mode = args[1];
					if(mode.equals("4x4") || mode.equals("4x2") || mode.equals("8x1") || mode.equals("2x8") || mode.equals("2x4") || mode.equals("2x1")) {
						NPC npc = new NPC(player.chunk, getPlayerNBT(player,new Vector3(0,0,0),"LobbyBedWarsNPC_"+mode, mode));
						npc.setNameTag(getNpcMode(mode));
						npc.setNameTagVisible();
						npc.setNameTagAlwaysVisible();
						npc.spawnToAll();
					}
				}
			}else if(args[0].equals("leave")) {
				try {
					Arena a = data.getArena();
					if(a.game(player)) {
						a.leave(player,"lobby");
					}
				} catch (NullPointerException ex) {}
			} else if(args[0].equals("start")){
				try {
					Arena a = data.getArena();
					if(a.game(player)) {
						if(a.PHASE == 1) {
							a.time = 31;
						}
					}
				} catch(NullPointerException e) {
					
				}
			}
			break;
			}
		}
		return false;
	}

}
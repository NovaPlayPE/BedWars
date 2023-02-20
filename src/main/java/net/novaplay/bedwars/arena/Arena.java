package net.novaplay.bedwars.arena;

import cn.nukkit.item.Item;
import cn.nukkit.item.ItemBootsLeather;
import cn.nukkit.item.ItemChestplateLeather;
import cn.nukkit.item.ItemHelmetLeather;
import cn.nukkit.item.ItemLeggingsLeather;
import cn.nukkit.item.enchantment.Enchantment;
import cn.nukkit.level.Level;
import cn.nukkit.level.Position;
import cn.nukkit.math.Vector3;
import lombok.Getter;
import net.novaplay.api.minigames.arena.ArenaManager;
import net.novaplay.api.minigames.arena.IArena;
import net.novaplay.api.minigames.arena.ITeamArena;
import net.novaplay.api.minigames.team.TeamSettings;
import net.novaplay.api.player.GamePlayer;
import net.novaplay.api.utils.ActivableItem;
import net.novaplay.api.utils.SkinUtils;
import net.novaplay.bedwars.BWPlayer;
import net.novaplay.bedwars.BWType;
import net.novaplay.bedwars.BedWars;
import net.novaplay.bedwars.NPCOld;
import net.novaplay.bedwars.arena.object.GameData;
import net.novaplay.bedwars.arena.object.MaterialSpawner;
import net.novaplay.bedwars.arena.object.SpecialItems;
import net.novaplay.bedwars.arena.object.BWTeam;
import net.novaplay.bedwars.arena.object.Trap;
import net.novaplay.bedwars.arena.object.Upgrade;
import net.novaplay.bedwars.arena.shop.BWShop;
import net.novaplay.bedwars.arena.shop.FormShop;
import net.novaplay.bedwars.arena.shop.InventoryShop;
import net.novaplay.bedwars.arena.shop.old.Shop;
import net.novaplay.bedwars.arena.voting.VotingManager;
import net.novaplay.bedwars.arena.voting.VotingMap;
import net.novaplay.bedwars.maps.ArenaData;
import net.novaplay.common.social.Party;
import net.novaplay.core.NovaCore;
import net.novaplay.core.bossbar.BossBar;
import net.novaplay.core.entity.NPC;
import net.novaplay.core.entity.NPC.NPCClick;
import net.novaplay.core.lang.Lang;
import net.novaplay.core.social.PartyManager;
import ru.ragnok123.gtscoreboard.GTScoreboard;
import ru.ragnok123.gtscoreboard.scoreboard.Criteria;
import ru.ragnok123.gtscoreboard.scoreboard.DisplaySlot;
import ru.ragnok123.gtscoreboard.scoreboard.Scoreboard;
import ru.ragnok123.gtscoreboard.scoreboard.ScoreboardObjective;
import ru.ragnok123.menuAPI.form.impl.SimpleFormMenu;
import ru.ragnok123.menuAPI.form.impl.elements.Button;
import ru.ragnok123.menuAPI.form.impl.response.ButtonResponse;
import cn.nukkit.Player;
import cn.nukkit.Server;
import cn.nukkit.entity.passive.EntityVillager;
import cn.nukkit.scheduler.Task;
import cn.nukkit.utils.TextFormat;

import java.io.IOException;
import java.util.*;

public class Arena extends ITeamArena<BWTeam> {

	public static String MODE_SOLO = "solo";
	public static String MODE_DOUBLES = "doubles";
	public static String MODE_TRIOS = "trios";
	public static String MODE_SQUADS = "squads";

	public BossBar bossBar;
	// @Getter
	// public Shop shopManager;
	public ArrayList<String> maps1;
	public int maxPlayers = 16;
	public String map = "Voting";
	public Level level;
	public Task timer = null;
	public String waitLobby = "wait_lobby";

	public ArrayList<Trap> traps = new ArrayList<Trap>();

	public ArenaData mapsData = null;
	public ArrayList<Vector3> placedBlocks = new ArrayList<Vector3>();
	// public HashSet<Integer> allowedBlocks = new
	// HashSet<Integer>(Arrays.asList(24, 26, 70, 92, 30, 42, 54, 89, 121, 19, 49,
	// 45, 130));
	public VotingManager votingManager;
	public ResourceSpawner spawnerManager;
	public SpecialItems specItems;

	public BWShop chestShop;
	public BWShop formShop;

	public ArrayList<NPC> villagerNPCs = new ArrayList<NPC>();

	protected ActivableItem SPECTATOR_NEXT = new ActivableItem(Item.PAPER,
			new String[] { "&aNEXT GAME", "&aСЛЕДУЮЩАЯ ИГРА" }, player -> {
				if (PartyManager.isInParty(player)) {
					Party party = PartyManager.getPartyByPlayer(player);
					if (party.isOwner(player.getName())) {
						BWType typ = ((BWParams) getParameters()).getBwType();
						SimpleFormMenu switcher = new SimpleFormMenu(typ.getFormTitle(),
								Lang.send(player, typ.getTranslations(), new String[] {}));
						BedWars.getInstance().addButtons(player, switcher, typ, null);
						switcher.show(player);
					} else {
						player.sendMessage(BedWars.get().getPrefix("c") + Lang.send(player,
								new String[] { "Sorry, but only party leader can decide to join the game",
										"Увы, но только владелец парти может присоединить к игре" }));
					}
				} else {
					BWType typ = ((BWParams) getParameters()).getBwType();
					SimpleFormMenu switcher = new SimpleFormMenu(typ.getFormTitle(),
							Lang.send(player, typ.getTranslations(), new String[] {}));
					BedWars.getInstance().addButtons(player, switcher, typ, null);
					switcher.show(player);
				}
			});

	public ActivableItem VOTE_ITEM = new ActivableItem(Item.EMPTY_MAP, new String[] { "&2MAP VOTE", "&2ВЫБРАТЬ КАРТУ" },
			pla -> {
				SimpleFormMenu menu = new SimpleFormMenu(Lang.send(pla, new String[] { "&l&2MAPS", "&l&2КАРТЫ" }), "");
				for (VotingMap mapka : votingManager.maps) {
					menu.addButton(
							"§l§aMap: " + mapka.getName() + " §7(VOTES: §b" + votingManager.getVotes(mapka) + "§7)",
							Button.PathMethod.PATH, "textures/items/map_locked.png", new ButtonResponse() {
								@Override
								public void onResponse(Player player, Button button) {
									votingManager.vote(player, mapka);
								}
							});
				}
				menu.show(pla);
			});

	public ActivableItem TEAM_ITEM = new ActivableItem(Item.BED, new String[] { "&cSELECT TEAM", "&cВЫБРАТЬ КОМАНДУ" },
			pla -> {
				//if (pla.hasPermission("novaplay.mvp")) {
					SimpleFormMenu menu = new SimpleFormMenu(
							Lang.send(pla, new String[] { "&cSELECT TEAM", "&cВЫБРАТЬ КОМАНДУ" }), "");
					for (BWTeam team : getTeams()) {
						String name = team.getSettings().getName();
						String players = String.valueOf(team.players.size());
						String maxPlayers = String.valueOf(team.maxMembers);
						String button = team.getSettings().getColor() + name + TextFormat.GRAY + "(" + TextFormat.GREEN
								+ players + TextFormat.GRAY + "/" + TextFormat.RED + maxPlayers + TextFormat.GRAY + ")";
						menu.addButton(button, new ButtonResponse() {

							@Override
							public void onResponse(Player player, Button button) {
								selectTeam(pla, team);
							}

						});
					}
					menu.show(pla);
				//} else {
				//	pla.sendMessage(NovaCore.getPrefix("c") + Lang.send(pla,
				//			new String[] {
				//					"Sorry, but you can select teams with " + TextFormat.DARK_PURPLE + "MVP &crank!",
				//					"Извини. но выбирать команды можно только с привиленией " + TextFormat.DARK_PURPLE
				//							+ "MVP&c!" }));
				//}
			});

	public void destroyCompletely() {
		traps = new ArrayList<Trap>();
		aliveTeams = new ArrayList<BWTeam>();
		level.unload();
		BedWars.getInstance().worldMgr.deleteWorld(map, id);
		map = "Voting";
		for (NPC npcs : villagerNPCs) {
			npcs.destroy();
		}
		level = null;
	}

	public int getMinPlayers() {
		int i = 2;
		return i;
	}

	public int getMaxPlayers() {
		int i = 0;
		switch (((BWParams) getParameters()).getPlayerMode().getStringMode()) {
		case "octets":
			i = 16;
			break;
		case "squads":
			i = 16;
			break;
		case "trios":
			i = 12;
			break;
		case "doubles":
			i = 16;
			break;
		case "solo":
			i = 8;
			break;
		}
		return i;
	}
	
	private int getMaxTeamPlayers() {
		int i = 0;
		switch (((BWParams) getParameters()).getPlayerMode().getStringMode()) {
		case "octets":
			i = 18;
			break;
		case "squads":
			i = 4;
			break;
		case "trios":
			i = 3;
			break;
		case "doubles":
			i = 2;
			break;
		case "solo":
			i = 1;
			break;
		}
		return i;
	}

	public Arena(ArenaManager bw, BWParams params, Integer id, ArrayList<String> maps) {
		super(bw, params, id);
		this.bossBar = new BossBar();
		this.votingManager = new VotingManager(this);

		this.maps1 = maps;
		try {
			BedWars.getInstance().worldMgr.restartArena(this.waitLobby, this.id);
			Server.getInstance().loadLevel(this.waitLobby + "_" + id);
		} catch (IOException e) {
		}
		Server.getInstance().loadLevel(this.waitLobby + "_" + id);
		votingManager.addMaps(maps1);
		maxPlayers = getMaxPlayers();

		loadTimer();
		Server.getInstance().getScheduler().scheduleRepeatingTask(getGameTimer(), 20);

		spawnerManager = new ResourceSpawner(this);
		spawnerManager.spawnResources();

		SpecialItems specItems = new SpecialItems(this);
		specItems.init();

	}

	public Task getGameTimer() {
		return this.timer;
	};

	public void loadTimer() {
		this.timer = new Timer(this);
	}

	/*
	 * BEDWARS 
	 * Players: 0/16
	 * 
	 * Mode: Solo
	 * 
	 * Starting in: 30s
	 * 
	 * Kit: NONE
	 * 
	 * www.nova-play.eu
	 */
	public void waitScoreboard(Player player) {
		GTScoreboard.removeScoreboard(player);
		Scoreboard board = new Scoreboard();
		ScoreboardObjective obj = board.registerNewObjective("bw_" + getId(), Criteria.DUMMY);
		obj.setDisplaySlot(DisplaySlot.SIDEBAR);
		obj.setDisplayName(BedWars.boardDisplay);
		obj.registerScore("8", Lang.send(player, new String[] { "&fPlayers: &a%0/%1", "&fИгроков: &a%0/%1" },
				new String[] {String.valueOf(this.players.size()), String.valueOf(getMaxPlayers()) }), 8);
		obj.registerScore("7", "    ", 7);
		obj.registerScore("6", Lang.send(player, new String[] { "&fMode: &a%0", "&fРежим: &a%0" },
				new String[] { getParameters().paramsToString() }), 6);
		obj.registerScore("5", "   ", 5);
		obj.registerScore("4", Lang.send(player, new String[] { "&fStarting in &a60s", "&fНачало через &a60с" }), 4);
		obj.registerScore("3", "  ", 3);
		obj.registerScore("2", Lang.send(player, new String[] { "&fKit: &cNONE", "&fКласс: &cОТСУТСТВУЕТ" }), 2);
		obj.registerScore("1", " ", 1);
		obj.registerScore("0", NovaCore.webScore, 0);
		board.addUpdater(b -> {
			GameData data = BedWars.getPlayer(player.getName()).getGameData();
			String kitName = data.hasKit() ? TextFormat.GREEN + data.getKit().getName()
					: Lang.send(player, new String[] { "&cNONE", "&cОТСУТСТВУЕТ" });
			obj.setScoreText("8", Lang.send(player, new String[] { "&fPlayers: &a%0/%1", "&fИгроков: &a%0/%1" },
					new String[] { String.valueOf(this.players.size()), String.valueOf(getMaxPlayers()) }));
			obj.setScoreText("4", Lang.send(player, new String[] { "&fStarting in &a%0s", "&fНачало через &a%0с" },
					new String[] { String.valueOf(this.time) }));
			obj.setScoreText("2", Lang.send(player, new String[] { "&fKit: ", "&fКласс: " }) + kitName);
		});
		GTScoreboard.sendScoreboard(player, board);
	}

	/*
	 * BEDWARS RED: ♥ BLUE: 5 GREEN: ✘ YELLOW: ✘
	 * 
	 * TIME| Kit: NONE
	 * 
	 * www.nova-play.eu
	 */
	public void gameScoreboard(Player player) {
		GTScoreboard.removeScoreboard(player);
		Scoreboard board = new Scoreboard();
		ScoreboardObjective obj = board.registerNewObjective("bw_" + getId(), Criteria.DUMMY);
		obj.setDisplaySlot(DisplaySlot.SIDEBAR);
		obj.setDisplayName(BedWars.boardDisplay);
		int teamScoreBegin = 5;
		for (BWTeam team : getTeams()) {
			String status = "";
			if (team == getTeam(player)) {
				status = TextFormat.BOLD + team.getScoreStatus();
			}
			status = team.getScoreStatus();
			obj.registerScore("teams_" + team.getName(), status, teamScoreBegin);
			teamScoreBegin++;
		}
		obj.registerScore("4", "  ", 4);
		if (((BWParams) getParameters()).getBwType() == BWType.QUICK) {
			obj.registerScore("3", Lang.send(player, new String[] { "&fBed time: %0", "&fВремя кровати: %0" },
					new String[] { this.getTeam(player).getTimeScore() }), 3);
		}
		obj.registerScore("2", Lang.send(player, new String[] { "&fKit: &eNONE", "&fКласс: &eОТСУТСТВУЕТ" }), 2);
		obj.registerScore("1", " ", 1);
		obj.registerScore("0", NovaCore.webScore, 0);
		board.addUpdater(b -> {
			GameData data = BedWars.getPlayer(player.getName()).getGameData();
			String kitName = data.hasKit() ? data.getKit().getName()
					: Lang.send(player, new String[] { "NONE", "ОТСУТСТВУЕТ" });
			getTeams().forEach(team -> {
				String status = "";
				if (team == getTeam(player)) {
					status = team.getColor() + team.getScoreStatus();
				}
				status = team.getScoreStatus();
				obj.setScoreText("teams_" + team.getName(), status);
			});
			if (((BWParams) getParameters()).getBwType() == BWType.QUICK) {
				obj.setScoreText("3", Lang.send(player, new String[] { "&fBed time: %0", "&fВремя кровати: %0" },
						new String[] { this.getTeam(player).getTimeScore() }));
			}
			obj.setScoreText("2", Lang.send(player, new String[] { "&eKit: &a", "&eКласс: &a" }) + kitName);
		});
		GTScoreboard.sendScoreboard(player, board);
	}

	/**
	 * 
	 * SETUP
	 * 
	 */

	public void loadArenaData(ArenaData data) {
		this.mapsData = data;
		this.aliveTeams = new ArrayList<BWTeam>(data.getTeams());
		for(BWTeam teams : getTeams()) {
			teams.setMaxMembers(getMaxTeamPlayers());
		}
		this.chestShop = new InventoryShop(data.getTemplate());
		this.formShop = new FormShop(data.getTemplate());
		if (((BWParams) getParameters()).getBwType() == BWType.CLASSIC) {
			this.chestShop.setUpgrade(true);
			this.formShop.setUpgrade(true);
		}

		this.chestShop.loadCategories();
		this.formShop.loadCategories();

	}

	public void selectLevel() {
		String map = this.votingManager.getWinner().getName();
		this.map = map;
		ArenaData data = (ArenaData) getGameManager().maps.get(this.map);
		loadArenaLevel();
		try {
			loadArenaData((ArenaData)data.clone());
		} catch (CloneNotSupportedException e) {
			e.printStackTrace();
		}
		this.votingManager.end();
		this.votingManager = null;
	}

	public void loadArenaLevel() {
		try {
			BedWars.getInstance().worldMgr.restartArena(this.map, this.id);
			Server.getInstance().loadLevel(this.map + "_" + id);
		} catch (Exception e) {

		}
	}

	public String getTime(int seconds) {
		int h = seconds / 3600;
		int m = (seconds % 3600) / 60;
		int s = seconds % 60;
		String sh = (h > 0 ? String.valueOf(h) + " " + "h" : "");
		String sm = (m < 10 && m > 0 && h > 0 ? "0" : "")
				+ (m > 0 ? (h > 0 && s == 0 ? String.valueOf(m) : String.valueOf(m) + " " + "min") : "");
		String ss = (s == 0 && (h > 0 || m > 0) ? ""
				: (s < 10 && (h > 0 || m > 0) ? "0" : "") + String.valueOf(s) + " " + "sec");
		return sh + (h > 0 ? " " : "") + sm + (m > 0 ? " " : "") + ss;
	}

	public ArenaData getData() {
		return mapsData;
	}

	public ArrayList<BWTeam> getAliveTeams() {
		ArrayList<BWTeam> teams = new ArrayList<BWTeam>();
		for (BWTeam team : this.getTeams()) {
			if ((team.getTeamBed().isDestroyed() && team.players.size() == 0)
					|| (!team.getTeamBed().isDestroyed() && team.players.size() == 0)) {
			} else {
				teams.add(team);
			}
		}
		return teams;
	}

	/**
	 * 
	 * JOIN/LEAVE
	 * 
	 */

	public void initGameData(GamePlayer pla) {
		BWPlayer player = (BWPlayer) pla;
		GameData data = new GameData(player);
		player.setGameData(data);
	}

	public void processSpawn(Player player, GamePlayer play) {
		BWPlayer pl = (BWPlayer) play;
		BedWars.getBossBar().removePlayer(player);
		player.removeAllEffects();
		player.teleport(Server.getInstance().getLevelByName(waitLobby + "_" + id).getSafeSpawn().add(0, 3, 0));
		Server.getInstance().getLevelByName(waitLobby + "_" + id).setTime(6000);
		Server.getInstance().getLevelByName(waitLobby + "_" + id).stopTime();
		Server.getInstance().getLevelByName(waitLobby + "_" + id).setRaining(false);
		bossBar.addPlayer(player);
		bossBar.setText(player, "Arena: " + TextFormat.AQUA + "bw-"+String.valueOf(getId()));
		player.setGamemode(0);
		player.getInventory().clearAll();
		player.setHealth(20);
		player.getFoodData().setLevel(20);
		players.forEach((id, pla) -> {
			pla.sendTip(Lang.send(pla,
					new String[] {
							"&a>> &e" + player.getName() + " &ajoined &b[" + String.valueOf(players.size()) + "/"
									+ String.valueOf(maxPlayers) + "]",
							"&a>> &e" + player.getName() + " &aприсоединился &b[" + String.valueOf(players.size()) + "/"
									+ String.valueOf(maxPlayers) + "]" }));
		});
		ActivableItem kitItem = new ActivableItem(Item.IRON_SWORD, new String[] { "&l&dKITS", "&l&dКЛАССЫ" }, pla -> {
			pl.kitMgr.showAllKits(pl);
		});
		ActivableItem leaveItem = new ActivableItem(Item.CLOCK, new String[] { "&l&eLEAVE", "&l&eВЫЙТИ" }, pla -> {
			leave(player, "lobby");
		});
		// if it's voting time
		waitScoreboard(player);
		if (PHASE == 0 || PHASE == 1 && time > 30) {
			player.getInventory().setItem(0, VOTE_ITEM);
			player.getInventory().setItem(4, kitItem);
			player.getInventory().setItem(8, leaveItem);
		} else if (PHASE == 1 && time <= 30 && time > 0) { // there is no voting now
			player.getInventory().setItem(0, TEAM_ITEM);
			player.getInventory().setItem(4, kitItem);
			player.getInventory().setItem(8, leaveItem);
		}
	}

	public void proccessSpectator(Player player, GamePlayer play) {
		player.getInventory().setItem(4, SPECTATOR_NEXT);
		player.teleport(level.getSafeSpawn());
	}

	public void spawn(Player p) {
		spawn(p, false);
	}

	public void spawn(Player p, boolean first) {
		giveArmor(p);
		GameData data = BedWars.getPlayer(p.getName()).getGameData();
		BWTeam team = getTeam(p);
		Item sword = Item.get(Item.WOODEN_SWORD);
		if (team.hasUpgrade(Upgrade.SHARPNESS)) {
			Enchantment sharpness = Enchantment.getEnchantment(Enchantment.ID_DAMAGE_ALL);
			sharpness.setLevel(2);
			sword.addEnchantment(sharpness);
		}
		p.getInventory().addItem(sword);
		if (BedWars.getPlayer(p.getName()).getGameData().hasKit()) {
			if (first) {
				BedWars.getPlayer(p.getName()).getGameData().getKit().giveKit(p);
				p.sendMessage(Lang.send(p,
						new String[] {
								BedWars.get().getPrefix("a") + "Given kit &b"
										+ BedWars.getPlayer(p.getName()).getGameData().getKit().getName(),
								BedWars.get().getPrefix("a") + "Выдан класс &b"
										+ BedWars.getPlayer(p.getName()).getGameData().getKit().getName() }));
			} else {
				BedWars.getPlayer(p.getName()).getGameData().getKit().respawn(p);
			}
		}
	}

	private void giveArmor(Player p) {
		TeamSettings settings = getTeam(p).getSettings();
		ItemHelmetLeather i1 = new ItemHelmetLeather();
		i1.setColor(settings.getMeta());
		p.getInventory().setArmorItem(0, i1);
		ItemChestplateLeather i2 = new ItemChestplateLeather();
		i2.setColor(settings.getMeta());
		p.getInventory().setArmorItem(1, i2);
		ItemLeggingsLeather i3 = new ItemLeggingsLeather();
		i3.setColor(settings.getMeta());
		p.getInventory().setArmorItem(2, i3);
		ItemBootsLeather i4 = new ItemBootsLeather();
		i4.setColor(settings.getMeta());
		p.getInventory().setArmorItem(3, i4);
	}

	@Override
	public void leave(Player player, String cause) {
		BWPlayer p = BedWars.getPlayer(player.getName());
		bossBar.removePlayer(player);
		GTScoreboard.removeScoreboard(player);
		leaveArena(player);
		for (NPC npc : villagerNPCs) {
			npc.despawn(player);
		}
		if (cause.equals("lobby")) {
			if (PartyManager.isInParty(player)) {
				Party party = PartyManager.getPartyByPlayer(player);
				if (party.isOwner(player.getName())) {
					for (String members : party.getEveryone()) {
						Player pla = Server.getInstance().getPlayer(members);
						BedWars.getPlayer(pla.getName().toLowerCase()).getBaseData().setLobby(true);
						pla.setGamemode(2);
						pla.setHealth(20);
						pla.setMaxHealth(20);
						pla.setExperience(0, 0);
						pla.getFoodData().setLevel(20);
						pla.getInventory().clearAll();
						BedWars.getPlayer(pla.getName()).setupLobbyDisplayName();
						pla.teleport(NovaCore.LEVEL.getSafeSpawn());
						leaveArena(pla);
						BedWars.get().handleSpawn(player);
					}
				} else {
					p.getBaseData().setLobby(true);
					player.setGamemode(2);
					player.removeAllEffects();
					player.getInventory().clearAll();
					player.setMaxHealth(20);
					player.setHealth(20);
					player.getFoodData().setLevel(20);
					player.teleport(NovaCore.LEVEL.getSafeSpawn());
					p.setupLobbyDisplayName();
					BedWars.get().handleSpawn(player);
				}
			} else {
				p.getBaseData().setLobby(true);
				player.setGamemode(2);
				player.removeAllEffects();
				player.getInventory().clearAll();
				player.setMaxHealth(20);
				player.setHealth(20);
				player.getFoodData().setLevel(20);
				player.teleport(NovaCore.LEVEL.getSafeSpawn());
				p.setupLobbyDisplayName();
				BedWars.get().handleSpawn(player);
			}
		}
	}

	public int totalTime = 60 * 30;

}

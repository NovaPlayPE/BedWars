package net.novaplay.bedwars.arena;

import cn.nukkit.block.*;
import cn.nukkit.blockentity.*;
import cn.nukkit.command.ConsoleCommandSender;
import cn.nukkit.entity.item.EntityItem;
import cn.nukkit.event.EventHandler;
import cn.nukkit.event.EventPriority;
import cn.nukkit.event.entity.*;
import cn.nukkit.event.player.*;
import cn.nukkit.inventory.*;
import cn.nukkit.item.Item;
import cn.nukkit.level.Level;
import cn.nukkit.level.Location;
import cn.nukkit.level.Position;
import cn.nukkit.level.format.FullChunk;
import cn.nukkit.level.particle.LavaDripParticle;
import cn.nukkit.level.particle.SmokeParticle;
import cn.nukkit.nbt.tag.CompoundTag;
import cn.nukkit.nbt.tag.DoubleTag;
import cn.nukkit.nbt.tag.FloatTag;
import cn.nukkit.nbt.tag.ListTag;
import cn.nukkit.network.protocol.PlaySoundPacket;
import cn.nukkit.utils.TextFormat;
import lombok.Getter;
import net.novaplay.api.minigames.IArena;
import net.novaplay.bedwars.BWLang;
import net.novaplay.bedwars.BWPlayer;
import net.novaplay.bedwars.BedWars;
import net.novaplay.bedwars.arena.object.GameData;
import net.novaplay.bedwars.arena.object.MaterialSpawner;
import net.novaplay.bedwars.arena.object.SpecialItems;
import net.novaplay.bedwars.arena.object.Team;
import net.novaplay.bedwars.arena.object.TeamSettings;
import net.novaplay.bedwars.arena.object.Trap;
import net.novaplay.bedwars.arena.shop.Shop;
import net.novaplay.bedwars.arena.voting.VotingManager;
import net.novaplay.bedwars.arena.voting.VotingMap;
import net.novaplay.bedwars.manager.BedWarsManager;
import net.novaplay.bedwars.maps.ArenaData;
import net.novaplay.bedwars.maps.MapType;
import net.novaplay.core.NovaCore;
import net.novaplay.core.bossbar.BossBar;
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
import ru.ragnok123.menuAPI.inventory.InventoryCategory;
import ru.ragnok123.menuAPI.inventory.InventoryMenu;
import ru.ragnok123.menuAPI.inventory.InventoryMenuHandler;
import ru.ragnok123.menuAPI.inventory.item.ItemClick;
import ru.ragnok123.menuAPI.inventory.item.ItemData;
import cn.nukkit.Player;
import cn.nukkit.Server;
import cn.nukkit.event.block.BlockPlaceEvent;
import cn.nukkit.event.block.BlockBreakEvent;
import cn.nukkit.event.Listener;
import cn.nukkit.math.Vector3;
import cn.nukkit.math.AxisAlignedBB;
import cn.nukkit.scheduler.Task;
import cn.nukkit.event.inventory.InventoryTransactionEvent;
import cn.nukkit.entity.*;

import java.io.IOException;
import java.util.*;

public abstract class Arena implements IArena{
	
	public static int WAITING_FOR_PLAYERS = 0;
	public static int COUNTDOWN = 1;
	public static int ANTI_DAMAGE = 2;
	public static int GAME = 3;
	public static int FINAL = 4;
	public static int POST_GAME = 5;
	
	public int PHASE = 0;
	public int time;
	
	public BedWarsManager bedWars;
	
	public BossBar bossBar;
	@Getter
	public Shop shopManager;
	
	public String id;
	public HashMap<String, Player> players = new HashMap<String, Player>();
	public HashMap<String,Player> spectators = new HashMap<String,Player>();
	public String[] maps1;
	public int maxPlayers = 16;
	public String map = "Voting";
	public Level level;
	public Task timer = null;
	public String waitLobby = "wait_lobby";
	
	public MapType playersMode;
	
	public ArrayList<Trap> traps = new ArrayList<Trap>();
	
	public ArenaData mapsData = null;
	public HashMap<TeamSettings,Team> aliveTeams = new HashMap<TeamSettings,Team>();
	public HashSet<Integer> allowedBlocks = new HashSet<Integer>(Arrays.asList(24, 26, 70, 92, 30, 42, 54, 89, 121, 19, 49, 45, 130));
	public VotingManager votingManager;
	public ResourceSpawner spawnerManager;
	public SpecialItems specItems;
	
	public ActivableItem TEAMS_ITEM = new ActivableItem(Item.BOOK, new String[] {"&l&cTeams", "&l&cКомманды"}, pl -> {
		SimpleFormMenu form = new SimpleFormMenu(Lang.send(pl, new String[] {"&l&cTeams", "&l&cКомманды"}), "");
		getTeams().forEach((k,t) -> {
			String text = t.getColor() + t.getName() + " §7(§b"+t.players.size()+"§7/§b"+t.maxMembers+"§7)";
			form.addButton(text, new ButtonResponse() {
				public void onResponse(Player re, Button sponse) {
					selectTeam(re, t.getSettings());
				}
			});
		});
		form.show(pl);
	}); 
	
	public ActivableItem VOTE_ITEM = new ActivableItem(Item.EMPTY_MAP, new String[] {"&l&2MAP VOTE","&l&2ВЫБРАТЬ КАРТУ"}, pla -> {
		SimpleFormMenu menu = new SimpleFormMenu(Lang.send(pla, new String[] {"&l&2MAPS","&l&2КАРТЫ"}),"");
		for(VotingMap mapka : votingManager.maps) {
			menu.addButton("§l§aMap: " + mapka.getName() + " §7(VOTES: §b"+votingManager.getVotes(mapka)+"§7)",Button.METHOD_PATH,"textures/items/map_locked.png", new ButtonResponse() {
				@Override
				public void onResponse(Player player, Button button) {
						votingManager.vote(player,mapka);
				}
			});
		}
		menu.show(pla);
	});
	
	
	public void reload() {
		aliveTeams.forEach((s,t) ->{
			t.getTeamBed().reset();
		});
		traps = new ArrayList<Trap>();
		aliveTeams = new HashMap<TeamSettings,Team>();
		level.unload();
		BedWars.getInstance().worldMgr.deleteWorld(map,id);
		map = "Voting";
		level = null;
		this.votingManager.run();
	}
	
	public int getMinPlayers() {
		int i = 2;
		return i;
	}
	
	public int getMaxPlayers() {
		int i = 0;
		switch(playersMode) {
		case FOUR_X_FOUR: i = 16; break;
		case FOUR_X_TWO: i = 8; break;
		case EIGHT_X_ONE: i = 2; break;
		case TWO_X_EIGHT: i = 16; break;
		case TWO_X_FOUR: i = 8; break;
		case TWO_X_ONE: i = 2; break;
		}
		return i;
	}
	
	/**
	 * 
	 * INIT
	 * 
	 * @param bw
	 * @param id
	 * @param playersMode
	 * @param maps
	 */
	public Arena(BedWarsManager bw, String id, MapType playersMode, String[] maps) {
		this.bedWars = bw;
		this.id = id;
		this.playersMode = playersMode;
		this.bossBar = new BossBar();
		this.votingManager = new VotingManager(this);
		
		loadShopManager();
		
		this.maps1 = maps;
		try {
			BedWars.getInstance().worldMgr.restartArena(this.waitLobby, this.id);
			Server.getInstance().loadLevel(this.waitLobby + "_" + id);
		} catch (IOException e) {}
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
	
	public  Task getGameTimer() {
		return this.timer;
	};
	public void loadTimer() {
		this.timer = new Timer(this);
	}
	
	
	public abstract void loadShopManager();
	public abstract void voteScoreboard(Player player);
	public abstract void teamScoreboard(Player player);
	
	/**
	 * 
	 * SETUP
	 * 
	 */
	
	public void loadArenaData(ArenaData data) {
		this.mapsData = data;
		this.aliveTeams = new HashMap<TeamSettings,Team>(data.getTeams());
	}
	
	
	public void selectLevel() {
		String map = this.votingManager.getWinner().getName();
		this.map = map;
		loadArenaLevel();
		loadArenaData(bedWars.maps.get(this.playersMode).get(this.map));
		this.votingManager.end();
	}
	
	public void loadArenaLevel() {
		try {
			BedWars.getInstance().worldMgr.restartArena(this.map, this.id);
			Server.getInstance().loadLevel(this.map + "_" + id);
		} catch (Exception e) {
			
		}
	}
	
	public String getTime(int seconds) {
		int h = seconds/ 3600;
	    int m = (seconds % 3600) / 60;
	    int s = seconds % 60;
	    String sh = (h > 0 ? String.valueOf(h) + " " + "h" : "");
	    String sm = (m < 10 && m > 0 && h > 0 ? "0" : "") + (m > 0 ? (h > 0 && s == 0 ? String.valueOf(m) : String.valueOf(m) + " " + "min") : "");
	    String ss = (s == 0 && (h > 0 || m > 0) ? "" : (s < 10 && (h > 0 || m > 0) ? "0" : "") + String.valueOf(s) + " " + "sec");
	    return sh + (h > 0 ? " " : "") + sm + (m > 0 ? " " : "") + ss;
	}
	
	public ArenaData getData() {
		return mapsData;
	}
	
	
	/**
	 * 
	 * TEAMS
	 * 
	 */

	
	public HashMap<TeamSettings,Team> getTeams(){
		return aliveTeams;
	}
	
	public void joinRandomTeam(Player player) {
		Team t = getSmallestTeam();
		TeamSettings settings = t.getSettings();
		selectTeam(player, settings);
	}
	
	public void selectTeam(Player player, TeamSettings settings) {
		BWPlayer p = BedWars.getPlayer(player.getName());
		if(getTeams().containsKey(settings)) {
			Team komanda = getTeams().get(settings);
			if(komanda.players.size() >= komanda.maxMembers) {
				player.sendMessage(Lang.send(player, new String[] {
						BedWars.getPrefix("c")+"This team is full",
						BedWars.getPrefix("c")+"Эта комманда уже полная"
				}));
				return;
			}
			if(komanda.players.containsKey(p.getPlayer().getName())) {
				Team currentTeam = getTeam(player);
				player.sendMessage(Lang.send(player, new String[] {
						BedWars.getPrefix("c")+"You are already in team "+currentTeam.getColor()+currentTeam.getName(),
						BedWars.getPrefix("c")+"Ты уже в комманде "+currentTeam.getColor() + currentTeam.getName()
				}));
				return;
			}
			if(getTeam(player) != null) {
				getTeam(player).players.remove(p.getPlayer().getName());
			}
			komanda.players.put(player.getName(),player);
			p.setupTeamDisplayName(getTeam(player).getColor());
			player.sendMessage(Lang.send(player, new String[] {
					BedWars.getPrefix("a")+"You have chooose team "+komanda.getColor()+komanda.getName(),
					BedWars.getPrefix("a")+"Ты выбрал команду"+komanda.getColor() + komanda.getName()
			}));
		}
	}
	
	
	
	public ArrayList<Team> getAliveTeams() {
        ArrayList<Team> teams = new ArrayList<Team>();
        for (Team team : this.getTeams().values()) {
        	if((team.getTeamBed().isDestroyed() && team.players.size() == 0 )|| (!team.getTeamBed().isDestroyed() && team.players.size() == 0)) {} else {
                teams.add(team);
        	}
        }
        return teams;
    }
	
	public Team getTeam(Player p) {
		Team t = null;
		for(Team team : getTeams().values()) {
			if(team.players.containsKey(p.getName())) {
				t = team;
			}
		}
		return t;
	}
	
	public Team getSmallestTeam() {
		Team t = null;
		int i = -1;
		for(Team team : getTeams().values()) {
			if(i == -1) {
				t = team;
				i = team.players.size();
			} else if(team.players.size() < i) {
				t = team;
				i = team.players.size();
			}
		}
		return t;
	}
	
	/**
	 * 
	 * JOIN/LEAVE
	 * 
	 */
	
	@SuppressWarnings("deprecation")
	public boolean addPlayer(Player player) {
		BWPlayer pl = BedWars.getPlayer(player.getName());
		if(PHASE >=2) {
			return false;
		} if(players.size() >= maxPlayers) {
			return false;
		}
		pl.setArena(this);
		GameData gd = new GameData(pl);
		pl.setGameData(gd);
		
		player.sendMessage(Lang.send(player, new String[] {
				BedWars.getPrefix("a")+"You have joined to " +this.id,
				BedWars.getPrefix("a")+"Ты присоединился к " +this.id
		}));
		NovaCore.getPlayer(player.getName()).setLobby(false);
		players.put(player.getName(), player);
		
		BedWars.getBossBar().removePlayer(player);
		Server.getInstance().getScheduler().scheduleDelayedTask(new Runnable() {
			@Override
			public void run() {
				GTScoreboard.removeScoreboard(player);
				player.removeAllEffects();
				player.teleport(Server.getInstance().getLevelByName(waitLobby + "_" + id).getSafeSpawn().add(0,3,0));
				Server.getInstance().getLevelByName(waitLobby + "_" + id).setTime(6000);
				Server.getInstance().getLevelByName(waitLobby + "_" + id).stopTime();
				Server.getInstance().getLevelByName(waitLobby + "_" + id).setRaining(false);
				bossBar.addPlayer(player);
				player.setGamemode(0);
				player.getInventory().clearAll();
				player.setHealth(20);
				player.getFoodData().setLevel(20);
				players.forEach((id,pla) -> {pla.sendTip(Lang.send(pla, new String[] {
						"&a>> &e"+player.getName()+" &ajoined &b["+String.valueOf(players.size())+"/"+String.valueOf(maxPlayers)+"]",
						"&a>> &e"+player.getName()+" &aприсоединился &b["+String.valueOf(players.size())+"/"+String.valueOf(maxPlayers)+"]"}));
				});
				ActivableItem kitItem = new ActivableItem(Item.IRON_SWORD, new String[]{"&l&dKITS", "&l&dКЛАССЫ"}, pla -> {
					pl.kitMgr.showAllKits(pl);
				});
				ActivableItem leaveItem = new ActivableItem(Item.CLOCK, new String[] {"&l&eLEAVE","&l&eВЫЙТИ"}, pla -> {
					leave(player,"lobby");
				});
				//if it's voting time
				if(PHASE == 0 || PHASE == 1 && time > 30) {
					player.getInventory().setItem(0,VOTE_ITEM);
					player.getInventory().setItem(4,kitItem);
					player.getInventory().setItem(8,leaveItem);
					voteScoreboard(player);
				} else if( PHASE == 1 && time <= 30 && time > 0) { //there is no voting now
					
					player.getInventory().setItem(0,TEAMS_ITEM);
					player.getInventory().setItem(4,kitItem);
					player.getInventory().setItem(8,leaveItem);
					teamScoreboard(player);
				}
			}
		},20);
		return true;
	}
	
	public void leaveArena(Player player) {
		BWPlayer pl = BedWars.getPlayer(player.getName());
		if(getTeam(player) != null) {
			getTeam(player).players.remove(player.getName());
		}
		players.remove(player.getName());
		if(spectators.containsKey(player.getName())) {
			spectators.remove(player.getName());
		}
		pl.getGameData().save();
		pl.setGameData(null);
		pl.setArena(null);
	}
	
	public boolean game(Player player) {
		return players.containsKey(player.getName());
	}
	
	public void leave(Player player, String cause) {
		BWPlayer p = BedWars.getPlayer(player.getName());
		p.setGameBoard(null);
		bossBar.removePlayer(player);
		GTScoreboard.removeScoreboard(player);
		leaveArena(player);
		if(cause.equals("lobby")) {
			p.getBaseData().setLobby(true);
			player.setGamemode(2);
			player.removeAllEffects();
			player.getInventory().clearAll();
			player.setMaxHealth(20);
			player.setHealth(20);
			player.getFoodData().setLevel(20);
			player.teleport(NovaCore.LEVEL.getSafeSpawn());
			p.setupLobbyDisplayName();
			BedWars.giveItems(player);
			GTScoreboard.sendScoreboard(player,p.getMainBoard());
			BedWars.getBossBar().addPlayer(player);
			BedWars.getBossBar().setText(BedWars.getInstance().getLobbyBossText());
		}
		else if(cause.equals("quit")) {
			
		} else if(cause.equals("kill")) {
			
		}
	}
	

	public int totalTime = 60*30;
	

}


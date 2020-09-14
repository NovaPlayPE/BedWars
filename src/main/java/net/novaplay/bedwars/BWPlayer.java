package net.novaplay.bedwars;

import cn.nukkit.utils.TextFormat;
import lombok.Getter;
import lombok.Setter;
import net.novaplay.api.player.GamePlayer;
import net.novaplay.bedwars.arena.Arena;
import net.novaplay.bedwars.arena.object.GameData;
import net.novaplay.bedwars.arena.object.Team;
import net.novaplay.bedwars.kit.KitManager;
import net.novaplay.callback.MySQLCallback;
import net.novaplay.core.Lang;
import net.novaplay.core.NovaCore;
import net.novaplay.core.player.DisplayName;
import net.novaplay.core.player.NPlayer;
import ru.ragnok123.gtscoreboard.scoreboard.Scoreboard;

import java.util.HashMap;

import cn.nukkit.Player;
import cn.nukkit.inventory.Inventory;

public class BWPlayer implements GamePlayer{
	
	
	public static String UNRANKED = "unranked";
	public static String BRONZ = "bronz";
	public static String SILVER = "silver";
	public static String GOLD = "gold";
	public static String PLATINUM = "platinum";
	public static String DIAMOND = "diamond";
	public static String CHALLENGER = "challenger";
	public static String MASTER = "master";
	public static String CHAMPION = "champion";
	//public static String 
	
	public KitManager kitMgr = null;
	
	@Getter
	public Player player = null;
	@Setter
	public NPlayer baseData = null;
	
	@Getter
	@Setter
	public GameData gameData = null;
	
	public NPlayer getBaseData() {
		return NovaCore.getPlayer(this.getPlayer().getName());
	}
	
	@Getter
	@Setter
	public Scoreboard mainBoard = null;
	
	@Getter
	@Setter
	public Scoreboard gameBoard = null;
	
	public boolean isShopping = false;
	public boolean isRescuePlatformUsed = false;
	
	public int wins=0; //      wins
	public int kills=0; //
	public int deaths=0; //
	public int loses=0; //
	public double kdRatio=0;
	public int killsPerRound = 0;
	public int recordKillsPerRound=0; //
	public String rank = UNRANKED;
	public int xp = 0;
	public int gamesPlayed=0;
	public int bedsBroken=0;
	private boolean isRegistered = true;

	
	public BWPlayer(Player player) {
		this.player = player;
		kitMgr = new KitManager(this.player);
		NovaCore.getInstance().mysql.fetchData(new MySQLCallback<HashMap<String,Object>>(){
			public void accept(HashMap<String,Object> map) {
				if(!map.isEmpty()) {
					isRegistered = true;
					rank = (String) map.get("rank");
					loses = (int) map.get("loses");
					wins = (int) map.get("wins");
					kills = (int) map.get("kills");
					deaths = (int) map.get("deaths");
					recordKillsPerRound = (int) map.get("maxKills");
					gamesPlayed = (int) map.get("games");
					bedsBroken = (int) map.get("beds");
					xp = (int) map.get("exp");
					kitMgr.loadData();
				} else {
					isRegistered = false;
				}
			}
			public void fail(Throwable fail) {
				
			}
		}, player.getName().toLowerCase(), "bw_stats");
	}
	
	public String getRank() {
		return rank;
	}
	
	public String getPrefix() {
		String format = "";
		switch(getRank()) {
		case "unranked":
			format = TextFormat.GRAY + "[UNRANKED] "; 
			break;
		case "bronz":
			format = TextFormat.GRAY + "[" + TextFormat.DARK_GREEN + "BRONZ" + TextFormat.GRAY + "] ";
			break;
		case "silver":
			format = TextFormat.GRAY + "[" + TextFormat.WHITE + "SILVER" + TextFormat.GRAY + "] ";
			break;
		case "gold":
			format = TextFormat.GRAY + "[" + TextFormat.GOLD + "GOLD" + TextFormat.GRAY + "] ";
			break;
		case "platinum":
			format = TextFormat.GRAY + "[PLATINUM] "; 
			break;
		case "diamond":
			format = TextFormat.GRAY + "[" + TextFormat.AQUA + "DIAMOND" + TextFormat.GRAY + "] ";
			break;
		case "challenger":
			format = TextFormat.GRAY + "[" + TextFormat.GREEN + "CHALLENGER" + TextFormat.GRAY + "] ";
			break;
		case "master":
			format = TextFormat.GRAY + "[" + TextFormat.LIGHT_PURPLE + "MASTER" + TextFormat.GRAY + "] ";
			break;
		case "champion":
			format = TextFormat.GRAY + "[" + TextFormat.LIGHT_PURPLE + "CHAMPION" + TextFormat.GRAY + "] ";
			break;
		}
		return format;
	}
	
	public String getGameNick() {
		DisplayName display = getBaseData().getDisplayManager();
		return display.getSuffix()+display.getColor()+display.getName();
	}
	
	public void setupTeamDisplayName(TextFormat color) {
		String stringColor = ""+color;
		DisplayName display = getBaseData().getDisplayManager();
		display.setSuffix(getPrefix());
		display.setLevelVisible(false);
		display.setRankVisible(getBaseData().hasRankWhileFake());
		display.setColorVisible(true);
		display.setColor(stringColor);
		display.setName(getBaseData().getPlayerName());
		getPlayer().setDisplayName(display.getFinalFormat());
		getPlayer().setNameTag(getPlayer().getDisplayName());
	}
	
	public void setupLobbyDisplayName() {
		DisplayName display = getBaseData().getDisplayManager();
		display.setSuffix(getPrefix());
		display.setLevelVisible(true);
		display.setRankVisible(getBaseData().hasRankWhileFake());
		display.setColorVisible(false);
		display.setName(getBaseData().getPlayerName());
		getPlayer().setDisplayName(display.getFinalFormat());
		getPlayer().setNameTag(getPlayer().getDisplayName());
	}
	
	public void setRank(String rank) {
		this.rank = rank;
	}
	
	public int getLoses() {
		return loses;
	}
	
	public void addLoses(int loses) {
		this.loses = loses;
	}
	
	public int getBeds() {
		return this.bedsBroken;
	}
	
	public void addBeds(int beds) {
		this.bedsBroken += beds;
	}
	
	public int getGames() {
		return this.gamesPlayed;
	}
	
	public void addGames(int games) {
		this.gamesPlayed += games;
	}
	
	public int getDeaths() {
		return this.deaths;
	}
	
	public void addDeaths(int deaths) {
		this.deaths += deaths;
	}
	
	public int getExp() {
		return this.xp;
	}
	
	public void addExp(int exp) {
		this.xp += exp;
		if(this.xp >= getRequiredExp(getRank())) {
			rankUp(getRank());
		}
	}
	
	public void reduceExp(int exp) {
		this.xp -= exp;
		if(this.xp < 0) {
			rankDown(getRank());
		}
	}
	
	private void rankUp(String currentLevel) {
		switch(currentLevel) {
		case "unranked":
			this.setRank(BRONZ);
			this.xp = 0;
			break;
		case "bronz":
			this.setRank(SILVER);
			this.xp = 0;
			break;
		case "silver":
			this.setRank(GOLD);
			this.xp = 0;
			break;
		case "gold":
			this.setRank(PLATINUM);
			this.xp = 0;
			break;
		case "platinum":
			this.setRank(DIAMOND);
			this.xp = 0;
			break;
		case "diamond":
			this.setRank(CHALLENGER);
			this.xp = 0;
			break;
		case "challenger":
			this.setRank(MASTER);
			this.xp = 0;
			break;
		case "master":
			this.setRank(CHAMPION);
			this.xp = 0;
			break;
		case "champion":
			break;
		}
		//getPlayer().sendTitle(BWLang.t("rank_up",getPlayer()),BWLang.t("rank_new",getPlayer(),getPrefix()));
		getPlayer().sendMessage(Lang.send(getPlayer(), new String[] {
			BedWars.getPrefix("a")+"Congratulations, you become " + getPrefix(),
			BedWars.getPrefix("a")+"Поздравляем, ты достиг уровня " + getPrefix()
		}));
	}
	
	private void rankDown(String currentLevel) {
		switch(currentLevel) {
		case "unranked":
			this.xp = 0; //hack
			break;
		case "bronz":
			this.setRank(UNRANKED);
			this.xp = getRequiredExp(getRank()) - 3;
			break;
		case "silver":
			this.setRank(BRONZ);
			this.xp = getRequiredExp(getRank()) - 4;
			break;
		case "gold":
			this.setRank(SILVER);
			this.xp = getRequiredExp(getRank()) - 5;
			break;
		case "platinum":
			this.setRank(GOLD);
			this.xp = getRequiredExp(getRank()) - 6;
			break;
		case "diamond":
			this.setRank(PLATINUM);
			this.xp = getRequiredExp(getRank()) - 7;
			break;
		case "challenger":
			this.setRank(DIAMOND);
			this.xp = getRequiredExp(getRank()) - 8;
			break;
		case "master":
			this.setRank(CHALLENGER);
			this.xp = getRequiredExp(getRank()) - 9;
			break;
		case "champion":
			this.setRank(MASTER);
			this.xp = getRequiredExp(getRank()) - 10;
			break;
		}
		getPlayer().sendMessage(Lang.send(getPlayer(), new String[] {
				BedWars.getPrefix("a")+"We do not ongratulate, you dismised to " + getPrefix(),
				BedWars.getPrefix("a")+"Мы не поздравляем, ты понижен до " + getPrefix()
			}));
	}
	
	public String getProgress(){
		float percent = (float) getExp() / (float) getRequiredExp(getRank());
		int progress = (int) ((int) 20 * percent);
		int leftOver = (20 - progress);
		StringBuilder b = new StringBuilder();
		b.append("§a");
		for(int i = 0; i < progress;i++) {
			b.append("|");
		}
		b.append("§7");
		for(int i = 0; i < leftOver; i++) {
			b.append("|");
		}
		return b.toString();
	}
	
	public int getRequiredExp(String level) {
		int exp = 0;
		switch(level) {
		case "unranked":
			exp = 6;
			break;
		case "bronz":
			exp = 12;
			break;
		case "silver":
			exp = 24;
			break;
		case "gold":
			exp = 48;
			break;
		case "platinum":
			exp = 96;
			break;
		case "diamond":
			exp = 192;
			break;
		case "challenger":
			exp = 384;
			break;
		case "master":
			exp = 768;
			break;/*
		case "champion":
			exp = 1563;
			break;
			*/
		}
		return exp;
	}
	
	public void addRound(int kills) {
		killsPerRound +=  1;
		if(killsPerRound > getRecord()) {
			recordKillsPerRound += 1;
		}
	}
	
	public int getRound() {
		return killsPerRound;
	}
	
	public int getRecord() {
		return recordKillsPerRound;
	}
	
	public int getKills() {
		return kills;
	}
	
	public void addKills(int kills) {
		this.kills += kills;
	}
	
	public int getWins() {
		return this.wins;
	}
	
	public void addWins(int wins) {
		this.wins += wins;
	}
	
	@Getter
	@Setter
	public Arena arena = null;
	
	public boolean isShopping() {
		return isShopping;
	}
	
	public void createData() {
		NovaCore.getInstance().mysql.updateData("INSERT INTO `bw_stats` (`nickname`,`rank`,`wins`,`kills`,`deaths`,`loses`,`maxKills`,`games`,`beds`,`exp`) VALUES ('"+getPlayer().getName().toLowerCase()+"','"+UNRANKED+"','0','0','0','0','0','0','0','0')");
		NovaCore.getInstance().mysql.updateData("INSERT INTO `bw_kits` (`nickname`,`builder`,`knight`,`wizzard`,`ghost`,`ninja`,`slayer`,`railer`,`protector`,`rusher`) VALUES ('"+getPlayer().getName().toLowerCase()+"','false','false','false','false','false','false','false','false','false')");
		kitMgr.loadData();
	}
	
	public void save() {
		NovaCore.getInstance().mysql.updateData("UPDATE `bw_stats` SET `rank` = '"+rank+"' WHERE `nickname`='"+getPlayer().getName().toLowerCase()+"'");
		NovaCore.getInstance().mysql.updateData("UPDATE `bw_stats` SET `wins` ='"+wins+"' WHERE `nickname`='"+getPlayer().getName().toLowerCase()+"'");
		NovaCore.getInstance().mysql.updateData("UPDATE `bw_stats` SET `loses` ='"+loses+"' WHERE `nickname`='"+getPlayer().getName().toLowerCase()+"'");
		NovaCore.getInstance().mysql.updateData("UPDATE `bw_stats` SET `kills` = '"+kills+"' WHERE `nickname`='"+getPlayer().getName().toLowerCase()+"'");
		NovaCore.getInstance().mysql.updateData("UPDATE `bw_stats` SET `deaths` ='"+deaths+"' WHERE `nickname`='"+getPlayer().getName().toLowerCase()+"'");
		NovaCore.getInstance().mysql.updateData("UPDATE `bw_stats` SET `maxKills` = '"+recordKillsPerRound+"' WHERE `nickname`='"+getPlayer().getName().toLowerCase()+"'");
		NovaCore.getInstance().mysql.updateData("UPDATE `bw_stats` SET `games` = '"+gamesPlayed+"' WHERE `nickname`='"+getPlayer().getName().toLowerCase()+"'");
		NovaCore.getInstance().mysql.updateData("UPDATE `bw_stats` SET `beds` = '"+bedsBroken+"' WHERE `nickname`='"+getPlayer().getName().toLowerCase()+"'");
		NovaCore.getInstance().mysql.updateData("UPDATE `bw_stats` SET `exp` = '"+xp+"' WHERE `nickname`='"+getPlayer().getName().toLowerCase()+"'");
		kitMgr.save();
	}
	
	public boolean isRegistered()
	{
		return isRegistered;
	}
	
}

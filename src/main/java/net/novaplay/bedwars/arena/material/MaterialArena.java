package net.novaplay.bedwars.arena.material;

import java.util.ArrayList;

import cn.nukkit.Player;
import cn.nukkit.scheduler.Task;
import net.novaplay.bedwars.BWLang;
import net.novaplay.bedwars.BWPlayer;
import net.novaplay.bedwars.BedWars;
import net.novaplay.bedwars.arena.Arena;
import net.novaplay.bedwars.arena.shop.MaterialShop;
import net.novaplay.bedwars.manager.BedWarsManager;
import net.novaplay.bedwars.maps.MapType;
import net.novaplay.core.lang.Lang;
import ru.ragnok123.gtscoreboard.GTScoreboard;
import ru.ragnok123.gtscoreboard.scoreboard.Criteria;
import ru.ragnok123.gtscoreboard.scoreboard.DisplaySlot;
import ru.ragnok123.gtscoreboard.scoreboard.Scoreboard;
import ru.ragnok123.gtscoreboard.scoreboard.ScoreboardObjective;

public class MaterialArena extends Arena {

	public MaterialArena(BedWarsManager bw, Integer id, MapType playersMode, ArrayList<String> maps) {
		super(bw, id, playersMode, maps);
	}

	@Override
	public void loadShopManager() {
		this.shopManager = new MaterialShop(this);
		
	}

	@Override
	public void voteScoreboard(Player player) {
		GTScoreboard.removeScoreboard(player);
		Scoreboard board = new Scoreboard();
		ScoreboardObjective obj = board.registerNewObjective("bw_"+id,Criteria.DUMMY);
		obj.setDisplaySlot(DisplaySlot.SIDEBAR);
		obj.setDisplayName("§l§e"+id);
		obj.registerScore("wait_player_regime",Lang.send(player, new String[] {"&7>> &aMode","&7>> &aРежим"}),7);
		obj.registerScore("wait_player_regime_id","§7>> §a"+this.playersMode.getStringMode(),6);
		obj.registerScore("wait_empty", " ",5);
		obj.registerScore("wait_mode_regime",Lang.send(player, new String[] {"&7>> &aGamemode", "&7>> &aИгровой режим"}),4);
		obj.registerScore("wait_mode_regime_id","§7>> §aMATERIAL",3);
		obj.registerScore("wait_kit", Lang.send(player, new String[] {"&7>> &fKit: &bNONE", "&7>> &fКласс: ОТСУТСТВУЕТ"}),2);
		obj.registerScore("wait_empty_2", "  ",1);
		obj.registerScore("wait_web", "§e  www.nova-play.eu",0);
		board.addUpdater(b -> {
			BWPlayer d = BedWars.getPlayer(player.getName());
			String kitName = d.getGameData().hasKit() ? d.getGameData().getKit().getName() : Lang.send(player, new String[] {
					"NONE",
					"ОТСУТСТВУЕТ"});
			obj.setScoreText("wait_player_regime",Lang.send(player, new String[] {"&7>> &aMode","&7>> &aРежим"}));
			obj.setScoreText("wait_player_regime_id","§7>> §a"+this.playersMode.getStringMode());
			obj.setScoreText("wait_emptu", " ");
			obj.setScoreText("wait_mode_regime",Lang.send(player, new String[] {"&7>> &aGamemode", "&7>> &aИгровой режим"}));
			obj.setScoreText("wait_mode_regime_id","§7>> §aMATERIAL");
			obj.setScoreText("wait_kit", Lang.send(player, new String[] {"&7>> &fKit: &b"+kitName, "&7>> &fКласс: &b"+kitName}));
			obj.setScoreText("wait_emtpy_2", "  ");
			obj.setScoreText("wait_web", "§e  www.nova-play.eu");
		});
		
		/**
		 * 	 	  bw-5
		 * >> Players mode     7
		 * >> 4x4       	   6
		 *          		   5
		 * >> Game mode		   4
		 * >> Classic          3
		 * >> Kit: NONE        2
		 * 			           1
		 *   www.nova-play.eu  0
		 */
		
		GTScoreboard.sendScoreboard(player,board);
		(BedWars.getPlayer(player.getName())).setGameBoard(board);
	}

	@Override
	public void teamScoreboard(Player player) {
		GTScoreboard.removeScoreboard(player);
		Scoreboard board = new Scoreboard();
		ScoreboardObjective obj = board.registerNewObjective("bw_"+this.id, Criteria.DUMMY);
		obj.setDisplaySlot(DisplaySlot.SIDEBAR);
		obj.setDisplayName(Lang.send(player, new String[] {
				"&c---&2Map: &e"+this.map+" &c---",
				"&c---&2Карта: &e"+this.map+" &c---"
		}));
		getTeams().forEach(s -> {obj.registerScore("bw_teams_"+s.getName(), s.getStatus(), s.scoreboardPos);});
		obj.registerScore("bw_empty", " ", 4);
		obj.registerScore("bw_materials", Lang.send(player, new String[] {"&7>> &fMaterials: &e","&7>> &fМатериалов: &e"}) + "0",3);
		obj.registerScore("bw_kit", Lang.send(player, new String[] {"&7>> &fKit: &bNONE", "&7>> &fКласс: ОТСУТСТВУЕТ"}),2);
		obj.registerScore("bw_empty_2", "  ",1);
		obj.registerScore("bw_teams_web", "§e  www.nova-play.eu",0);
		board.addUpdater(b -> {
			BWPlayer d = BedWars.getPlayer(player.getName());
			String kitName = d.getGameData().hasKit() ? d.getGameData().getKit().getName() : Lang.send(player, new String[] {
					"NONE",
					"ОТСУТСТВУЕТ"});
			getTeams().forEach(s->{obj.setScoreText("bw_teams_"+s.getName(), s.getStatus());});
			obj.setScoreText("bw_materials", Lang.send(player, new String[] {"&7>> &fMaterials: &e","&7>> &fМатериалов: &e"}) + String.valueOf(d.getGameData().resources));
			obj.setScoreText("bw_kit", Lang.send(player, new String[] {"&7>> &fKit: &b"+kitName, "&7>> &fКласс: &b"+kitName}));
		});
		
		GTScoreboard.sendScoreboard(player,board);
		(BedWars.getPlayer(player.getName())).setGameBoard(board);
		/**
		 * 	 ---Map: mapicka---
		 * >> [X]Red:  1       7
		 * >> [X]Blue: 2   	   6
		 * >> [x]Lime: 4	   5
		 * 					   4
		 * >> Materials: 12    3
		 * >> Kit: NONE        2
		 * 			    	   1
		 *   www.nova-play.eu  0
		 */
		
	}

	@Override
	public void addSpectator(Player arg0) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public int getId() {
		// TODO Auto-generated method stub
		return 0;
	}

}

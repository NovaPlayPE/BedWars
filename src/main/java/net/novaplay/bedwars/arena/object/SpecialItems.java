package net.novaplay.bedwars.arena.object;

import cn.nukkit.Player;
import cn.nukkit.item.Item;
import net.novaplay.core.lang.Lang;
import net.novaplay.core.utils.ActivableItem;
import ru.ragnok123.menuAPI.form.impl.SimpleFormMenu;
import ru.ragnok123.menuAPI.form.impl.elements.Button;
import ru.ragnok123.menuAPI.form.impl.response.ButtonResponse;
import net.novaplay.bedwars.arena.Arena;
import net.novaplay.bedwars.arena.voting.VotingMap;

public class SpecialItems {

	public Arena arena = null;
	
	public ActivableItem TEAMS_ITEM = null;
	public ActivableItem VOTE_ITEM = null;
	
	public SpecialItems(Arena arena) {
		this.arena = arena;
	}
	
	public void init() {
		TEAMS_ITEM = new ActivableItem(Item.BOOK, new String[] {"&l&cTeams", "&l&cКомманды"}, pl -> {
			SimpleFormMenu form = new SimpleFormMenu(Lang.send(pl, new String[] {"&l&cTeams", "&l&cКомманды"}), "");
			this.arena.getTeams().forEach((k,t) -> {
				String text = t.getColor() + t.getName() + " §7(§b"+t.players.size()+"§7/§b"+t.maxMembers+"§7)";
				form.addButton(text, new ButtonResponse() {
					public void onResponse(Player re, Button sponse) {
						arena.selectTeam(re, t.getSettings());
					}
				});
			});
			form.show(pl);
		}); 
		
		VOTE_ITEM = new ActivableItem(Item.EMPTY_MAP, new String[] {"&l&2MAP VOTE","&l&2ВЫБРАТЬ КАРТУ"}, pla -> {
			SimpleFormMenu menu = new SimpleFormMenu(Lang.send(pla, new String[] {"&l&2MAPS","&l&2КАРТЫ"}),"");
			for(VotingMap mapka : arena.votingManager.maps) {
				menu.addButton("§l§aMap: " + mapka.getName() + " §7(VOTES: §b"+arena.votingManager.getVotes(mapka)+"§7)",Button.METHOD_PATH,"textures/items/map_locked.png", new ButtonResponse() {
					@Override
					public void onResponse(Player player, Button button) {
							arena.votingManager.vote(player,mapka);
					}
				});
			}
			menu.show(pla);
		});
	}

}

package net.novaplay.bedwars.arena.object;

import cn.nukkit.Player;
import net.novaplay.api.kits.Kit;
import net.novaplay.api.player.IGameData;
import net.novaplay.bedwars.BWPlayer;
import net.novaplay.bedwars.BedWars;
import net.novaplay.bedwars.arena.shop.BWShop;
import net.novaplay.bedwars.arena.shop.FormShop;
import net.novaplay.bedwars.arena.shop.InventoryShop;
import net.novaplay.core.lang.Lang;
import lombok.Getter;
import lombok.Setter;

public class GameData implements IGameData{

	@Getter
	private BWPlayer player;
	
	private int kills = 0;
	private int deaths = 0;
	private int beds = 0;
	private int killStreak = 0;
	private int highKillStreak;
	
	@Getter
	@Setter
	private BWShop shop;
	
	public boolean dead = false;
	
	
	public Player damager = null;
	public Player target = null;
	
	public int resources = 0;
	
	
	public Kit kit = null;
	
	public GameData(BWPlayer pla) {
		this.player = pla;
		if(pla.getShopSystem().equals(BWPlayer.SHOP_CLASSIC)) {
			this.shop = new InventoryShop();
		} else {
			this.shop = new FormShop();
		}
	}
	
	public boolean isDead() {
		return dead;
	}
	
	public void addKill(int kill) {
		kills += kill;
		killStreak += kill;
	}
	public void addDeath(int death) {
		deaths+=death;
		if(killStreak > highKillStreak) {
			highKillStreak = killStreak;
		}
	}
	
	public void addBed(int bed) {
		this.beds += bed;
	}
	
	public void equipKit(String id, boolean v) {
		if(v) {
			kit = getPlayer().kitMgr.getKit(id);
			getPlayer().getPlayer().sendMessage(Lang.send(getPlayer().getPlayer(), new String[] {
					BedWars.get().getPrefix("a")+"You chose kit &b" + id,
					BedWars.get().getPrefix("a")+"Ты выюрал класс &b" + id
				}));
		} else {
			getPlayer().getPlayer().sendMessage(Lang.send(getPlayer().getPlayer(), new String[] {
					BedWars.get().getPrefix("a")+"Sorry, but you don't have bought this kit",
					BedWars.get().getPrefix("a")+"Извините, но у вас не куплен данный класс"
				}));
		}
	}
	
	public boolean hasKit() {
		return this.kit != null;
	}
	
	public Kit getKit() {
		return this.kit;
	}
	
	public void save() {
		getPlayer().addKills(kills);
		getPlayer().addDeaths(deaths);
		getPlayer().addBeds(beds);
	}

}

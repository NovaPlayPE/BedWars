package net.novaplay.bedwars.kit.data;

import cn.nukkit.Player;
import net.novaplay.api.minigames.kits.KitData;
import net.novaplay.api.minigames.player.GamePlayer;
import net.novaplay.bedwars.BWPlayer;
import net.novaplay.bedwars.BedWars;
import net.novaplay.core.lang.Lang;

public class CoinsData implements KitData {

	private String id = "";
	private String name = "";
	private int money = 0;
	
	public CoinsData(String id, String name, int money) {
		this.name = name;
		this.money = money;
		this.id = id;
	}
	
	@Override
	public String getName() {
		return this.name;
	}

	@Override
	public void buy(Player p, GamePlayer d) {
		if(!(d instanceof BWPlayer)) return;
		
		if(d.getBaseData().getMoney() >= money) {
			d.getBaseData().addMoney(-money);
			((BWPlayer)d).kitMgr.buyKit(id);
			p.sendMessage(Lang.send(p, new String[] {
					BedWars.get().getPrefix("a") + "You successfully bought this kit",
					BedWars.get().getPrefix("a") + "Ты успешно купил этот класс"
			}));
		} else {
			p.sendMessage(Lang.send(p, new String[] {
					BedWars.get().getPrefix("c") + "Sorry, but you have no enough money\n"+BedWars.get().getPrefix("c")+"This kit costs &b"+String.valueOf(money) +
					" &ecoins&c, but you have &b"+String.valueOf(d.getBaseData().getMoney()) + " &ecoins\n"+
					BedWars.get().getPrefix("c")+"Earn &b"+String.valueOf(money - d.getBaseData().getMoney()) + " &ecoins",
					BedWars.get().getPrefix("c") + "Извините, но у вас недостаточно монет\n"+BedWars.get().getPrefix("c")+"Этот класс стоит &b"+String.valueOf(money) +
					" &eмонет&c, но у вас только &b"+String.valueOf(d.getBaseData().getMoney()) + " &eмонет\n"+
					BedWars.get().getPrefix("c")+"Заработайте еще &b"+String.valueOf(money - d.getBaseData().getMoney()) + " &eмонет"
			}));
		}
	}

}

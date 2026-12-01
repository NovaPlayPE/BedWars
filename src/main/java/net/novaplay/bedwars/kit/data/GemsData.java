package net.novaplay.bedwars.kit.data;

import cn.nukkit.Player;
import net.novaplay.api.minigames.kits.KitData;
import net.novaplay.api.minigames.player.GamePlayer;
import net.novaplay.bedwars.BWPlayer;
import net.novaplay.bedwars.BedWars;
import net.novaplay.core.lang.Lang;

public class GemsData implements KitData {

	private String id = "";
	private String name = "";
	private int gems = 0;
	
	public GemsData(String id, String name, int gems) {
		this.name = name;
		this.gems = gems;
		this.id = id;
	}
	
	@Override
	public String getName() {
		return this.name;
	}

	@Override
	public void buy(Player p, GamePlayer d) {
		if(!(d instanceof BWPlayer)) return;
		
		if(d.getBaseData().getGems() >= gems) {
			d.getBaseData().addGems(-gems);
			((BWPlayer)d).kitMgr.buyKit(id);
			p.sendMessage(Lang.send(p, new String[] {
					BedWars.get().getPrefix("a") + "You successfully bought this kit",
					BedWars.get().getPrefix("a") + "Ты успешно купил этот класс"
			}));
		} else {
			p.sendMessage(Lang.send(p, new String[] {
					BedWars.get().getPrefix("c") + "Sorry, but you have no enough gems\n"+BedWars.get().getPrefix("c")+"This kit costs &b"+String.valueOf(gems) +
					" &agems&c, but you have &b"+String.valueOf(d.getBaseData().getGems()) + " &agems\n"+
					BedWars.get().getPrefix("c")+"Earn &b"+String.valueOf(gems - d.getBaseData().getGems()) + " &agems",
					BedWars.get().getPrefix("c") + "Извините, но у вас недостаточно гемов\n"+BedWars.get().getPrefix("c")+"Этот класс стоит &b"+String.valueOf(gems) +
					" &aгемов&c, но у вас только &b"+String.valueOf(d.getBaseData().getGems()) + " &aгемов\n"+
					BedWars.get().getPrefix("c")+"Заработайте еще &b"+String.valueOf(gems - d.getBaseData().getGems()) + " &aгемов"
			}));
		}
	}

}

package net.novaplay.bedwars.kit.data;

import cn.nukkit.Player;
import net.novaplay.api.minigames.kits.KitData;
import net.novaplay.api.minigames.player.GamePlayer;
import net.novaplay.bedwars.BWPlayer;
import net.novaplay.bedwars.BedWars;
import net.novaplay.core.lang.Lang;

public class PermissionData implements KitData {

	private String id = "";
	private String name = "";
	private String perm;
	
	private String getColorfulPerm() {
		String p = "&";
		if(perm.equals("vip")) {
			p = "&9VIP";
		} else if(perm.equals("mvp")) {
			p = "&dMVP";
		} else if(perm.equals("vgp")) {
			p = "&eVGP";
		}
		return p;
	}
	
	public PermissionData(String id, String name, String perm) {
		this.name = name;
		this.perm = perm;
		this.id = id;
	}
	
	@Override
	public String getName() {
		return this.name;
	}

	@Override
	public void buy(Player p, GamePlayer d) {
		if(!(d instanceof BWPlayer)) return;
		
		if(p.hasPermission("novaplay."+this.perm)) {
			((BWPlayer)d).kitMgr.buyKit(id);
			p.sendMessage(Lang.send(p, new String[] {
					BedWars.get().getPrefix("a") + "You successfully bought this kit",
					BedWars.get().getPrefix("a") + "Ты успешно купил этот класс"
			}));
		} else {
			p.sendMessage(Lang.send(p, new String[] {
					BedWars.get().getPrefix("c") + "Sorry, but this kit is available only for " + getColorfulPerm() + "&cor above",
					BedWars.get().getPrefix("c") + "Извините, но данный класс домтупел только для " + getColorfulPerm() +"&cили выше"
			}));
		}
	}

}

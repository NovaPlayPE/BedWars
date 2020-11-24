package net.novaplay.bedwars.kit;

import java.util.*;

import cn.nukkit.Player;
import net.novaplay.api.kits.BaseKitManager;
import net.novaplay.bedwars.BWLang;
import net.novaplay.bedwars.BWPlayer;
import net.novaplay.bedwars.BedWars;
import net.novaplay.bedwars.kit.data.*;
import net.novaplay.bedwars.kit.impl.*;
import net.novaplay.callback.MySQLCallback;
import net.novaplay.core.NovaCore;
import net.novaplay.core.lang.Lang;
import ru.ragnok123.menuAPI.form.impl.SimpleFormMenu;
import ru.ragnok123.menuAPI.form.impl.elements.Button;
import ru.ragnok123.menuAPI.form.impl.response.*;

public class KitManager extends BaseKitManager {
	
	public KitManager(Player p) {
		super(p);
	}

	public String[] kitList = new String[] {"builder", "knight","wizzard","ghost","ninja",
			"slayer", "railer", "protector", "rusher"};

	@Override
	public String getMySqlTable() {
		return "bw_kits";
	}

	@Override
	public String getPrefix(String c) {
		return BedWars.getPrefix(c);
	}

	@Override
	public void registerKits() {
		registerNewKit("builder", new BuilderKit());
		registerNewKit("knight", new KnightKit());
		registerNewKit("wizzard", new WizzardKit());
		registerNewKit("ghost", new GhostKit());
		registerNewKit("ninja", new NinjaKit());
		registerNewKit("slayer", new SlayerKit());
		registerNewKit("railer", new RailerKit());
		registerNewKit("protector", new ProtectorKit());
		registerNewKit("rusher", new RusherKit());
	}
	
	@Override
	public void registerKitsData() {
		registerNewKitData("builder", new CoinsData("builder","Builder",5000));
		registerNewKitData("knight", new CoinsData("knight","Knight",5000));
		registerNewKitData("wizzard", new GemsData("wizzard", "Wizzard",50));
		registerNewKitData("ghost", new CoinsData("ghost", "Ghost",10000));
		registerNewKitData("ninja", new PermissionData("ninja", "Ninja", "vgp"));
		registerNewKitData("slayer", new PermissionData("slayer", "Slayer", "mvp"));
		registerNewKitData("railer", new PermissionData("railer", "Railer", "vip"));
		registerNewKitData("protector", new PermissionData("protector", "Protector", "vip"));
		registerNewKitData("rusher", new CoinsData("rusher", "Rusher",3000));
	}

	@Override
	public String[] getKitNames() {
		return kitList;
	}
	
	
	
}
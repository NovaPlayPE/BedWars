package net.novaplay.bedwars.manager;

import java.util.HashMap;

import cn.nukkit.Server;
import cn.nukkit.item.Item;
import cn.nukkit.math.Vector3;
import net.novaplay.bedwars.BedWars;
import net.novaplay.bedwars.arena.Arena;
import net.novaplay.bedwars.arena.material.MaterialArena;
import net.novaplay.bedwars.arena.object.Bed;
import net.novaplay.bedwars.arena.object.MaterialSpawner;
import net.novaplay.bedwars.arena.object.Team;
import net.novaplay.bedwars.arena.object.TeamSettings;
import net.novaplay.bedwars.maps.ArenaData;
import net.novaplay.bedwars.maps.MapType;

public class MaterialBedWarsManager extends BedWarsManager {

	public MaterialBedWarsManager(BedWars pl) {
		super(pl);
	}
/*
	@Override
	public void registerArenas() {
		registerArena("4x4_1", MapType.FOUR_X_FOUR, new String[] {"Ender", "Odyssey"});
		registerArena("4x4_2", MapType.FOUR_X_FOUR, new String[] {"Ender", "Odyssey"});
		registerArena("4x4_3", MapType.FOUR_X_FOUR, new String[] {"Ender", "Odyssey"});
		registerArena("4x4_4", MapType.FOUR_X_FOUR, new String[] {"Ender", "Odyssey"});
		registerArena("4x4_5", MapType.FOUR_X_FOUR, new String[] {"Ender", "Odyssey"});
	}

	@Override
	public void registerMapsData() {
		ArenaData ender_bw4x4 = new ArenaData("Ender", 16) {{
			addTeam(new Team(TeamSettings.RED, new Vector3(64.5,62,124.5), 4) {{
				setTeamBed(new Bed(new Vector3(64,61,115), new Vector3(64,61,116)));
				addMaterialSpawner(new MaterialSpawner(new Vector3(54,61,125), Item.get(Item.BRICK)));
				addMaterialSpawner(new MaterialSpawner(new Vector3(98,61,124), Item.get(Item.IRON_INGOT)));
				invPos = 0;
				scoreboardPos = 8;
				}});
			addTeam(new Team(TeamSettings.BLUE, new Vector3(129.5,62,60.5), 4) {{
				setTeamBed(new Bed(new Vector3(137,61,60), new Vector3(138,61,60)));
				addMaterialSpawner(new MaterialSpawner(new Vector3(128,61,56), Item.get(Item.BRICK)));
				addMaterialSpawner(new MaterialSpawner(new Vector3(129,61,94), Item.get(Item.IRON_INGOT)));
				invPos = 1;
				scoreboardPos = 7;
				}});
			addTeam(new Team(TeamSettings.GREEN, new Vector3(131.5,62,191.5), 4) {{
				setTeamBed(new Bed(new Vector3(122,61,191), new Vector3(123,61,191)));
				addMaterialSpawner(new MaterialSpawner(new Vector3(132,61,201), Item.get(Item.BRICK)));
				addMaterialSpawner(new MaterialSpawner(new Vector3(131,61,151), Item.get(Item.IRON_INGOT)));
				invPos = 2;
				scoreboardPos = 6;
				}});
			addTeam(new Team(TeamSettings.YELLOW, new Vector3(195.5,62,126.5),4) {{
				setTeamBed(new Bed(new Vector3(195,61,134), new Vector3(195,61,135)));
				addMaterialSpawner(new MaterialSpawner(new Vector3(205,61,125), Item.get(Item.BRICK)));
				addMaterialSpawner(new MaterialSpawner(new Vector3(161,61,126), Item.get(Item.IRON_INGOT)));
				invPos = 3;
				scoreboardPos = 5;
				}});
			addMaterialSpawner(new MaterialSpawner(new Vector3(128,74,122), Item.get(Item.GOLD_INGOT)));
			addMaterialSpawner(new MaterialSpawner(new Vector3(128,69,128), Item.get(Item.GOLD_INGOT)));
			addMaterialSpawner(new MaterialSpawner(new Vector3(128,74,134), Item.get(Item.GOLD_INGOT)));
		}};
		
		ArenaData odyssey_bw4x4 = new ArenaData("Odyssey", 16) {{
			addTeam(new Team(TeamSettings.BLUE, new Vector3(75.5,75,128.5), 4) {{
				setTeamBed(new Bed(new Vector3(73,73,133), new Vector3(74,73,133)));
				addMaterialSpawner(new MaterialSpawner(new Vector3(78,73,128), Item.get(Item.BRICK)));
				addMaterialSpawner(new MaterialSpawner(new Vector3(84,71,139), Item.get(Item.IRON_INGOT)));
				invPos = 0;
				scoreboardPos = 8;
				}});
			addTeam(new Team(TeamSettings.RED, new Vector3(128.5,75,181.5), 4) {{
				setTeamBed(new Bed(new Vector3(133,73,182), new Vector3(133,73,183)));
				addMaterialSpawner(new MaterialSpawner(new Vector3(128,73,178), Item.get(Item.BRICK)));
				addMaterialSpawner(new MaterialSpawner(new Vector3(139,71,172), Item.get(Item.IRON_INGOT)));
				invPos = 1;
				scoreboardPos = 7;
				}});
			addTeam(new Team(TeamSettings.GREEN, new Vector3(181.5,75,128.5), 4) {{
				setTeamBed(new Bed(new Vector3(182,73,123), new Vector3(183,73,123)));
				addMaterialSpawner(new MaterialSpawner(new Vector3(178,73,128), Item.get(Item.BRICK)));
				addMaterialSpawner(new MaterialSpawner(new Vector3(172,71,117), Item.get(Item.IRON_INGOT)));
				invPos = 2;
				scoreboardPos = 6;
				}});
			addTeam(new Team(TeamSettings.YELLOW, new Vector3(128.5,75,75.5),4) {{
				setTeamBed(new Bed(new Vector3(123,73,73), new Vector3(123,73,74)));
				addMaterialSpawner(new MaterialSpawner(new Vector3(128,73,78), Item.get(Item.BRICK)));
				addMaterialSpawner(new MaterialSpawner(new Vector3(128,71,84), Item.get(Item.IRON_INGOT)));
				invPos = 3;
				scoreboardPos = 5;
				}});
			addMaterialSpawner(new MaterialSpawner(new Vector3(125,72,129), Item.get(Item.GOLD_INGOT)));
			addMaterialSpawner(new MaterialSpawner(new Vector3(124,72,130), Item.get(Item.GOLD_INGOT)));
			addMaterialSpawner(new MaterialSpawner(new Vector3(131,72,124), Item.get(Item.GOLD_INGOT)));
			addMaterialSpawner(new MaterialSpawner(new Vector3(130,72,123), Item.get(Item.GOLD_INGOT)));
		}};
		
		this.maps.put(MapType.FOUR_X_FOUR, new HashMap<String, ArenaData>(){{
			put("Ender", ender_bw4x4);
			put("Odyssey", odyssey_bw4x4);
		}});

	}

	@Override
	public void registerArena(String id, MapType mode, String[] maps) {
		arenas.add(new MaterialArena(this,id,mode,maps));
	}
*/

	@Override
	public Arena generateNewArena(MapType mode) {
		MaterialArena arena = new MaterialArena(this, arenasPlayed, mode, getRandomMaps(mode));
		arenasPlayed++;
		getArenas().add(arena);
		return arena;
	}
	
}

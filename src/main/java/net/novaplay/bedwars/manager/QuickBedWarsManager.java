package net.novaplay.bedwars.manager;

import java.util.HashMap;

import cn.nukkit.item.Item;
import cn.nukkit.math.Vector3;
import net.novaplay.bedwars.BedWars;
import net.novaplay.bedwars.arena.Arena;
import net.novaplay.bedwars.arena.object.Bed;
import net.novaplay.bedwars.arena.object.MaterialSpawner;
import net.novaplay.bedwars.arena.object.Team;
import net.novaplay.bedwars.arena.object.TeamSettings;
import net.novaplay.bedwars.arena.quick.QuickArena;
import net.novaplay.bedwars.maps.ArenaData;
import net.novaplay.bedwars.maps.MapType;

public class QuickBedWarsManager extends BedWarsManager {

	public QuickBedWarsManager(BedWars pl) {
		super(pl);
		// TODO Auto-generated constructor stub
	}
/*
	@Override
	public void registerArenas() {
		registerArena("4x4_1", MapType.FOUR_X_FOUR, new String[] {"Ballons","Taiga"});
		registerArena("4x4_2", MapType.FOUR_X_FOUR, new String[] {"Ballons","Taiga"});
		registerArena("4x4_3", MapType.FOUR_X_FOUR, new String[] {"Ballons","Taiga"});
		registerArena("4x4_4", MapType.FOUR_X_FOUR, new String[] {"Ballons","Taiga"});
		registerArena("4x4_5", MapType.FOUR_X_FOUR, new String[] {"Ballons","Taiga"});
	}

	@Override
	public void registerMapsData() {
		ArenaData ballons_bw4x4 = new ArenaData("Ballons",16) {
			{
				addTeam(new Team(TeamSettings.RED, new Vector3(78.5,112,74.5), 4) {{
					setTeamBed(new Bed(new Vector3(73,112,71), new Vector3(73,112,72)));
					addMaterialSpawner(new MaterialSpawner(new Vector3(77,112,179), Item.get(Item.BRICK)));
					addMaterialSpawner(new MaterialSpawner(new Vector3(95,106,103), Item.get(Item.IRON_INGOT)));
					invPos = 0;
					scoreboardPos = 7;
					}});
				addTeam(new Team(TeamSettings.BLUE, new Vector3(182.5,112,78.5), 4) {{
					setTeamBed(new Bed(new Vector3(184,112,73), new Vector3(185,112,73)));
					addMaterialSpawner(new MaterialSpawner(new Vector3(179,112,77), Item.get(Item.BRICK)));
					addMaterialSpawner(new MaterialSpawner(new Vector3(153,106,93), Item.get(Item.IRON_INGOT)));
					invPos = 1;
					scoreboardPos = 6;
					}});
				addTeam(new Team(TeamSettings.GREEN, new Vector3(178.5,112,182.5), 4) {{
					setTeamBed(new Bed(new Vector3(183,112,184), new Vector3(183,112,185)));
					addMaterialSpawner(new MaterialSpawner(new Vector3(179,112,179), Item.get(Item.BRICK)));
					addMaterialSpawner(new MaterialSpawner(new Vector3(161,106,153), Item.get(Item.IRON_INGOT)));
					invPos = 2;
					scoreboardPos = 5;
					}});
				addTeam(new Team(TeamSettings.YELLOW, new Vector3(73.5,112,178.5),4) {{
					setTeamBed(new Bed(new Vector3(70,112,183), new Vector3(71,112,183)));
					addMaterialSpawner(new MaterialSpawner(new Vector3(76,112,179), Item.get(Item.BRICK)));
					addMaterialSpawner(new MaterialSpawner(new Vector3(102,106,161), Item.get(Item.IRON_INGOT)));
					invPos = 3;
					scoreboardPos = 4;
					}});
				addMaterialSpawner(new MaterialSpawner(new Vector3(109,108,128), Item.get(Item.GOLD_INGOT)));
				addMaterialSpawner(new MaterialSpawner(new Vector3(128,108,109), Item.get(Item.GOLD_INGOT)));
				addMaterialSpawner(new MaterialSpawner(new Vector3(147,108,128), Item.get(Item.GOLD_INGOT)));
				addMaterialSpawner(new MaterialSpawner(new Vector3(128,108,147), Item.get(Item.GOLD_INGOT)));
				addMaterialSpawner(new MaterialSpawner(new Vector3(128,107,128), Item.get(Item.CLOCK)));
			}
		};
		
		ArenaData taiga_bw4x4 = new ArenaData("Taiga",16) {
			{
				addTeam(new Team(TeamSettings.RED, new Vector3(182.5,112,129.5), 4) {{
					setTeamBed(new Bed(new Vector3(189,111,132), new Vector3(189,111,133)));
					addMaterialSpawner(new MaterialSpawner(new Vector3(181,111,125), Item.get(Item.BRICK)));
					addMaterialSpawner(new MaterialSpawner(new Vector3(109,110,124), Item.get(Item.IRON_INGOT)));
					invPos = 0;
					scoreboardPos = 7;
					}});
				addTeam(new Team(TeamSettings.BLUE, new Vector3(128.5,112,72.5), 4) {{
					setTeamBed(new Bed(new Vector3(132,111,67), new Vector3(133,111,67)));
					addMaterialSpawner(new MaterialSpawner(new Vector3(125,111,75), Item.get(Item.BRICK)));
					addMaterialSpawner(new MaterialSpawner(new Vector3(124,110,66), Item.get(Item.IRON_INGOT)));
					invPos = 1;
					scoreboardPos = 6;
					}});
				addTeam(new Team(TeamSettings.GREEN, new Vector3(127.5,112,182.5), 4) {{
					setTeamBed(new Bed(new Vector3(123,111,189), new Vector3(124,111,189)));
					addMaterialSpawner(new MaterialSpawner(new Vector3(131,111,181), Item.get(Item.BRICK)));
					addMaterialSpawner(new MaterialSpawner(new Vector3(132,110,190), Item.get(Item.IRON_INGOT)));
					invPos = 2;
					scoreboardPos = 5;
					}});
				addTeam(new Team(TeamSettings.YELLOW, new Vector3(74.5,112,127.5),4) {{
					setTeamBed(new Bed(new Vector3(67,111,123), new Vector3(67,111,124)));
					addMaterialSpawner(new MaterialSpawner(new Vector3(75,111,131), Item.get(Item.BRICK)));
					addMaterialSpawner(new MaterialSpawner(new Vector3(66,110,132), Item.get(Item.IRON_INGOT)));
					invPos = 3;
					scoreboardPos = 4;
					}});
				addMaterialSpawner(new MaterialSpawner(new Vector3(123,111,132), Item.get(Item.GOLD_INGOT)));
				addMaterialSpawner(new MaterialSpawner(new Vector3(123,111,124), Item.get(Item.GOLD_INGOT)));
				addMaterialSpawner(new MaterialSpawner(new Vector3(132,111,132), Item.get(Item.GOLD_INGOT)));
				addMaterialSpawner(new MaterialSpawner(new Vector3(132,111,124), Item.get(Item.GOLD_INGOT)));
				addMaterialSpawner(new MaterialSpawner(new Vector3(128,114,128), Item.get(Item.CLOCK)));
			}
		};
		
		this.maps.put(MapType.FOUR_X_FOUR, new HashMap<String, ArenaData>(){{
			put("Ballons", ballons_bw4x4);
			put("Taiga", taiga_bw4x4);
		}});
		
	}

	@Override
	public void registerArena(String id, MapType mode, String[] maps) {
		this.arenas.add(new QuickArena(this, id, mode, maps));
	}
	*/

	@Override
	public Arena generateNewArena(MapType mode) {
		QuickArena arena = new QuickArena(this, arenasPlayed, mode, getRandomMaps(mode));
		arenasPlayed++;
		getArenas().add(arena);
		return arena;
	}

}

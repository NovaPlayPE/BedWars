package net.novaplay.bedwars.manager;

import java.util.HashMap;

import cn.nukkit.Server;
import cn.nukkit.item.Item;
import cn.nukkit.math.Vector3;
import net.novaplay.bedwars.BedWars;
import net.novaplay.bedwars.arena.Arena;
import net.novaplay.bedwars.arena.classic.ClassicArena;
import net.novaplay.bedwars.arena.object.Bed;
import net.novaplay.bedwars.arena.object.MaterialSpawner;
import net.novaplay.bedwars.arena.object.Team;
import net.novaplay.bedwars.arena.object.TeamSettings;
import net.novaplay.bedwars.maps.ArenaData;
import net.novaplay.bedwars.maps.MapType;

public class ClassicBedWarsManager extends BedWarsManager{

	public BedWars plugin;
	
	public ClassicBedWarsManager(BedWars pl) {
		super(pl);
	}

	@Override
	public void registerArenas() {
		registerArena("4x4_1", MapType.FOUR_X_FOUR, new String[] {"AirShip", "Temple", "IceLand"});
		registerArena("4x4_2", MapType.FOUR_X_FOUR, new String[] {"AirShip", "Temple", "IceLand"});
		registerArena("4x4_3", MapType.FOUR_X_FOUR, new String[] {"AirShip", "Temple", "IceLand"});
		registerArena("4x4_4", MapType.FOUR_X_FOUR, new String[] {"AirShip", "Temple", "IceLand"});
		registerArena("4x4_5", MapType.FOUR_X_FOUR, new String[] {"AirShip", "Temple", "IceLand"});
	}

	@Override
	public void registerMapsData() {
		ArenaData temple_bw4x4 = new ArenaData("Temple",16) {
			{
				addTeam(TeamSettings.RED,new Team(TeamSettings.RED, new Vector3(72.5,77,127.5), 4) {{
					setTeamBed(new Bed(new Vector3(59,81,127), new Vector3(58,81,127)));
					addMaterialSpawner(new MaterialSpawner(new Vector3(66,77,126), Item.get(Item.BRICK)));
					addMaterialSpawner(new MaterialSpawner(new Vector3(97,77,131), Item.get(Item.IRON_INGOT)));
					invPos = 0;
					scoreboardPos = 7;
					}});
				addTeam(TeamSettings.BLUE,new Team(TeamSettings.BLUE, new Vector3(128.5,77,186.5), 4) {{
					setTeamBed(new Bed(new Vector3(129,81,197), new Vector3(129,81,198)));
					addMaterialSpawner(new MaterialSpawner(new Vector3(128,77,190), Item.get(Item.BRICK)));
					addMaterialSpawner(new MaterialSpawner(new Vector3(133,77,159), Item.get(Item.IRON_INGOT)));
					invPos = 1;
					scoreboardPos = 6;
					}});
				addTeam(TeamSettings.GREEN,new Team(TeamSettings.GREEN, new Vector3(186.5,77,127.5), 4) {{
					setTeamBed(new Bed(new Vector3(199,81,127), new Vector3(200,81,127)));
					addMaterialSpawner(new MaterialSpawner(new Vector3(192,77,128), Item.get(Item.BRICK)));
					addMaterialSpawner(new MaterialSpawner(new Vector3(129,77,95), Item.get(Item.IRON_INGOT)));
					invPos = 2;
					scoreboardPos = 5;
					}});
				addTeam(TeamSettings.YELLOW, new Team(TeamSettings.YELLOW, new Vector3(129.5,76,70.5),4) {{
					setTeamBed(new Bed(new Vector3(129,81,57), new Vector3(129,81,56)));
					addMaterialSpawner(new MaterialSpawner(new Vector3(130,77,64), Item.get(Item.BRICK)));
					addMaterialSpawner(new MaterialSpawner(new Vector3(159,77,27), Item.get(Item.IRON_INGOT)));
					invPos = 3;
					scoreboardPos = 4;
					}});
				addMaterialSpawner(new MaterialSpawner(new Vector3(134,77,127), Item.get(Item.GOLD_INGOT)));
				addMaterialSpawner(new MaterialSpawner(new Vector3(128,77,122), Item.get(Item.GOLD_INGOT)));
				addMaterialSpawner(new MaterialSpawner(new Vector3(124,77,127), Item.get(Item.GOLD_INGOT)));
				addMaterialSpawner(new MaterialSpawner(new Vector3(130,77,132), Item.get(Item.GOLD_INGOT)));
			}
		};
		ArenaData airship_bw4x4 = new ArenaData("AirShip",16) {
			{
				addTeam(TeamSettings.RED, new Team(TeamSettings.RED, new Vector3(129.5,80,198.5), 4) {{
					setTeamBed(new Bed(new Vector3(129,69,199), new Vector3(129,69,200)));
					addMaterialSpawner(new MaterialSpawner(new Vector3(129,68,192), Item.get(Item.BRICK)));
					addMaterialSpawner(new MaterialSpawner(new Vector3(129,71,160), Item.get(Item.IRON_INGOT)));
					invPos = 0;
					scoreboardPos = 7;}});
				addTeam(TeamSettings.BLUE, new Team(TeamSettings.BLUE, new Vector3(58.5,80,127.5), 4) {{
					setTeamBed(new Bed(new Vector3(56,69,127), new Vector3(57,69,127)));
					addMaterialSpawner(new MaterialSpawner(new Vector3(64,68,127), Item.get(Item.BRICK)));
					addMaterialSpawner(new MaterialSpawner(new Vector3(96,71,127), Item.get(Item.IRON_INGOT)));
					invPos = 1;
					scoreboardPos = 6;}});
				addTeam(TeamSettings.GREEN, new Team(TeamSettings.GREEN, new Vector3(129.5,80,57.5), 4) {{
					setTeamBed(new Bed(new Vector3(129,69,55), new Vector3(129,69,56)));
					addMaterialSpawner(new MaterialSpawner(new Vector3(129,68,63), Item.get(Item.BRICK)));
					addMaterialSpawner(new MaterialSpawner(new Vector3(129,71,95), Item.get(Item.IRON_INGOT)));
					invPos = 2;
					scoreboardPos = 5;}});
				addTeam(TeamSettings.YELLOW, new Team(TeamSettings.YELLOW, new Vector3(197.5,80,127.5), 4) {{
					setTeamBed(new Bed(new Vector3(199,69,127), new Vector3(198,69,127)));
					addMaterialSpawner(new MaterialSpawner(new Vector3(191,68,127), Item.get(Item.BRICK)));
					addMaterialSpawner(new MaterialSpawner(new Vector3(159,71,27), Item.get(Item.IRON_INGOT)));
					invPos = 3;
					scoreboardPos = 4;}});
				addMaterialSpawner(new MaterialSpawner(new Vector3(121,71,128), Item.get(Item.GOLD_INGOT)));
				addMaterialSpawner(new MaterialSpawner(new Vector3(128,71,132), Item.get(Item.GOLD_INGOT)));
				addMaterialSpawner(new MaterialSpawner(new Vector3(134,71,127), Item.get(Item.GOLD_INGOT)));
				addMaterialSpawner(new MaterialSpawner(new Vector3(130,71,123), Item.get(Item.GOLD_INGOT)));
				
			}
		};
		ArenaData iceland_bw4x4 = new ArenaData("IceLand",16) {{
				addTeam(TeamSettings.GREEN, new Team(TeamSettings.GREEN, new Vector3(128.5,64,37.5),4) {{
					setTeamBed(new Bed(new Vector3(128,64,33), new Vector3(128,64,32)));
					addMaterialSpawner(new MaterialSpawner(new Vector3(128,64,42), Item.get(Item.BRICK)));
					addMaterialSpawner(new MaterialSpawner(new Vector3(136,64,42), Item.get(Item.BRICK)));
					addMaterialSpawner(new MaterialSpawner(new Vector3(128,65,88), Item.get(Item.IRON_INGOT)));
					invPos = 0;
					scoreboardPos = 7;
				}});
				addTeam(TeamSettings.RED, new Team(TeamSettings.RED, new Vector3(218.5,64,128.5),4) {{
					setTeamBed(new Bed(new Vector3(221,64,128), new Vector3(222,64,128)));
					addMaterialSpawner(new MaterialSpawner(new Vector3(213,64,120), Item.get(Item.BRICK)));
					addMaterialSpawner(new MaterialSpawner(new Vector3(213,64,136), Item.get(Item.BRICK)));
					addMaterialSpawner(new MaterialSpawner(new Vector3(168,65,128), Item.get(Item.IRON_INGOT)));
					invPos = 1;
					scoreboardPos = 6;
				}});
				addTeam(TeamSettings.YELLOW, new Team(TeamSettings.YELLOW, new Vector3(128.5,64,219.5),4) {{
					setTeamBed(new Bed(new Vector3(128,64,222), new Vector3(128,64,223)));
					addMaterialSpawner(new MaterialSpawner(new Vector3(136,64,214), Item.get(Item.BRICK)));
					addMaterialSpawner(new MaterialSpawner(new Vector3(120,64,214), Item.get(Item.BRICK)));
					addMaterialSpawner(new MaterialSpawner(new Vector3(128,65,88), Item.get(Item.IRON_INGOT)));
					invPos = 2;
					scoreboardPos = 5;
				}});
				addTeam(TeamSettings.BLUE, new Team(TeamSettings.BLUE, new Vector3(36.5,64,128.5),4) {{
					setTeamBed(new Bed(new Vector3(32,64,128), new Vector3(33,64,128)));
					addMaterialSpawner(new MaterialSpawner(new Vector3(41,64,136), Item.get(Item.BRICK)));
					addMaterialSpawner(new MaterialSpawner(new Vector3(41,64,120), Item.get(Item.BRICK)));
					addMaterialSpawner(new MaterialSpawner(new Vector3(88,65,128), Item.get(Item.IRON_INGOT)));
					invPos = 3;
					scoreboardPos = 4;
				}});
				addMaterialSpawner(new MaterialSpawner(new Vector3(128,65,136), Item.get(Item.GOLD_INGOT)));
				addMaterialSpawner(new MaterialSpawner(new Vector3(126,65,128), Item.get(Item.GOLD_INGOT)));
				addMaterialSpawner(new MaterialSpawner(new Vector3(128,65,126), Item.get(Item.GOLD_INGOT)));
				addMaterialSpawner(new MaterialSpawner(new Vector3(130,65,128), Item.get(Item.GOLD_INGOT)));
		}};
		
		
		
		
		this.maps.put(MapType.FOUR_X_FOUR, new HashMap<String, ArenaData>(){{
			put("Temple", temple_bw4x4);
			put("AirShip", airship_bw4x4);
			put("IceLand", iceland_bw4x4);
		}});
		
	}
	
	public void registerArena(String id, MapType mode, String[] maps) {
		arenas.add(new ClassicArena(this,id,mode, maps));
	}

}

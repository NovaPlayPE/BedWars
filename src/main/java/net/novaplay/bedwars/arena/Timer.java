package net.novaplay.bedwars.arena;

import java.util.ArrayList;
import java.util.HashMap;

import cn.nukkit.Player;
import cn.nukkit.Server;
import cn.nukkit.entity.Attribute;
import cn.nukkit.item.Item;
import cn.nukkit.level.GameRule;
import cn.nukkit.level.Position;
import cn.nukkit.level.Sound;
import cn.nukkit.math.Vector3;
import cn.nukkit.scheduler.Task;
import cn.nukkit.utils.TextFormat;
import net.novaplay.api.minigames.arena.ArenaTimer;
import net.novaplay.api.minigames.arena.IArena;
import net.novaplay.api.utils.ActivableItem;
import net.novaplay.api.utils.SkinUtils;
import net.novaplay.api.utils.Utils;
import net.novaplay.bedwars.BWPlayer;
import net.novaplay.bedwars.BWType;
import net.novaplay.bedwars.BedWars;
import net.novaplay.bedwars.arena.object.BWTeam;
import net.novaplay.bedwars.arena.object.MaterialSpawner;
import net.novaplay.core.NovaCore;
import net.novaplay.core.entity.NPC;
import net.novaplay.core.entity.NPC.NPCClick;
import net.novaplay.core.lang.Lang;
import net.novaplay.core.player.NPlayer;
import ru.ragnok123.menuAPI.form.impl.SimpleFormMenu;
import ru.ragnok123.menuAPI.form.impl.elements.Button;
import ru.ragnok123.menuAPI.form.impl.response.ButtonResponse;

public class Timer extends ArenaTimer<Arena>{

	public Timer(Arena arena) {
		super(arena);
	}

	public Arena getArena() {
		return this.arena;
	}
	
	public int drop = 0;
	public String getTeammates(Player p) {
		String list = "";
		try {
			if(this.arena.game(p)) {
				for(Player pla : getArena().getTeam(p).players.values()) {
					if(!pla.getName().equals(p.getName())) {
						list += "|";
						list += pla.getName();
					}
				}
			}
		} catch(NullPointerException e) {
			
		}
		return list;
	}
	
	public void sendBossBar(HashMap<String, Player> map) {
		if(this.arena.players.size() > 0) {
			for(Player player : map.values()) {
				switch(this.arena.PHASE) {
				case Arena.WAITING_FOR_PLAYERS:
					try {
						String players = String.valueOf(this.arena.players.size());
						String maxPlayers = String.valueOf(this.arena.maxPlayers);
						String waitBar = Lang.send(player, new String[] {
								"&fArena: &b"+String.valueOf(this.arena.getId()) +" &7| &cWAITING",
								"&fАрена: &b"+String.valueOf(this.arena.getId())+" &7| &cОЖИДАНИЕ"
						});
						this.arena.bossBar.setText(player,waitBar);
					}catch(NullPointerException e) {}
					break;
				case Arena.COUNTDOWN:
					try {
						String players = String.valueOf(this.arena.players.size());
						String maxPlayers = String.valueOf(this.arena.maxPlayers);
						String time = Utils.getTime(this.arena.time);
						String countBar = Lang.send(player, new String[] {
								"&fArena: &bbw-"+String.valueOf(this.arena.getId()) +" &7| &fTime: &b"+time,
								"&fАрена: &bbw-"+String.valueOf(this.arena.getId())+" &7| &fВремя: &b"+time
						});
						if(this.arena.time > 30) {
							this.arena.bossBar.setText(countBar);	
						}
						if(this.arena.time >= 0 && this.arena.time <= 30) {
							String teammatesBar = Lang.send(player, new String[] {
									"&bTeammates: "+getTeammates(player),
									"&bТиммейты: "+getTeammates(player)
							});
							this.arena.bossBar.setText(player,countBar,teammatesBar);
						}
					}catch(NullPointerException e) {}
					break;
				case Arena.GAME:
					try {
						String team = this.arena.getTeam(player).getColor() + this.arena.getTeam(player).getName();
						String players = String.valueOf(this.arena.players.size());
						String maxPlayers = String.valueOf(this.arena.maxPlayers);
						String time = Utils.getTime(this.arena.time);
						String gameBar = Lang.send(player, new String[] {
								"&fArena: &bbw-"+String.valueOf(this.arena.getId()) +" &7| &fTime: &b"+time,
								"&fArena: &bbw-"+String.valueOf(this.arena.getId()) +" &7| &fTime: &b"+time
						});
						String teammatesBar = Lang.send(player, new String[] {
								"&bTeammates: "+getTeammates(player),
								"&bТиммейты: "+getTeammates(player)
						});
						this.arena.bossBar.setText(player,gameBar,teammatesBar);	
					}catch(NullPointerException e) {}
					break;
				case Arena.END:
					try {
						String restartBar = Lang.send(player, new String[] {
							"&aRestart in " + String.valueOf(this.arena.time),
							"&aПерезагрузка через" + String.valueOf(this.arena.time)
						});
						this.arena.bossBar.setText(player,restartBar);
					} catch(NullPointerException e) {}
					break;
				}
			}
		}
	}
	
	public void checkAlive() {
		for(Player p : this.arena.players.values()) {
			ArrayList<BWTeam> live = this.arena.getAliveTeams();
			if(live.size() == 1) {
				for(BWTeam team : live) {
					team.players.forEach((s,komanda) -> {
						BWPlayer pl = BedWars.getPlayer(komanda.getName());
						NPlayer d = pl.getBaseData();
						d.addExperience(100);
						d.addMoney(100);
						pl.addExp(1);
						pl.addWins(1);
						pl.killsPerRound = 0;
					});
					BWPlayer dat = BedWars.getPlayer(p.getName());
					dat.getBaseData().addExperience(20);
					dat.getBaseData().addMoney(20);
					HashMap<String,Player> la = new HashMap<String,Player>(team.players);
					p.sendMessage(Lang.send(p, new String[] {
						BedWars.get().getPrefix("a") + "Team " + team.getColor() + team.getName() + " &awon the game",
						BedWars.get().getPrefix("a") + "Победила комманда " + team.getColor() + team.getName()
					}));
					String winReward = live.get(0).players.containsKey(p.getName()) ? Lang.send(p, new String[] {
							"&aWin:\n&e- &b100 &aexp\n&e- &b100&e•",
							"&aПобеда:\n&e- &b100 &aexp\n&e- &b100&e•"
					}) : "";
					SimpleFormMenu reward = new SimpleFormMenu(Lang.send(p, new String[] {"&aREWARD", "&aНАГРАДА"}),
							Lang.send(p, new String[] {
									"&aParcitipation:\n&e- &b20 &aexp\n&e- &b20&e•\n" + winReward,
									"&aУчастие в игре:\n&e- &b20 &aexp\n&e- &b20&e•\n" + winReward
							}));
					reward.show(p);
					this.arena.PHASE = Arena.END;
					this.arena.time = 15;
				}
				this.arena.spectators.forEach((s,pla) -> {
					BWPlayer dat = BedWars.getPlayer(pla.getName());
					dat.getBaseData().addExperience(20);
					dat.getBaseData().addMoney(20);
					SimpleFormMenu reward = new SimpleFormMenu(Lang.send(p, new String[] {"&aREWARD", "&aНАГРАДА"}),
							Lang.send(pla, new String[] {
									"&aParcitipation:\n&e- &b20 &aexp\n&e- &b20&e•",
									"&aУчастие в игре:\n&e- &b20 &aexp\n&e- &b20&e•"
							}));
					reward.show(pla);
				});
			}
		}
	}

	@Override
	public void tickCountdown(int second) {
		if(arena.players.size() == arena.getMaxPlayers()) {
			arena.time = 31;
		}
		
		Arena arena = (Arena)getArena();
		for(Player p : arena.players.values()) {
			p.sendPopup(Lang.send(p, new String[] {
					"&aGame starts in &c"+String.valueOf(second),
					"&aИгра начинается через &c"+String.valueOf(second)
			}));
			p.setExperience(0, second);
		}
		sendBossBar(this.arena.players);
		
		switch(second) {
		case 0:
			for(Player p : arena.players.values()) {
				if(arena.getTeam(p) == null) {
					arena.leave(p,"lobby");
				}
				this.arena.getTeams().forEach(v -> {
					if(v.players.size() == 0) {
						v.getTeamBed().destroyBed();
					}
				});
				arena.gameScoreboard(p);
				Vector3 v = arena.getTeam(p).getTeamSpawn();
				p.teleport(new Position(v.x,v.y,v.z,arena.level));
				arena.level.setTime(6000);
				arena.level.checkTime();
				arena.level.stopTime();
				arena.level.checkTime();
				arena.level.getGameRules().setGameRule(GameRule.DO_DAYLIGHT_CYCLE, false);
				arena.level.getGameRules().setGameRule(GameRule.DO_WEATHER_CYCLE, false);
				p.getInventory().clearAll();
				arena.spawn(p,true);
				BedWars.getPlayer(p.getName()).addGames(1);
				p.sendTitle(Lang.send(p, new String[] {
						"&aGAME STARTED",
						"&aИГРА НАЧАЛАСЬ"
				}), Lang.send(p, new String[] {
						"&7> Good luck",
						"&7> Удачи"
				}));
				int i = 0;
				for(Vector3 pos : ((Arena)arena).getData().villagers) {
					i++;
					NPC npc = new NPC();
					npc.setNpcId("villager");
					npc.setClickMethod(NPCClick.RIGHT);
					npc.setSize(1);
					npc.setPosition(new Position(pos.x+0.5,pos.y+1,pos.z+0.5,arena.level));
					npc.getNameManager().putLine(TextFormat.YELLOW + "RIGHT CLICK TO OPEN");
					npc.getNameManager().putLine("");
					npc.getNameManager().putLine(TextFormat.BOLD + "" + TextFormat.AQUA + "VILLAGER");
					npc.setSkin(SkinUtils.from(NovaCore.SKINS_FOLDER, "villagerNPC.png"));
					npc.spawn(p);
				}
			}

			break;
		case 1:
			for(Player p : arena.players.values()) {
				p.sendTitle("§a1");
				p.getLevel().addSound(p, Sound.NOTE_HARP);
			}
			break;
		case 2:
			for(Player p : arena.players.values()) {
				p.sendTitle("§e2");
				p.getLevel().addSound(p, Sound.NOTE_HARP);
			}
			break;
		case 3:
			for(Player p : arena.players.values()) {
				p.sendTitle("§63");
				p.getLevel().addSound(p, Sound.NOTE_HARP);
			}
			break;
		case 4:
			for(Player p : arena.players.values()) {
				p.sendTitle("§c4");
				p.getLevel().addSound(p, Sound.NOTE_HARP);
			}
			break;
		case 5:
			for(Player p : arena.players.values()) {
				p.sendTitle("§45");
				p.getLevel().addSound(p, Sound.NOTE_HARP);
				if(arena.getTeam(p) == null) {
					BWTeam team = arena.getSmallestTeam();
					//System.out.println(team.getName());
					arena.selectTeam(p, team);
				}
			}
			arena.level = Server.getInstance().getLevelByName(arena.map + "_" + arena.getId());
			break;
		case 30:
			arena.selectLevel();
			for(Player p : arena.players.values()) {
				p.getInventory().setItem(0, arena.TEAM_ITEM);
				if(p.hasPermission("novaplay.mvp")) {
				}
				p.sendMessage(Lang.send(p, new String[] {
						BedWars.get().getPrefix("a") + "Selected map &e"+arena.map,
						BedWars.get().getPrefix("a") + "Выбрана карта &e"+arena.map
				}));
			}
			break;
		}
	}

	@Override
	public void tickGame(int second) {
		if(((BWParams)this.arena.getParameters()).getBwType() == BWType.QUICK) {
			this.arena.getTeams().forEach(teams -> {
				if(teams.getTeamBed().time > 0) {
					teams.getTeamBed().time--;
				} else if(teams.getTeamBed().time == 0) {
					teams.getTeamBed().destroyBed();
				}
			});
		}
		checkAlive();
		sendBossBar(this.arena.players);
		sendBossBar(this.arena.spectators);
		switch(second) {
		case 1:
		case 2:
		case 3:
		case 4:
		case 5:
		case 30:
		case 60:
		case 120:
		case 180:
		case 240:
		case 300:
			try {
				for(Player p : this.arena.players.values()) {
					p.sendMessage(Lang.send(p, new String[] {
							BedWars.get().getPrefix("a")+"Game ends in &b"+Utils.getTime(second),
							BedWars.get().getPrefix("a")+"Игра закончится через &b"+Utils.getTime(second)
					}));
				}
				} catch(NullPointerException e) {}
			break;
			
		case 0:
			try {
				for(Player p : this.arena.players.values()) {
					ArrayList<BWTeam> live = this.arena.getAliveTeams();
					if(live.size() > 1) {
						for(BWTeam team : live) {
							BWPlayer dat = BedWars.getPlayer(p.getName());
							dat.getBaseData().addExperience(20);
							dat.getBaseData().addMoney(20);
							p.sendMessage(Lang.send(p, new String[] {
									BedWars.get().getPrefix("a") + "Noone won the game",
									BedWars.get().getPrefix("a") + "Никто не победил в этой игре"
							}));
							SimpleFormMenu reward = new SimpleFormMenu(Lang.send(p, new String[] {"&aREWARD", "&aНАГРАДА"}),
									Lang.send(p, new String[] {
											"&aParcitipation:\n&e- &b20 &aexp\n&e- &b20&e•",
											"&aУчастие в игре:\n&e- &b20 &aexp\n&e- &b20&e•"
									}));
							reward.show(p);
						}
						this.arena.spectators.forEach((s,pla) -> {
							BWPlayer dat = BedWars.getPlayer(pla.getName());
							dat.getBaseData().addExperience(20);
							dat.getBaseData().addMoney(20);
							SimpleFormMenu reward = new SimpleFormMenu(Lang.send(p, new String[] {"&aREWARD", "&aНАГРАДА"}),
									Lang.send(pla, new String[] {
											"&aParcitipation:\n&e- &b20 &aexp\n&e- &b20&e•",
											"&aУчастие в игре:\n&e- &b20 &aexp\n&e- &b20&e•"
									}));
							reward.show(pla);
						});
					}
				}
			} catch(NullPointerException e) {}
			break;
		}
	}

	@Override
	public int getGameTime() {
		return 60*30;
	}
	
	public int getWaitTime() {
		return 90;
	}

	@Override
	public void tickEnd(int second) {
		if(second == 0) {
			this.arena.destroyArena();
		}
		sendBossBar(this.arena.players);
		sendBossBar(this.arena.spectators);
	}

}
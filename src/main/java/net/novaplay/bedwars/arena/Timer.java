package net.novaplay.bedwars.arena;

import java.util.ArrayList;
import java.util.HashMap;

import cn.nukkit.Player;
import cn.nukkit.Server;
import cn.nukkit.entity.Attribute;
import cn.nukkit.item.Item;
import cn.nukkit.level.Position;
import cn.nukkit.level.Sound;
import cn.nukkit.math.Vector3;
import cn.nukkit.scheduler.Task;
import net.novaplay.bedwars.BWPlayer;
import net.novaplay.bedwars.BWType;
import net.novaplay.bedwars.BedWars;
import net.novaplay.bedwars.arena.object.Team;
import net.novaplay.bedwars.arena.quick.QuickArena;
import net.novaplay.core.lang.Lang;
import net.novaplay.core.player.NPlayer;
import net.novaplay.core.utils.ActivableItem;
import ru.ragnok123.menuAPI.form.impl.SimpleFormMenu;
import ru.ragnok123.menuAPI.form.impl.elements.Button;
import ru.ragnok123.menuAPI.form.impl.response.ButtonResponse;

public class Timer extends Task{
	public Arena arena;
	public int drop = 0;
	
	public Timer(Arena a) {
		arena = a;
	}
	public int totalTime = 60*30;
	
	@Override
	public void onRun(int currentTick) {
		this.gameTimer();
	}
	
	public void gameTimer() {
		this.sendBossBar();
		if(this.arena.PHASE == 0) {
			if(this.arena.players.size() >= 2) {
				this.arena.PHASE = 1;
				this.arena.time = 60;
			}
		}
		if(this.arena.PHASE == 1) {
			this.arena.time--;
			if(this.arena.players.size() < 2) {
				this.arena.PHASE = 0;
				this.arena.time = 0;
			} else {
				switch(this.arena.time) {
				case 0:
					this.arena.PHASE = 2;
					this.arena.time = 1;
					for(Player p : this.arena.players.values()) {
						if(this.arena.getTeam(p) == null) {
							this.arena.leave(p,"lobby");
							return;
						}
						Vector3 v = this.arena.getTeam(p).getTeamSpawn();
						p.teleport(new Position(v.x,v.y,v.z,this.arena.level));
						this.arena.level.setTime(6000);
						this.arena.level.checkTime();
						this.arena.level.stopTime();
						this.arena.level.checkTime();
						p.getInventory().clearAll();
						BedWars.getPlayer(p.getName()).addGames(1);
						p.sendTitle(Lang.send(p, new String[] {
								"&aGAME STARTED",
								"&aИГРА НАЧАЛАСЬ"
						}), Lang.send(p, new String[] {
								"&7> Good luck",
								"&7> Удачи"
						}));
						if(BedWars.getPlayer(p.getName()).getGameData().hasKit()) {
							BedWars.getPlayer(p.getName()).getGameData().getKit().giveKit(p);
							p.sendMessage(Lang.send(p, new String[] {
									BedWars.getPrefix("a") + "Given kit &b"+ BedWars.getPlayer(p.getName()).getGameData().getKit().getName(),
									BedWars.getPrefix("a") + "Выдан класс &b"+ BedWars.getPlayer(p.getName()).getGameData().getKit().getName()
							}));
						}
					}
					break;
				case 1:
					for(Player p : this.arena.players.values()) {
						p.sendPopup(Lang.send(p, new String[] {
								"&aGame starts in &c"+String.valueOf(this.arena.time),
								"&aИгра начинается через &c"+String.valueOf(this.arena.time)
						}));
						p.sendTitle("§a1");
						p.getLevel().addSound(p, Sound.NOTE_HARP);
					}
					break;
				case 2:
					for(Player p : this.arena.players.values()) {
						p.sendPopup(Lang.send(p, new String[] {
								"&aGame starts in &c"+String.valueOf(this.arena.time),
								"&aИгра начинается через &c"+String.valueOf(this.arena.time)
						}));
						p.sendTitle("§e2");
						p.getLevel().addSound(p, Sound.NOTE_HARP);
					}
					break;
				case 3:
					for(Player p : this.arena.players.values()) {
						p.sendPopup(Lang.send(p, new String[] {
								"&aGame starts in &c"+String.valueOf(this.arena.time),
								"&aИгра начинается через &c"+String.valueOf(this.arena.time)
						}));
						p.sendTitle("§63");
						p.getLevel().addSound(p, Sound.NOTE_HARP);
					}
					break;
				case 4:
					for(Player p : this.arena.players.values()) {
						p.sendPopup(Lang.send(p, new String[] {
								"&aGame starts in &c"+String.valueOf(this.arena.time),
								"&aИгра начинается через &c"+String.valueOf(this.arena.time)
						}));
						p.sendTitle("§c4");
						p.getLevel().addSound(p, Sound.NOTE_HARP);
					}
					break;
				case 5:
					for(Player p : this.arena.players.values()) {
						p.sendPopup(Lang.send(p, new String[] {
								"&aGame starts in &c"+String.valueOf(this.arena.time),
								"&aИгра начинается через &c"+String.valueOf(this.arena.time)
						}));
						p.sendTitle("§45");
						p.getLevel().addSound(p, Sound.NOTE_HARP);
						if(this.arena.getTeam(p) == null) {
							this.arena.joinRandomTeam(p);
						}
					}
					this.arena.level = Server.getInstance().getLevelByName(arena.map + "_" + arena.id);
					break;
				case 6:
				case 7:
				case 8:
				case 9:
				case 10:
				case 11:
				case 12:
				case 13:
				case 14:
				case 15:
				case 16:
				case 17:
				case 18:
				case 19:
				case 20:
				case 21:
				case 22:
				case 23:
				case 24:
				case 25:
				case 26:
				case 27:
				case 28:
				case 29:
					try {
						for(Player p : this.arena.players.values()) {
							p.sendPopup(Lang.send(p, new String[] {
									"&aGame starts in &b"+String.valueOf(this.arena.time),
									"&aИгра начинается через &b"+String.valueOf(this.arena.time)
							}));
						}
						} catch(NullPointerException e) {}
				break;
				case 30:
					this.arena.selectLevel();
					ActivableItem teamItem = new ActivableItem(Item.BOOK, new String[] {"&l&cTeams", "&l&cКомманды"}, pl -> {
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
					for(Player p : this.arena.players.values()) {
						p.getInventory().setItem(0, teamItem);
						this.arena.teamScoreboard(p);
						p.sendMessage(Lang.send(p, new String[] {
								BedWars.getPrefix("a") + "Selected map &e"+this.arena.map,
								BedWars.getPrefix("a") + "Выбрана карта &e"+this.arena.map
						}));
					}
					break;
				case 31:
				case 32:
				case 33:
				case 34:
				case 35:
				case 36:
				case 37:
				case 38:
				case 39:
				case 40:
				case 41:
				case 42:
				case 43:
				case 44:
				case 45:
				case 46:
				case 47:
				case 48:
				case 49:
				case 50:
				case 51:
				case 52:
				case 53:
				case 54:
				case 55:
				case 56:
				case 57:
				case 58:
				case 59:
				case 60:
					try {
					for(Player p : this.arena.players.values()) {
						p.sendPopup(Lang.send(p, new String[] {
								"&aGame starts in &b"+String.valueOf(this.arena.time),
								"&aИгра начинается через &b"+String.valueOf(this.arena.time)
						}));
						p.setAttribute(Attribute.getAttribute(Attribute.EXPERIENCE).setValue(this.arena.time/120));
						p.setAttribute(Attribute.getAttribute(Attribute.EXPERIENCE_LEVEL).setValue(this.arena.time/120));
					}
					} catch(NullPointerException e) {}
					break;
				}
			}
		}
		if(this.arena.PHASE == 2) {
			this.arena.time--;
			switch(this.arena.time) {
			case 0:
				this.arena.getTeams().forEach((k,v) -> {
					if(v.players.size() == 0) {
						v.getTeamBed().destroyBed();
					}
				});
				this.arena.PHASE = 3;
				this.arena.time = (60*25);
												//make announcement
				break;
			}
		}
		if(this.arena.PHASE == 3) { //ToDo
			this.arena.time--;
			switch(this.arena.time) {
			case 0:
				this.arena.PHASE = 4;
				this.arena.time = 60*5;
				try {
					for(Player p : this.arena.players.values()) {
						p.sendMessage(Lang.send(p, new String[] {
								BedWars.getPrefix("a")+"Game ends in &b"+this.arena.getTime(this.arena.time),
								BedWars.getPrefix("a")+"Игра закончится через &b"+this.arena.getTime(this.arena.time)
						}));
					}
					} catch(NullPointerException e) {}
				break;
			}
		}
		if(this.arena.PHASE == 4) { //ToDO
			this.arena.time--;
			switch(this.arena.time) {
			case 0:
				try {
					for(Player p : this.arena.players.values()) {
						ArrayList<Team> live = this.arena.getAliveTeams();
						if(live.size() > 1) {
							for(Team team : live) {
								BWPlayer dat = BedWars.getPlayer(p.getName());
								dat.getBaseData().addExperience(20);
								dat.getBaseData().addMoney(20);
								p.sendMessage(Lang.send(p, new String[] {
										BedWars.getPrefix("a") + "Noone won the game",
										BedWars.getPrefix("a") + "Никто не победил в этой игре"
								}));
								SimpleFormMenu reward = new SimpleFormMenu(Lang.send(p, new String[] {"&aREWARD", "&aНАГРАДА"}),
										Lang.send(p, new String[] {
												"&aParcitipation:\n&e- &b20 &aexp\n&e- &b20&e•",
												"&aУчастие в игре:\n&e- &b20 &aexp\n&e- &b20&e•"
										}));
								reward.show(p);
								this.arena.PHASE = 5;
								this.arena.time = 10;
							}
						}
					}
				} catch(NullPointerException e) {}
				break;
			case 1:
			case 2:
			case 3:
			case 4:
			case 5:
			case 10:
			case 60:
			case 120:
			case 180:
			case 240:
				try {
					for(Player p : this.arena.players.values()) {
						p.sendMessage(Lang.send(p, new String[] {
								BedWars.getPrefix("a")+"Game ends in &b"+this.arena.getTime(this.arena.time),
								BedWars.getPrefix("a")+"Игра закончится через &b"+this.arena.getTime(this.arena.time)
						}));
					}
					} catch(NullPointerException e) {}
				break;
			}
		}
		if(this.arena.PHASE >= 2 && this.arena.PHASE <= 4) { //ToDo also
			//drop
			this.totalTime--;
			if(BedWars.bwType == BWType.QUICK) {
				this.arena.getTeams().forEach((id, teams) -> {
					if(teams.getTeamBed().time > 0) {
						teams.getTeamBed().time--;
					} else if(teams.getTeamBed().time == 0) {
						teams.getTeamBed().destroyBed();
						/*
						teams.players.forEach((s,teammates) -> {
							String title = Lang.send(teammates, new String[] {"&cBED DESTROYED", "&cКРОВАТЬ УНИЧТОЖЕНА"});
							String subtitle = Lang.send(teammates, new String[] {"&eBe careful", "&eБудь осторожнее"});
							teammates.sendTitle(title,subtitle);
						});
						this.arena.players.forEach((s,pla) -> {
							pla.getLevel().addSound(pla, Sound.MOB_ENDERDRAGON_DEATH);
							pla.sendMessage(Lang.send(pla, new String[] {
									BedWars.getPrefix("f")+"BED OF TEAM "+ teams.getColor()+teams.getName() + " &fWAS DESTROYED",
									BedWars.getPrefix("f")+"КРОВАТЬ КОМАНДЫ "+ teams.getColor()+teams.getName() + " &fБЫЛА УНИЧТОЖЕНА"
							}));
						});*/
					}
				});
			}
			checkAlive();
		}
		if(this.arena.PHASE == 5) {
			this.arena.time--;;
			switch(this.arena.time) {
			case 0:
				this.arena.PHASE = 0;
				this.arena.time = 120;
				this.totalTime = 60*30;
				try {
					for(Player p : this.arena.players.values()) {
						BWPlayer b = BedWars.getPlayer(p.getName());
						this.arena.leave(p,"lobby");
					}
				}catch(NullPointerException ex) {}
				this.arena.reload();
				break;
			}
		}

	}
	
	public String getTeammates(Player p) {
		String list = "";
		try {
			for(Player pla : this.arena.getTeam(p).players.values()) {
				if(!pla.getName().equals(p.getName())) {
					list += "|";
					list += pla.getName();
				}
			}
		} catch(NullPointerException e) {
			
		}
		return list;
	}
	
	public void sendBossBar() {
		if(this.arena.players.size() > 0) {
			for(Player player : this.arena.players.values()) {
				switch(this.arena.PHASE) {
				case 0:
					try {
						String players = String.valueOf(this.arena.players.size());
						String maxPlayers = String.valueOf(this.arena.maxPlayers);
						String waitBar = Lang.send(player, new String[] {
								"&fPlayers: &b"+players+"&7/&b"+maxPlayers+" &7| &fArena: &b"+this.arena.id +" &7| &cWAITING",
								"&fИгроков: &b"+players+"&7/&b"+maxPlayers+" &7| &fАрена: &b"+this.arena.id+" &7| &cОЖИДАНИЕ"
						});
						this.arena.bossBar.setText(player,waitBar);
					}catch(NullPointerException e) {}
					break;
				case 1:
					try {
						String players = String.valueOf(this.arena.players.size());
						String maxPlayers = String.valueOf(this.arena.maxPlayers);
						String time = this.arena.getTime(this.arena.time);
						String countBar = Lang.send(player, new String[] {
								"&fPlayers: &b"+players+"&7/&b"+maxPlayers+" &7| &fArena: &b"+this.arena.id +" &7| &fTime: &b"+time,
								"&fИгроков: &b"+players+"&7/&b"+maxPlayers+" &7| &fАрена: &b"+this.arena.id+" &7| &fВремя: &b"+time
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
				case 2:
				case 3:
				case 4:
					try {
						String team = this.arena.getTeam(player).getColor() + this.arena.getTeam(player).getName();
						String players = String.valueOf(this.arena.players.size());
						String maxPlayers = String.valueOf(this.arena.maxPlayers);
						String time = this.arena.getTime(this.arena.time);
						String gameBar = Lang.send(player, new String[] {
								"&fPlayers: &b"+players+"&7/&b"+maxPlayers+" &7| &fTeam: "+team +" &7| &fTime: &b"+time,
								"&fИгроков: &b"+players+"&7/&b"+maxPlayers+" &7| &fКомманда: "+team+" &7| &fВремя: &b"+time
						});
						String teammatesBar = Lang.send(player, new String[] {
								"&bTeammates: "+getTeammates(player),
								"&bТиммейты: "+getTeammates(player)
						});
						this.arena.bossBar.setText(player,gameBar,teammatesBar);	
					}catch(NullPointerException e) {}
					break;
				case 5:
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
			ArrayList<Team> live = this.arena.getAliveTeams();
			if(live.size() == 1) {
				for(Team team : live) {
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
						BedWars.getPrefix("a") + "Team " + team.getColor() + team.getName() + " &awon the game",
						BedWars.getPrefix("a") + "Победила комманда " + team.getColor() + team.getName()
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
					this.arena.PHASE = 5;
					this.arena.time = 10;
				}
			}
		}
	}

}
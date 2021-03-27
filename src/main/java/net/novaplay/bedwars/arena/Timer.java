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
import net.novaplay.api.minigames.arena.ArenaTimer;
import net.novaplay.api.minigames.arena.IArena;
import net.novaplay.bedwars.BWPlayer;
import net.novaplay.bedwars.BWType;
import net.novaplay.bedwars.BedWars;
import net.novaplay.bedwars.arena.object.BWTeam;
import net.novaplay.bedwars.arena.quick.QuickArena;
import net.novaplay.core.lang.Lang;
import net.novaplay.core.player.NPlayer;
import net.novaplay.core.utils.ActivableItem;
import ru.ragnok123.menuAPI.form.impl.SimpleFormMenu;
import ru.ragnok123.menuAPI.form.impl.elements.Button;
import ru.ragnok123.menuAPI.form.impl.response.ButtonResponse;

public class Timer extends ArenaTimer{

	public Timer(IArena arena) {
		super(arena);
	}

	public int drop = 0;
	

	
	public void gameTimer() {
		//this.sendBossBar();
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
				
				}
			}
		}
		if(this.arena.PHASE == 2) {
			this.arena.time--;
			switch(this.arena.time) {
			case 0:
				this.arena.getTeams().forEach(v -> {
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
						ArrayList<BWTeam> live = this.arena.getAliveTeams();
						if(live.size() > 1) {
							for(BWTeam team : live) {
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
				this.arena.getTeams().forEach(teams -> {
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
	/*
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
	}*/
	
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

	@Override
	public void tickCountdown(int second) {
		Arena arena = (Arena)getArena();
		for(Player p : arena.players.values()) {
			p.sendPopup(Lang.send(p, new String[] {
					"&aGame starts in &c"+String.valueOf(second),
					"&aИгра начинается через &c"+String.valueOf(second)
			}));
			p.setExperience(0, second);
		}
		switch(second) {
		case 0:
			for(Player p : arena.players.values()) {
				if(arena.getTeam(p) == null) {
					arena.leave(p,"lobby");
					return;
				}
				Vector3 v = arena.getTeam(p).getTeamSpawn();
				p.teleport(new Position(v.x,v.y,v.z,arena.level));
				arena.level.setTime(6000);
				arena.level.checkTime();
				arena.level.stopTime();
				arena.level.checkTime();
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
					arena.joinRandomTeam(p);
				}
			}
			arena.level = Server.getInstance().getLevelByName(arena.map + "_" + arena.getId());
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
			BedWars.getInstance().getLogger().debug("lol...");
		case 30:
			arena.selectLevel();
			for(Player p : arena.players.values()) {
				p.getInventory().setItem(0, Item.get(Item.AIR));
				p.sendMessage(Lang.send(p, new String[] {
						BedWars.getPrefix("a") + "Selected map &e"+arena.map,
						BedWars.getPrefix("a") + "Выбрана карта &e"+arena.map
				}));
			}
			break;

		}
		
	}

	@Override
	public void tickGame(int second) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public int getGameTime() {
		return 60*30;
	}

	@Override
	public void onEnd() {
		// TODO Auto-generated method stub
		
	}

}
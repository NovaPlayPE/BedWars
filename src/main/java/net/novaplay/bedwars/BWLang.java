package net.novaplay.bedwars;

import java.util.HashMap;

import cn.nukkit.Player;
import net.novaplay.core.NovaCore;
import net.novaplay.core.player.NPlayer;

public class BWLang {
	
    public static final int ENGLISH = 0;
    public static final int RUSSIAN = 1;
    public static HashMap<String, HashMap<String, String>> langs = new HashMap<String, HashMap<String, String>>();
    public static HashMap<String, String> eng = new HashMap<String, String>();
    public static HashMap<String, String> rus = new HashMap<String, String>();
    
    public static void initEnglish() {
    	eng.put("function_soon", BedWars.getPrefix("c") + "This function will be added soon");
    	eng.put("searching", BedWars.getPrefix("a") + "Searching for some arena...");
    	eng.put("no_game_available", BedWars.getPrefix("c") + "Sorry, this arena is not available. Please, try again...");
    	eng.put("shop", "&l&eSHOP");
    	//wait lobby
    	eng.put("game_join", BedWars.getPrefix("a") + "You've joined to &f%0");
    	eng.put("game_left", BedWars.getPrefix("b")+"%0 &aleft the game");
    	eng.put("game_player_joined", "&a>> &e%0 &ajoined &b%1");
    	eng.put("game_player_left", "&a>> &e%0 &aleft &b%1");
    	eng.put("game_team_select", BedWars.getPrefix("a") + "You've selected %0 team");
    	eng.put("game_mode_select", BedWars.getPrefix("a") + "You've voted for &b%0 mode");
    	eng.put("game_time_to_start", BedWars.getPrefix("a") + "Game starts in &b%0");
    	eng.put("game_time_to_end", BedWars.getPrefix("a") + "Game ends in &b%0 &aseconds");
    	eng.put("game_started", BedWars.getPrefix("a") + "GAME STARTED! And force with you!");
    	eng.put("game_killed", BedWars.getPrefix("a") + "Player &b%0 &ajust died, continue fighting!");
    	eng.put("game_killed_by_killer", BedWars.getPrefix("a") + "Player &b%0 &asmashed &b%1 &ainto cocktail");
    	eng.put("game_bed", BedWars.getPrefix("f") + "BED OF TEAM %0 &f WAS DESTROYED BY %1");
    	eng.put("game_bed_title", "&l&cBED DESTROYED");
    	eng.put("game_bed_subtitle", "&l&eBe careful!");
    	eng.put("game_trap_activated", "&l&cTRAP &eACTIVATED");
    	eng.put("game_teleport", "&l&aTELEPORTING TO BASE");
    	eng.put("game_team_win", BedWars.getPrefix("a") + "Team %0 &awon the game");
    	eng.put("game_team_remise", BedWars.getPrefix("a") + "Noone won the game");
    	eng.put("game_reward", BedWars.getPrefix("a") + "Reward: &b20 &aexp, &b20&e•");
    	eng.put("game_reward_win", BedWars.getPrefix("a") + "Win reward: &b100 &aexp, &b100&e•");
    	
    	
    	//kits
    	eng.put("kit_equip_true", BedWars.getPrefix("a") + "Successfully choosen kit &b%0");
    	eng.put("kit_equip_false", BedWars.getPrefix("c") + "You haven't this kit");
    	eng.put("kit_buy_success", BedWars.getPrefix("a") + "You successfully bought this kit");
    	eng.put("kit_buy_false_money", BedWars.getPrefix("c") + "You have no money to buy this kit");
    	eng.put("kit_buy_false_vip", BedWars.getPrefix("c") + "This kit is available only for VIP");
    	eng.put("kit_buy_false_mvp", BedWars.getPrefix("c") + "This kit is available only for MVP");
    	eng.put("kit_buy_false_vgp", BedWars.getPrefix("c") + "This kit is available only for VGP");
    	eng.put("kit_already", BedWars.getPrefix("c") + "You already have this kit");
    	eng.put("kit_button", "&l&2BUY KIT");
    	
    	eng.put("kit_builder", "&lBUILDER");
    	eng.put("kit_builder_description", "&aWhen you buy kit &dBuilder&a, you get this:\n&e- wooden pickaxe\n&e- blocks x64\n&e- apple x4\n&bPrice: &f5000&e•");
    	eng.put("kit_knight", "&lKNIGHT");
    	eng.put("kit_knight_description", "&aWhen you buy kit Knight, you get this:\n&e- stone sword\n&e- knockback stick\n&- chain chestplate x1\n&bPrice: &f5000&e•");
    	eng.put("kit_wizzard", "&lWIZZARD");
    	eng.put("kit_wizzard_description", "&aWhen you buy kit &9Wizzard&a, you get this:\n&e- Ghast weapon x1\n&e- Knockback stick x1\n&bPrice: &f10000&e•");
    	eng.put("kit_ghost", "&lGHOST");
    	eng.put("kit_ghost_description", "&aWhen you buy kit &fGhost&a, you get this:\n&e- for every 5 hits you get gtick for being invisible for 5 seconds\n&bPrice: &f10000&e•");
    	eng.put("kit_ninja", "&lNINJA");
    	eng.put("kit_ninja_description", "&aWhen you buy kit &eNinja&a, you get this:\n&e- speex 1.2x\n&e- every third hit is critical\n&cOnly for VGP");
    	eng.put("kit_slayer", "&lSLAYER");
    	eng.put("kit_slayer_description", "&aWhen you buy kit &2Slayer&a, you get this:\n&e-at beginning you have &c7 &ehearts\n&e- every kill you will gain &c1 &eheart\n&cOnly for MVP and above");
    	eng.put("kit_railer", "&lRAILER");
    	eng.put("kit_railer_description", "&aWhen you buy kit &4Railer&a, you get this:\n&e- builder egg x2\n&e- apple x4\n&cOnly for VIP and above");
    	eng.put("kit_protector", "&lPROTECTOR");
    	eng.put("kit_protector_description", "&aWhen you buy kit &cProtector&a, you get this:\n&e- sandstone x16\n&e- end blocks x32\n&e- Knockback stick x1\n&e- Apple x4\n&cOnly for VIP and above");
    	eng.put("kit_rusher", "&lRUSHER");
    	eng.put("kit_rusher_description", "&aWhen you buy kit &6Rusher&a, you get this:\n&e- Builder egg x1\n&e- Wooden sword x1\n&e- Wooden pickaxe x1\n&e- Sandstone x16\n&e- Apple x2\n&bPrice: &f3000&e•");
    	
    	
    	//bossbar
    	eng.put("bossbar_waiting", "&fPlayers: &b%0&7/&b%1 &7| &fArena: &b%2");
    	eng.put("bossbar_countdown", "&fPlayers: &b%0&7/&b%1 &7| &fArena: &b%2 &7| &fTime: &b%3");
    	eng.put("bossbar_game", "&fPlayers: &b%0&7/&b%1 &7| &fTeam: &b%2 &7| &fTime: &b%3");
    	eng.put("bossbar_teammates", "&bTeammates: %0");
    	eng.put("bossbar_restart", "&aRestart in %0");
    	
    	//scoreboard hub
    	eng.put("scoreboard_rank", "&l&cRank: %0");
    	eng.put("scoreboard_progress", "Progress %0");
    	eng.put("scoreboard_wins","&lWins: &b%0");
    	eng.put("scoreboard_loses", "&lLoses: &b%0");
    	eng.put("scoreboard_kills", "&lKills: &b%0");
    	eng.put("scoreboard_deaths","&lDeaths: &b%0");
    	eng.put("scoreboard_roundKills","&lRoundkills: &b%0");
    	eng.put("scoreboard_played", "&lGames: &b%0");
    	eng.put("scoreboard_beds", "&lBeds: &b%0");
    	
    	eng.put("vote_title", "§l§aVote for map");
    	eng.put("vote_select", "&l&aMap &b%0 &awes choosen");
    	
    	//scoreboard game
    	eng.put("scoreboard_teams", "&d---&2Map: &e%0&d---");
    	eng.put("scoreboard_id", "&a%0");
    	eng.put("scoreboard_mode", "&aPlayer regime");
    	eng.put("scoreboard_mode_regime", "&e%0");
    	eng.put("scoreboard_gamemode", "&aGamemode");
    	eng.put("scoreboard_gamemode_regime", "&eClassic");
    	
    	//items
    	eng.put("item_teams", "§l§cTeams");
    	eng.put("item_kits", "&l&dKits");
    	eng.put("item_map", "&l&aMap select");
    	eng.put("item_lobby", "&l&eBack to lobby\n&l&e/bw leave");
    	eng.put("item_hub", "&l&eBack to hub");
    	eng.put("item_next_match", "&l&eFind next game");
    	eng.put("item_spectator", "&l&9Compass");
    	eng.put("item_team", "&l&dTeam chat &a(%0)");
    	eng.put("item_ghast", "&l&6Ghast &4Weapon");
    	eng.put("item_reload", BedWars.getPrefix("a") + "Your weapon is successfully reloaded");
    	eng.put("item_reload_time", BedWars.getPrefix("c") + "This item is not reloaded yet");
    	eng.put("item_ghost", "&l&fMake me invisible");
    	
    	//player
    	eng.put("rank_up", "&l&aRANK UP");
    	eng.put("rank_down", "&l&aRANK DOWN");
    	eng.put("rank_new", "&eNew rank: %0");
    	
    	//arena
    	
    	eng.put("game_starts_in", "&l&aGame starts in &b%0 &aseconds");
    	
    	
    	langs.put("eng", eng);
    }
    
    public static void initRussian() {
    	rus.put("function_soon", BedWars.getPrefix("c") + "Эта функция будет скоро добавлена");
    	rus.put("searching", BedWars.getPrefix("a") + "Ищу свободную арену....");
    	rus.put("no_game_available", BedWars.getPrefix("c") + "К сожалению арена недоступна. Попрубойте еще...");
    	rus.put("shop","&l&eМАГАЗИН");
    	//wait lobby
    	rus.put("game_join", BedWars.getPrefix("a") + "Ты присоединился к арене &f%0");
    	rus.put("game_left", BedWars.getPrefix("b")+"%0 &aвышел из игры");
    	rus.put("game_player_joined", "&a>> &e%0 &aприсоединился &b%1");
    	rus.put("game_player_left", "&a>> &e%0 &aвышел &b%1");
    	rus.put("game_team_select", BedWars.getPrefix("a") + "Ты выбрал команду %0");
    	rus.put("game_mode_select", BedWars.getPrefix("a") + "Ты выбрал мод &b%0");
    	rus.put("game_time_to_start", BedWars.getPrefix("a") + "Игра начнется через &b%0 &aсекунд");
    	rus.put("game_time_to_end", BedWars.getPrefix("a") + "Игра закончится через &b%0");
    	rus.put("game_started", BedWars.getPrefix("a") + "ИГРА НАЧАЛАСЬ! Даст бог тебе победы!");
    	rus.put("game_killed", BedWars.getPrefix("a") + "Игрок &b%0 &aпросто умер, не отвлекайтесь!");
    	rus.put("game_killed_by_killer", BedWars.getPrefix("a") + "Игрок &b%0 &aпревратил &b%1 &aв сочную отбивную");
    	rus.put("game_bed", BedWars.getPrefix("f") + "КРОВАТЬ КОМАНДЫ %0 &f БЫЛА УНИЧТОЖЕНА %1");
    	rus.put("game_bed_title", "&l&cКРОВАТЬ УНИЧТОЖЕНА");
    	rus.put("game_bed_subtitle", "&l&eБудь осторожен!");
    	rus.put("game_trap_activated", "&l&cЛОВУШКА &eАКТИВИРОВАНА");
    	rus.put("game_teleport", "&l&aТЕЛЕПОРТИРУЮ НА БАЗУ");
    	rus.put("game_team_win", BedWars.getPrefix("a") + "Команда %0 &aпобедила");
    	rus.put("game_team_remise", BedWars.getPrefix("a") + "Никто не победил");
    	rus.put("game_reward", BedWars.getPrefix("a") + "Награда: &b20 &aexp, &b20&e•");
    	rus.put("game_reward_win", BedWars.getPrefix("a") + "Награда за победу: &b100 &aexp, &b100&e•");
    	
    	//kits
    	rus.put("kit_equip_true", BedWars.getPrefix("a") + "Ты успешно выбрал класс &b%0");
    	rus.put("kit_equip_false", BedWars.getPrefix("c") + "У тебя нет этого класса");
    	rus.put("kit_buy_success", BedWars.getPrefix("a") + "Ты купил этот класс");
    	rus.put("kit_buy_false_money", BedWars.getPrefix("c") + "У тебя нет денег для покупки этого класса");
    	rus.put("kit_buy_false_vip", BedWars.getPrefix("c") + "Этот класс доступен только для VIP");
    	rus.put("kit_buy_false_mvp", BedWars.getPrefix("c") + "Этот класс доступен только для MVP");
    	rus.put("kit_buy_false_vgp", BedWars.getPrefix("c") + "Этот класс доступен только для VGP");
    	rus.put("kit_already", BedWars.getPrefix("c") + "У тебя уже есть этот класс");
    	rus.put("kit_button", "&l&2Купить класс");
    	
    	rus.put("kit_builder", "&lСТРОИТЕЛЬ");
    	rus.put("kit_builder_description", "&aЕсли ты купишь класс &dBuilder&a, ты получишь:\n&e- Деревянная кирка\n&e- Блоки x64\n&e- Яблоко x4\n&bЦена: &f5000&e•");
    	rus.put("kit_knight", "&lРЫЦАРЬ");
    	rus.put("kit_knight_description", "&aЕсли ты купишь класс Рыцарь, ты получишь:\n&e- Каменный меч\n&e- Палку для откидывания\n&- Кольчужную броню x1\n&bЦена: &f5000&e•");
    	rus.put("kit_wizzard", "&lКОЛДУН");
    	rus.put("kit_wizzard_description", "&aЕсли ты купишь класс &9Колдун&a, ты получишь:\n&e- Оружие гаста x1\n&e- Палка для откидывания x1\n&bЦена: &f10000&e•");
    	rus.put("kit_ghost", "&lПРИЗРАК");
    	rus.put("kit_ghost_description", "&aЕсли ты купишь класс &fПризрак&a, ты получишь:\n&e- За каждые 5 ударов ты получишь предмет для становления невидимым на 5 секунд\n&bЦена: &f10000&e•");
    	rus.put("kit_ninja", "&lНИНДЗЯ");
    	rus.put("kit_ninja_description", "&aЕсли ты купишь класс &eНиндзя&a, ты получишь:\n&e- Скорость 1.2x\n&e- Каждый 3 удар летальный\n&cТолько для VGP");
    	rus.put("kit_slayer", "&lУБИЙЦА");
    	rus.put("kit_slayer_description", "&aЕсли ты купишь класс &2Убийца&a, ты получишь:\n&e- В начале у тебя &c7 &eсердец\n&e- За каждое убийство ты получишь &c0.5 &eсердечка\n&cТолько для MVP и выше");
    	rus.put("kit_railer", "&lРЕЛЬЩИК");
    	rus.put("kit_railer_description", "&aЕсли ты купишь класс &4Рельщик&a, ты получишь:\n&e- Яйцо строителя x2\n&e- Яблоко x4\n&cТолько для VIP и выше");
    	rus.put("kit_protector", "&lЗАЩИТНИК");
    	rus.put("kit_protector_description", "&aЕсли ты купишь класс &cЗащитник&a, ты получишь:\n&e- Песочный камень x16\n&e- Камент края x32\n&e- Палка для откидывания x1\n&e- Яблоко x4\n&cТолько для VIP и выше");
    	rus.put("kit_rusher", "&lРАШЕР");
    	rus.put("kit_rusher_description", "&aЕсли ты купишь класс &6Рашер&a, ты получишь:\n&e- Яйцо строителя x1\n&e- Деревянный меч x1\n&e- Деревянная кирка x1\n&e- Песочный камень x16\n&e- Яблоко x2\n&bЦена: &f3000&e•");
    	
    	
    	//bossbar
    	rus.put("bossbar_waiting", "&fИгроков: &b%0&7/&b%1 &7| &fАрена: &b%2");
    	rus.put("bossbar_countdown", "&fИгроков: &b%0&7/&b%1 &7| &fАрена: &b%2 &7| &fВремя: &b%3");
    	rus.put("bossbar_game", "&fИгроков: &b%0&7/&b%1 &7| &fКоманда: &b%2 &7| &fВремя: &b%3");
    	rus.put("bossbar_teammates", "&bТиммейты: %0");
    	rus.put("bossbar_restart", "&aПерезагрузка через %0");
    	
    	//scoreboard hub
    	rus.put("scoreboard_rank", "&l&cРанк: %0");
    	rus.put("scoreboard_progress", "Прогресс: %0");
    	rus.put("scoreboard_wins","&lПобед: &b%0");
    	rus.put("scoreboard_loses", "&lПроигрышей: &b%0");
    	rus.put("scoreboard_kills", "&lУбийств: &b%0");
    	rus.put("scoreboard_deaths","&lСмертей: &b%0");
    	rus.put("scoreboard_roundKills","&lУбийств раунда: &b%0");
    	rus.put("scoreboard_played", "&lИгр сыграно: &b%0");
    	rus.put("scoreboard_beds", "&lКроватей: &b%0");
    	
    	rus.put("vote_title", "§l§aПроголосовать за карту");
    	rus.put("vote_select", "&l&aБыла выбрана карта &b%0");
    	
    	//scoreboard game
    	rus.put("scoreboard_teams", "&d---&2Карта: &e%0&d---");
    	rus.put("scoreboard_id", "&a%0");
    	rus.put("scoreboard_mode", "&aРежим");
    	rus.put("scoreboard_mode_regime", "&e%0");
    	rus.put("scoreboard_gamemode", "&aИгровой режим");
    	rus.put("scoreboard_gamemode_regime", "&eКлассик");
    	
    	//items
    	rus.put("item_teams", "§l§cКоманды");
    	rus.put("item_kits", "&l&dКлассы");
    	rus.put("item_map", "&l&aВыбор карты");
    	rus.put("item_lobby", "&l&eНазад в лобби\n&l&e/bw leave");
    	rus.put("item_hub", "&l&eНазад в хаб");
    	rus.put("item_next_match", "&l&eНайти новую игру");
    	rus.put("item_spectator", "&l&9Компасс");
    	rus.put("item_team", "&l&dКомандный чат &a(%0)");
    	rus.put("item_ghast", "&l&4Орудие &6Гаста");
    	rus.put("item_reload", BedWars.getPrefix("a") + "Твоё оружие успешно перезаряжено");
    	rus.put("item_reload_time", BedWars.getPrefix("c") + "Это оружие еще не перезаряжено");
    	rus.put("item_ghost", "&l&fСделай меня невидимым");
    	
    	//player
    	rus.put("rank_up", "&l&aПОВЫШЕНИЕ");
    	rus.put("rank_down", "&l&aПОНИЖЕНИЕ");
    	rus.put("rank_new", "&eНовый ранк: %0");
    	
    	//arena
    	
    	rus.put("game_starts_in", "&l&aИгра начнется через &b%0 &aсекунд");
    	
    	
    	
    	langs.put("rus", rus);
    }
    
    /*public static String t(String message, Player player) {
    	return t(message, player, new String[0]);
    }
    
    
    public static String t(String message, Player player, String... args) {
    	return t(message, NovaCore.getPlayer(player.getName()), args);
    }
    
    public static String t(String message, NPlayer playerData, String... args) {
        return t(message, playerData.getLanguage(), args);
    }
    
    public static String t(String message, String lang, String... args) {
        String base = langs.get(lang).get(message).replaceAll("&", "§");
        for (int i = 0; i < args.length; ++i) {
            base = base.replace("%" + i, args[i]);
        }
        return base;
    }*/
    

}
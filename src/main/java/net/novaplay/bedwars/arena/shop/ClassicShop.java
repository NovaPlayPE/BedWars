package net.novaplay.bedwars.arena.shop;

import cn.nukkit.Player;
import cn.nukkit.inventory.Inventory;
import cn.nukkit.item.Item;
import cn.nukkit.item.ItemPotion;
import cn.nukkit.item.enchantment.Enchantment;
import net.novaplay.bedwars.arena.Arena;
import net.novaplay.bedwars.arena.classic.ClassicArena;
import net.novaplay.core.lang.Lang;
import ru.ragnok123.menuAPI.form.impl.SimpleFormMenu;
import ru.ragnok123.menuAPI.form.impl.elements.Button;
import ru.ragnok123.menuAPI.form.impl.response.ButtonResponse;

public class ClassicShop implements Shop{
	
	private Arena arena;
	
	private Item bronzItem = Item.get(Item.BRICK);
	private Item ironItem = Item.get(Item.IRON_INGOT);
	private Item goldItem = Item.get(Item.GOLD_INGOT);
	
	public ClassicShop(Arena arena) {
		this.arena = arena;
		
		String id = arena.id;
	}
	
	public void openShop(Player player) {
		int bronz = 0;
		int silver = 0;
		int gold = 0;
		for(Item item : player.getInventory().getContents().values()) {
			if(item.getId() == bronzItem.getId()) {
				bronz += item.getCount();
			}
			if(item.getId() == ironItem.getId()) {
				silver += item.getCount();
			}
			if(item.getId() == goldItem.getId()) {
				gold += item.getCount();
			}
		}
		openShop(player,bronz,silver,gold);
	}
	
	public void openShop(Player p, int bronz, int silver, int gold) {
		
		SimpleFormMenu mainMenu = new SimpleFormMenu(Lang.send(p, new String[] {"&l&eSHOP","&l&eМАГАЗИН"}), "");
		ButtonResponse back = new ButtonResponse() {
			public void onResponse(Player player, Button button) {
				mainMenu.show(p);
			}
		};
		
		
		
		SimpleFormMenu blockMenu = new SimpleFormMenu(Lang.send(p, new String[] {"&l&eBLOCKS","&l&eБЛОКИ"}), Lang.send(p, new String[] {
				"&l&6BRONZE: &b" + String.valueOf(bronz) + "\n&l&fSILVER: &b" + String.valueOf(silver) + "\n&l&eGOLD: &b"+String.valueOf(gold),
				"&l&6БРОНЗА: &b" + String.valueOf(bronz) + "\n&l&fЖЕЛЕЗО: &b" + String.valueOf(silver) + "\n&l&eЗОЛОТО: &b"+String.valueOf(gold)
		}));
		blockMenu.addButton(Lang.send(p, new String[] {"SANDSTONE x2 "+hasBronz(bronz,1), "ПЕСОЧНЫЙ КАМЕНЬ x2 "+hasBronz(bronz,1)}), new ButtonResponse() {
			public void onResponse(Player player, Button button) {
				buyItem(p,1,bronzItem,Item.get(Item.SANDSTONE,0,2),blockMenu);
			}
		});
		blockMenu.addButton(Lang.send(p, new String[] {"SANDSTONE x16 "+hasBronz(bronz,8), "ПЕСОЧНЫЙ КАМЕНЬ x16 "+hasBronz(bronz,8)}), new ButtonResponse() {
			public void onResponse(Player player, Button button) {
				buyItem(p,8,bronzItem,Item.get(Item.SANDSTONE,0,16),blockMenu);
			}
		});
		blockMenu.addButton(Lang.send(p, new String[] {"ENDSTONE x1 | Price: "+hasBronz(bronz,7), "ЭНДЕР КАМЕНЬ x1 | Цена: "+hasBronz(bronz,7)}), new ButtonResponse() {
			public void onResponse(Player player, Button button) {
				buyItem(p,7,bronzItem,Item.get(Item.END_STONE,0,1),blockMenu);
			}
		});
		blockMenu.addButton(Lang.send(p, new String[] {"&l&cBACK", "&l&cНАЗАД"}), back);
		
		
		
		
		
		SimpleFormMenu swordsMenu = new SimpleFormMenu(Lang.send(p, new String[] {"&l&eWEAPONS","&l&eОРУЖИЯ"}), Lang.send(p, new String[] {
				"&l&6BRONZE: &b" + String.valueOf(bronz) + "\n&l&fSILVER: &b" + String.valueOf(silver) + "\n&l&eGOLD: &b"+String.valueOf(gold),
				"&l&6БРОНЗА: &b" + String.valueOf(bronz) + "\n&l&fЖЕЛЕЗО: &b" + String.valueOf(silver) + "\n&l&eЗОЛОТО: &b"+String.valueOf(gold)
		}));
		swordsMenu.addButton(Lang.send(p, new String[] {"STICK x1 "+hasBronz(bronz,8), "ПАЛКА x1 "+hasBronz(bronz,8)}), new ButtonResponse() {
			public void onResponse(Player player, Button button) {
				Item stick = Item.get(Item.STICK);
				stick.addEnchantment(Enchantment.getEnchantment(Enchantment.ID_KNOCKBACK).setLevel(2));
				buyItem(p,8,bronzItem,stick,blockMenu);
			}
		});
		swordsMenu.addButton(Lang.send(p, new String[] {"STONE SWORD x1 "+hasSilver(silver,1), "КАМЕННЫЙ МЕЧ x1 " + hasSilver(silver,1)}), new ButtonResponse() {
			public void onResponse(Player player, Button button) {
				buyItem(p,1,ironItem,Item.get(Item.STONE_SWORD,0,1),swordsMenu);
			}
		});
		swordsMenu.addButton(Lang.send(p, new String[] {"IRON SWORD x1 "+hasSilver(silver,3),"ЖЕЛЕЗНЫЙ МЕЧ x1 "+hasSilver(silver,3)}), new ButtonResponse() {
			public void onResponse(Player player, Button Button) {
				buyItem(p,3,ironItem,Item.get(Item.IRON_SWORD,0,1),swordsMenu);
			}
		});
		swordsMenu.addButton(Lang.send(p, new String[] {"DIAMOND SWORD x1 " + hasGold(gold,1),"АЛМАЗНЫЙ МЕЧ x1 " + hasGold(gold,1)}), new ButtonResponse() {
			public void onResponse(Player player, Button button) {
				buyItem(p,1,goldItem,Item.get(Item.DIAMOND_SWORD,0,1),swordsMenu);
			}
		});
		
		
		
		
		
		SimpleFormMenu armorMenu = new SimpleFormMenu(Lang.send(p, new String[] {"&l&eARMORY","&l&eБРОНЯ"}), Lang.send(p, new String[] {
				"&l&6BRONZE: &b" + String.valueOf(bronz) + "\n&l&fSILVER: &b" + String.valueOf(silver) + "\n&l&eGOLD: &b"+String.valueOf(gold),
				"&l&6БРОНЗА: &b" + String.valueOf(bronz) + "\n&l&fЖЕЛЕЗО: &b" + String.valueOf(silver) + "\n&l&eЗОЛОТО: &b"+String.valueOf(gold)
		}));
		armorMenu.addButton(Lang.send(p, new String[] {"LEATHER CAP x1 " + hasBronz(bronz,1), "КОЖАННЫЙ ШЛЕМ x1 " + hasBronz(bronz,1)}), new ButtonResponse() {
			public void onResponse(Player player, Button button) {
				buyItem(p,1,bronzItem,Item.get(Item.LEATHER_CAP),armorMenu);
			}
		});
		armorMenu.addButton(Lang.send(p, new String[] {"LEATHER LEGGINGS x1 " + hasBronz(bronz,1), "КОЖАННЫЕ ШТАНЫ x1 " + hasBronz(bronz,1)}), new ButtonResponse() {
			public void onResponse(Player player, Button button) {
				buyItem(p,1,bronzItem,Item.get(Item.LEATHER_PANTS),armorMenu);
			}
		});
		armorMenu.addButton(Lang.send(p, new String[] {"LEATHER BOOTS x1 " + hasBronz(bronz,1), "КОЖАННЫЕ БОТИНКИ x1 " + hasBronz(bronz,1)}), new ButtonResponse() {
			public void onResponse(Player player, Button button) {
				buyItem(p,1,bronzItem,Item.get(Item.LEATHER_BOOTS),armorMenu);
			}
		});
		armorMenu.addButton(Lang.send(p, new String[] {"LEATHER CHESTPLATE x1 " + hasBronz(bronz,20), "КОЖАННАЯ БРОНЯ x1 " + hasBronz(bronz,20)}), new ButtonResponse() {
			public void onResponse(Player player, Button button) {
				buyItem(p,20,bronzItem,Item.get(Item.LEATHER_TUNIC),armorMenu);
			}
		});
		armorMenu.addButton(Lang.send(p, new String[] {"CHAIN CHESTPLATE x1 " + hasSilver(silver,5), "КОЛЬЧУЖНАЯ БРОНЯ x1 " + hasSilver(silver,5)}), new ButtonResponse() {
			public void onResponse(Player player, Button button) {
				buyItem(p,5,ironItem,Item.get(Item.CHAIN_CHESTPLATE),armorMenu);
			}
		});
		armorMenu.addButton(Lang.send(p, new String[] {"IRON CHESTPLATE x1 " + hasGold(gold,3), "ЖЕЛЕЗНАЯ БРОНЯ x1 " + hasGold(gold,3)}), new ButtonResponse() {
			public void onResponse(Player player, Button button) {
				buyItem(p,3,goldItem,Item.get(Item.IRON_CHESTPLATE),armorMenu);
			}
		});
		armorMenu.addButton(Lang.send(p, new String[] {"DIAMOND CHESTPLATE x1 " + hasGold(gold,15), "АЛМАЗНАЯ БРОНЯ x1 " + hasGold(gold,15)}), new ButtonResponse() {
			public void onResponse(Player player, Button button) {
				buyItem(p,15,goldItem,Item.get(Item.DIAMOND_CHESTPLATE),armorMenu);
			}
		});
		
		
		
		
		
		SimpleFormMenu bowMenu = new SimpleFormMenu(Lang.send(p, new String[] {"&l&eBOWS","&l&eЛУКИ"}), Lang.send(p, new String[] {
				"&l&6BRONZE: &b" + String.valueOf(bronz) + "\n&l&fSILVER: &b" + String.valueOf(silver) + "\n&l&eGOLD: &b"+String.valueOf(gold),
				"&l&6БРОНЗА: &b" + String.valueOf(bronz) + "\n&l&fЖЕЛЕЗО: &b" + String.valueOf(silver) + "\n&l&eЗОЛОТО: &b"+String.valueOf(gold)
		}));
		bowMenu.addButton(Lang.send(p, new String[] {"BOW I x1 "+hasGold(gold,1),"ЛУК I x1 " + hasGold(gold,1)}), new ButtonResponse() {
			public void onResponse(Player player, Button button) {
				Item i1 = Item.get(Item.BOW);
				i1.addEnchantment(Enchantment.getEnchantment(Enchantment.ID_BOW_POWER).setLevel(1));
				i1.addEnchantment(Enchantment.getEnchantment(Enchantment.ID_BOW_INFINITY).setLevel(1));
				buyItem(p,1,goldItem,i1,bowMenu);
			}
		});
		bowMenu.addButton(Lang.send(p, new String[] {"BOW II x1 "+hasGold(gold,10),"ЛУК II x1 " + hasGold(gold,10)}), new ButtonResponse() {
			public void onResponse(Player player, Button button) {
				Item i2 = Item.get(Item.BOW);
				i2.addEnchantment(Enchantment.getEnchantment(Enchantment.ID_BOW_POWER).setLevel(2));
				i2.addEnchantment(Enchantment.getEnchantment(Enchantment.ID_BOW_KNOCKBACK).setLevel(1));
				i2.addEnchantment(Enchantment.getEnchantment(Enchantment.ID_BOW_INFINITY).setLevel(1));
				buyItem(p,10,goldItem,i2,bowMenu);
			}
		});
		bowMenu.addButton(Lang.send(p, new String[] {"BOW III x1 "+hasGold(gold,20),"ЛУК III x1 " + hasGold(gold,20)}), new ButtonResponse() {
			public void onResponse(Player player, Button button) {
				Item i3 = Item.get(Item.BOW);
				i3.addEnchantment(Enchantment.getEnchantment(Enchantment.ID_BOW_POWER).setLevel(2));
				i3.addEnchantment(Enchantment.getEnchantment(Enchantment.ID_BOW_KNOCKBACK).setLevel(1));
				i3.addEnchantment(Enchantment.getEnchantment(Enchantment.ID_BOW_FLAME).setLevel(1));
				i3.addEnchantment(Enchantment.getEnchantment(Enchantment.ID_BOW_INFINITY).setLevel(1));
				buyItem(p,20,goldItem,i3,bowMenu);
			}
		});
		bowMenu.addButton(Lang.send(p, new String[]{"ARROW x1 "+hasSilver(silver,3),"СТРЕЛА x1 " + hasSilver(silver,3)}), new ButtonResponse() {
			public void onResponse(Player player, Button button) {
				buyItem(p,3,ironItem,Item.get(Item.ARROW),bowMenu);
			}
		});
		
		
		
		
		SimpleFormMenu pickaxeMenu = new SimpleFormMenu(Lang.send(p, new String[] {"&l&ePICKAXES","&l&eКИРКИ"}), Lang.send(p, new String[] {
				"&l&6BRONZE: &b" + String.valueOf(bronz) + "\n&l&fSILVER: &b" + String.valueOf(silver) + "\n&l&eGOLD: &b"+String.valueOf(gold),
				"&l&6БРОНЗА: &b" + String.valueOf(bronz) + "\n&l&fЖЕЛЕЗО: &b" + String.valueOf(silver) + "\n&l&eЗОЛОТО: &b"+String.valueOf(gold)
		}));
		pickaxeMenu.addButton(Lang.send(p, new String[] {"WOODEN PICKAXE x1 "+hasBronz(bronz,4),"ДЕРЕВЯННАЯ КИРКА x1 "+hasBronz(bronz,4)}), new ButtonResponse() {
			public void onResponse(Player player, Button button) {
				buyItem(p,4,bronzItem,Item.get(Item.WOODEN_PICKAXE),pickaxeMenu);
			}
		});
		pickaxeMenu.addButton(Lang.send(p, new String[] {"STONE PICKAXE x1 "+hasSilver(silver,4),"КАМЕННАЯ КИРКА x1 "+hasSilver(silver,4)}), new ButtonResponse() {
			public void onResponse(Player player, Button button) {
				buyItem(p,4,ironItem,Item.get(Item.STONE_PICKAXE),pickaxeMenu);
			}
		});
		pickaxeMenu.addButton(Lang.send(p, new String[] {"IRON PICKAXE x1 "+hasGold(gold,2),"ЖЕЛЕЗНАЯ КИРКА x1 "+hasGold(gold,2)}), new ButtonResponse() {
			public void onResponse(Player player, Button button) {
				buyItem(p,2,goldItem,Item.get(Item.IRON_PICKAXE),pickaxeMenu);
			}
		});
		
		
		
		
		SimpleFormMenu foodMenu = new SimpleFormMenu(Lang.send(p, new String[] {"&l&eFOOD","&l&eЕДА"}), Lang.send(p, new String[] {
				"&l&6BRONZE: &b" + String.valueOf(bronz) + "\n&l&fSILVER: &b" + String.valueOf(silver) + "\n&l&eGOLD: &b"+String.valueOf(gold),
				"&l&6БРОНЗА: &b" + String.valueOf(bronz) + "\n&l&fЖЕЛЕЗО: &b" + String.valueOf(silver) + "\n&l&eЗОЛОТО: &b"+String.valueOf(gold)
		}));
		foodMenu.addButton(Lang.send(p, new String[] {"APPLE x1 " + hasBronz(bronz,1),"ЯБЛОКО x1 " + hasBronz(bronz,1)}), new ButtonResponse() {
			public void onResponse(Player player, Button button) {
				buyItem(p,1,bronzItem,Item.get(Item.APPLE),foodMenu);
			}
		});
		foodMenu.addButton(Lang.send(p, new String[] {"APPLE x16 " + hasBronz(bronz,16),"ЯБЛОКО x16 " + hasBronz(bronz,16)}), new ButtonResponse() {
			public void onResponse(Player player, Button button) {
				buyItem(p,16,bronzItem,Item.get(Item.APPLE,0,16),foodMenu);
			}
		});
		foodMenu.addButton(Lang.send(p, new String[] {"CHICKEN x1 " + hasBronz(bronz,4),"КУРИЦА x1 " + hasBronz(bronz,4)}), new ButtonResponse() {
			public void onResponse(Player player, Button button) {
				buyItem(p,4,bronzItem,Item.get(Item.COOKED_CHICKEN),foodMenu);
			}
		});
		foodMenu.addButton(Lang.send(p, new String[] {"CHICKEN x16 " + hasBronz(bronz,64),"КУРИЦА x16 " + hasBronz(bronz,64)}), new ButtonResponse() {
			public void onResponse(Player player, Button button) {
				buyItem(p,64,bronzItem,Item.get(Item.COOKED_CHICKEN,0,16),foodMenu);
			}
		});
		foodMenu.addButton(Lang.send(p, new String[] {"CAKE x1 " + hasSilver(silver,1),"ТОРТИК x1 " + hasSilver(silver,1)}), new ButtonResponse() {
			public void onResponse(Player player, Button button) {
				buyItem(p,1,ironItem,Item.get(Item.COOKED_CHICKEN),foodMenu);
			}
		});
		
		
		
		
		
		SimpleFormMenu potionMenu = new SimpleFormMenu(Lang.send(p, new String[] {"&l&ePOTIONS","&l&eЗЕЛЬЯ"}), Lang.send(p, new String[] {
				"&l&6BRONZE: &b" + String.valueOf(bronz) + "\n&l&fSILVER: &b" + String.valueOf(silver) + "\n&l&eGOLD: &b"+String.valueOf(gold),
				"&l&6БРОНЗА: &b" + String.valueOf(bronz) + "\n&l&fЖЕЛЕЗО: &b" + String.valueOf(silver) + "\n&l&eЗОЛОТО: &b"+String.valueOf(gold)
		}));
		potionMenu.addButton(Lang.send(p, new String[] {"INSTANT HEALTH I x1 " + hasGold(gold,1),"РЕГЕНЕРАЦИЯ I x1 "+hasGold(gold,1)}), new ButtonResponse() {
			public void onResponse(Player player, Button button) {
				Item potion = Item.get(Item.POTION, ItemPotion.INSTANT_HEALTH,1);
				buyItem(p,1,goldItem,potion,potionMenu);
			}
		});
		potionMenu.addButton(Lang.send(p, new String[] {"INSTANT HEALTH II x1 " + hasGold(gold,3),"РЕГЕНЕРАЦИЯ II x1 "+hasGold(gold,3)}), new ButtonResponse() {
			public void onResponse(Player player, Button button) {
				Item potion = Item.get(Item.POTION, ItemPotion.INSTANT_HEALTH_II,1);
				buyItem(p,3,goldItem,potion,potionMenu);
			}
		});
		potionMenu.addButton(Lang.send(p, new String[] {"SPEED II x1 " + hasGold(gold,4),"СКОРОСТЬ II x1 "+hasGold(gold,4)}), new ButtonResponse() {
			public void onResponse(Player player, Button button) {
				Item potion = Item.get(Item.POTION, ItemPotion.SPEED_II,1);
				buyItem(p,4,goldItem,potion,potionMenu);
			}
		});
		potionMenu.addButton(Lang.send(p, new String[] {"STRENGTH II x1 " + hasGold(gold,4),"СИЛА II x1 "+hasGold(gold,4)}), new ButtonResponse() {
			public void onResponse(Player player, Button button) {
				Item potion = Item.get(Item.POTION, ItemPotion.STRENGTH_II,1);
				buyItem(p,4,goldItem,potion,potionMenu);
			}
		});
		
		
		
		
		
		SimpleFormMenu chestMenu = new SimpleFormMenu(Lang.send(p, new String[] {"&l&eCHESTS","&l&eСУНДУКИ"}), Lang.send(p, new String[] {
				"&l&6BRONZE: &b" + String.valueOf(bronz) + "\n&l&fSILVER: &b" + String.valueOf(silver) + "\n&l&eGOLD: &b"+String.valueOf(gold),
				"&l&6БРОНЗА: &b" + String.valueOf(bronz) + "\n&l&fЖЕЛЕЗО: &b" + String.valueOf(silver) + "\n&l&eЗОЛОТО: &b"+String.valueOf(gold)
		}));
		chestMenu.addButton(Lang.send(p,new String[] {"LADDER x1 " + hasBronz(bronz,1),"ЛЕСТНИЦА x1 " + hasBronz(bronz,1)}), new ButtonResponse() {
			public void onResponse(Player player, Button button) {
				buyItem(p,1,bronzItem,Item.get(Item.LADDER),chestMenu);
			}
		});
		chestMenu.addButton(Lang.send(p,new String[] {"COBWEB x1 " + hasBronz(bronz,16),"ПАУТИНКА x1 " + hasBronz(bronz,16)}), new ButtonResponse() {
			public void onResponse(Player player, Button button) {
				buyItem(p,16,bronzItem,Item.get(Item.COBWEB),chestMenu);
			}
		});
		chestMenu.addButton(Lang.send(p,new String[] {"CHEST x1 " + hasSilver(silver,1),"СУНДУК x1 "+hasSilver(silver,1)}), new ButtonResponse() {
			public void onResponse(Player player, Button button) {
				buyItem(p,1,ironItem,Item.get(Item.CHEST),chestMenu);
			}
		});
		
		
		
		
		SimpleFormMenu specialMenu = new SimpleFormMenu(Lang.send(p, new String[] {"&l&eSPECIAL ITEMS","&l&eСПЕЦИАЛЬНЫЕ ПРЕДМЕТЫ"}), Lang.send(p, new String[] {
				"&l&6BRONZE: &b" + String.valueOf(bronz) + "\n&l&fSILVER: &b" + String.valueOf(silver) + "\n&l&eGOLD: &b"+String.valueOf(gold),
				"&l&6БРОНЗА: &b" + String.valueOf(bronz) + "\n&l&fЖЕЛЕЗО: &b" + String.valueOf(silver) + "\n&l&eЗОЛОТО: &b"+String.valueOf(gold)
		}));
		specialMenu.addButton(Lang.send(p,new String[] {"BRIDGE BUILDER x1 " + hasBronz(bronz,64),"АВТОМОСТ x1 " + hasBronz(bronz,64)}), new ButtonResponse() {
			public void onResponse(Player player, Button button) {
				Item bridge = Item.get(Item.PRISMARINE_CRYSTALS,0,1).setCustomName("§6Bridge Builder");
				buyItem(p,64,bronzItem,bridge,specialMenu);
			}
		});
		specialMenu.addButton(Lang.send(p,new String[] {"BLIND TRAP x1 " + hasSilver(silver,10),"СЛЕПОВАЯ ЛОВУШКА x1 " + hasSilver(silver,10)}), new ButtonResponse() {
			public void onResponse(Player player, Button button) {
				Item bridge = Item.get(Item.CARPET,14,1).setCustomName("§eBlinding Trap");
				buyItem(p,10,ironItem,bridge,specialMenu);
			}
		});
		specialMenu.addButton(Lang.send(p,new String[] {"TELEPORT STICK x1 " + hasSilver(silver,20),"ТЕЛЕПОРТЕР НА СПАВН x1 " + hasSilver(silver,20)}), new ButtonResponse() {
			public void onResponse(Player player, Button button) {
				Item bridge = Item.get(Item.STICK,0,1).setCustomName("§6Teleport to base");
				buyItem(p,20,ironItem,bridge,specialMenu);
			}
		});
		specialMenu.addButton(Lang.send(p,new String[] {"RESCUE PLATFORM x1 " + hasGold(gold,7),"ПАСАТЕЛЬНАЯ ПЛАТФОРМА x1 " + hasGold(gold,7)}), new ButtonResponse() {
			public void onResponse(Player player, Button button) {
				Item bridge = Item.get(Item.SLIME_BLOCK,0,1).setCustomName("§cRescue Platform");
				buyItem(p,7,goldItem,bridge,specialMenu);
			}
		});
		specialMenu.addButton(Lang.send(p,new String[] {"ENDERPEARL x1 " + hasGold(gold,13),"ЭНДЕРЖЕМЧУГ x1 " + hasGold(gold,13)}), new ButtonResponse() {
			public void onResponse(Player player, Button button) {
				Item bridge = Item.get(Item.ENDER_PEARL,0,1);
				buyItem(p,13,goldItem,bridge,specialMenu);
			}
		});
		
		
		
		
		mainMenu.addButton(Lang.send(p, new String[] {"&l&eBLOCKS","&l&eБЛОКИ"}), new ButtonResponse() {
			@Override
			public void onResponse(Player player, Button button) {
				blockMenu.show(p);
				
			}
		});
		mainMenu.addButton(Lang.send(p, new String[] {"&l&2WEAPONS","&l&2ОРУЖИЯ"}), new ButtonResponse() {
			public void onResponse(Player player, Button button) {
				swordsMenu.show(p);
			}
		});
		mainMenu.addButton(Lang.send(p, new String[] {"&l&4BOWS","&l&4ЛУКИ"}), new ButtonResponse() {
			public void onResponse(Player player, Button button) {
				bowMenu.show(p);
			}
		});
		mainMenu.addButton(Lang.send(p, new String[] {"&l&9ARMORY","&l&9БРОНЯ"}), new ButtonResponse() {
			public void onResponse(Player player, Button button) {
				armorMenu.show(p);
			}
		});
		mainMenu.addButton(Lang.send(p, new String[] {"&l&dPICKAXES","&l&dКИРКИ"}), new ButtonResponse() {
			public void onResponse(Player player, Button button) {
				pickaxeMenu.show(p);
			}
		});
		mainMenu.addButton(Lang.send(p, new String[] {"&l&6POTIONS","&l&6ЗЕЛЬЯ"}), new ButtonResponse() {
			public void onResponse(Player player, Button button) {
				potionMenu.show(p);
			}
		});
		mainMenu.addButton(Lang.send(p, new String[] {"&l&cFOOD","&l&cЕДА"}), new ButtonResponse() {
			public void onResponse(Player player, Button button) {
				foodMenu.show(p);
			}
		});
		mainMenu.addButton(Lang.send(p, new String[] {"&l&fCHESTS","&l&fСУНДУКИ"}), new ButtonResponse() {
			public void onResponse(Player player, Button button) {
				chestMenu.show(p);
			}
		});
		mainMenu.addButton(Lang.send(p, new String[] {"&l&bSPECIAL ITEMS","&l&bСПЕЦИАЛЬНЫЕ ВЕЩИ"}), new ButtonResponse() {
			public void onResponse(Player player, Button button) {
				specialMenu.show(p);
			}
		});
		
		
		mainMenu.show(p);
	}
	
	public String hasBronz(int bronz, int price) {
		return bronz >= price ? "§a"+String.valueOf(price) + " §rBRONZE" : "§c"+String.valueOf(price) + " §rBRONZE ";
	}
	
	public String hasSilver(int silver, int price) {
		return silver >= price ? "§a"+String.valueOf(price) + " §rSILVER" : "§c"+String.valueOf(price) + " §rSILVER";
	}
	
	public String hasGold(int gold, int price) {
		return gold >= price ? "§a"+String.valueOf(price) + " §rGOLD" : "§c"+String.valueOf(price) + " §rGOLD";
	}
	
	
	public void buyItem(Player player, int price, Item price2, Item result, SimpleFormMenu menu) {
		Inventory inv = player.getInventory();
		Item item = new Item(price2.getId(),price2.getDamage(),price);
		if(inv.contains(item)) {
			inv.removeItem(item);
			inv.addItem(result);
			menu.show(player);
		}
	}
	
	public void buyItem(Player p, Item target,Item price, SimpleFormMenu menu) {
		Inventory inv = p.getInventory();
		if(inv.contains(price)) {
			inv.removeItem(price);
			inv.addItem(target);
			menu.show(p);
			//p.getServer().getLogger().info("Bought "+target.getId()+":"+target.getDamage()+":"+target.getCount()+ " for "+price.getId() + ":"+price.getDamage()+":"+price.getCount());
			return;
		}
	}

}

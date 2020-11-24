package net.novaplay.bedwars.arena.shop;

import cn.nukkit.Player;
import cn.nukkit.inventory.Inventory;
import cn.nukkit.item.Item;
import cn.nukkit.item.ItemPotion;
import cn.nukkit.item.enchantment.Enchantment;
import net.novaplay.bedwars.BedWars;
import net.novaplay.bedwars.arena.material.MaterialArena;
import net.novaplay.core.lang.Lang;
import ru.ragnok123.menuAPI.form.impl.SimpleFormMenu;
import ru.ragnok123.menuAPI.form.impl.elements.Button;
import ru.ragnok123.menuAPI.form.impl.response.ButtonResponse;

public class MaterialShop implements Shop {
	
	public MaterialArena arena;
	
	public MaterialShop(MaterialArena arena) {
		this.arena = arena;
	}
	
	public void openShop(Player player) {
		int resources = BedWars.getPlayer(player.getName()).getGameData().resources;
		openShop(player,resources);
	}
	
	public void openShop(Player p, int resources) {
		
		SimpleFormMenu mainMenu = new SimpleFormMenu(Lang.send(p, new String[] {"&l&eSHOP","&l&eМАГАЗИН"}), "");
		ButtonResponse back = new ButtonResponse() {
			public void onResponse(Player player, Button button) {
				mainMenu.show(p);
			}
		};
		
		
		
		SimpleFormMenu blockMenu = new SimpleFormMenu(Lang.send(p, new String[] {"&l&eBLOCKS","&l&eБЛОКИ"}), Lang.send(p, new String[] {
				"&l&fRESOURCES: &b" + String.valueOf(resources),
				"&l&fРЕСУРСЫ: &b" + String.valueOf(resources)
		}));
		blockMenu.addButton(Lang.send(p, new String[] {"SANDSTONE x2 "+hasResource(resources,3), "ПЕСОЧНЫЙ КАМЕНЬ x2 "+hasResource(resources,3)}), new ButtonResponse() {
			public void onResponse(Player player, Button button) {
				buyItem(p,3,Item.get(Item.SANDSTONE,0,2),blockMenu);
			}
		});
		blockMenu.addButton(Lang.send(p, new String[] {"SANDSTONE x16 "+hasResource(resources,24), "ПЕСОЧНЫЙ КАМЕНЬ x16 "+hasResource(resources,24)}), new ButtonResponse() {
			public void onResponse(Player player, Button button) {
				buyItem(p,24,Item.get(Item.SANDSTONE,0,16),blockMenu);
			}
		});
		blockMenu.addButton(Lang.send(p, new String[] {"ENDSTONE x1 | Price: "+hasResource(resources,8), "ЭНДЕР КАМЕНЬ x1 | Цена: "+hasResource(resources,8)}), new ButtonResponse() {
			public void onResponse(Player player, Button button) {
				buyItem(p,8,Item.get(Item.END_STONE,0,1),blockMenu);
			}
		});
		blockMenu.addButton(Lang.send(p, new String[] {"&l&cBACK", "&l&cНАЗАД"}), back);
		
		
		
		
		
		SimpleFormMenu swordsMenu = new SimpleFormMenu(Lang.send(p, new String[] {"&l&eWEAPONS","&l&eОРУЖИЯ"}), Lang.send(p, new String[] {
				"&l&fRESOURCES: &b" + String.valueOf(resources),
				"&l&fРЕСУРСЫ: &b" + String.valueOf(resources)
		}));
		swordsMenu.addButton(Lang.send(p, new String[] {"STICK x1 "+hasResource(resources,20), "ПАЛКА x1 "+hasResource(resources,20)}), new ButtonResponse() {
			public void onResponse(Player player, Button button) {
				Item stick = Item.get(Item.STICK);
				stick.addEnchantment(Enchantment.getEnchantment(Enchantment.ID_KNOCKBACK).setLevel(2));
				buyItem(p,20,stick,blockMenu);
			}
		});
		swordsMenu.addButton(Lang.send(p, new String[] {"STONE SWORD x1 "+hasResource(resources,25), "КАМЕННЫЙ МЕЧ x1 " + hasResource(resources,25)}), new ButtonResponse() {
			public void onResponse(Player player, Button button) {
				buyItem(p,25,Item.get(Item.STONE_SWORD,0,1),swordsMenu);
			}
		});
		swordsMenu.addButton(Lang.send(p, new String[] {"IRON SWORD x1 "+hasResource(resources,50),"ЖЕЛЕЗНЫЙ МЕЧ x1 "+hasResource(resources,50)}), new ButtonResponse() {
			public void onResponse(Player player, Button Button) {
				buyItem(p,50,Item.get(Item.IRON_SWORD,0,1),swordsMenu);
			}
		});
		swordsMenu.addButton(Lang.send(p, new String[] {"DIAMOND SWORD x1 " + hasResource(resources,100),"АЛМАЗНЫЙ МЕЧ x1 " + hasResource(resources,100)}), new ButtonResponse() {
			public void onResponse(Player player, Button button) {
				buyItem(p,100,Item.get(Item.DIAMOND_SWORD,0,1),swordsMenu);
			}
		});
		
	
		
		
		
		SimpleFormMenu armorMenu = new SimpleFormMenu(Lang.send(p, new String[] {"&l&eARMORY","&l&eБРОНЯ"}), Lang.send(p, new String[] {
				"&l&fRESOURCES: &b" + String.valueOf(resources),
				"&l&fРЕСУРСЫ: &b" + String.valueOf(resources)
		}));
		armorMenu.addButton(Lang.send(p, new String[] {"LEATHER CAP x1 " + hasResource(resources,5), "КОЖАННЫЙ ШЛЕМ x1 " + hasResource(resources,5)}), new ButtonResponse() {
			public void onResponse(Player player, Button button) {
				buyItem(p,5,Item.get(Item.LEATHER_CAP),armorMenu);
			}
		});
		armorMenu.addButton(Lang.send(p, new String[] {"LEATHER LEGGINGS x1 " + hasResource(resources,5), "КОЖАННЫЕ ШТАНЫ x1 " + hasResource(resources,5)}), new ButtonResponse() {
			public void onResponse(Player player, Button button) {
				buyItem(p,5,Item.get(Item.LEATHER_PANTS),armorMenu);
			}
		});
		armorMenu.addButton(Lang.send(p, new String[] {"LEATHER BOOTS x1 " + hasResource(resources,5), "КОЖАННЫЕ БОТИНКИ x1 " + hasResource(resources,5)}), new ButtonResponse() {
			public void onResponse(Player player, Button button) {
				buyItem(p,5,Item.get(Item.LEATHER_BOOTS),armorMenu);
			}
		});
		armorMenu.addButton(Lang.send(p, new String[] {"LEATHER CHESTPLATE x1 " + hasResource(resources,50), "КОЖАННАЯ БРОНЯ x1 " + hasResource(resources,50)}), new ButtonResponse() {
			public void onResponse(Player player, Button button) {
				buyItem(p,50,Item.get(Item.LEATHER_TUNIC),armorMenu);
			}
		});
		armorMenu.addButton(Lang.send(p, new String[] {"CHAIN CHESTPLATE x1 " + hasResource(resources,100), "КОЛЬЧУЖНАЯ БРОНЯ x1 " + hasResource(resources,100)}), new ButtonResponse() {
			public void onResponse(Player player, Button button) {
				buyItem(p,100,Item.get(Item.CHAIN_CHESTPLATE),armorMenu);
			}
		});
		armorMenu.addButton(Lang.send(p, new String[] {"IRON CHESTPLATE x1 " + hasResource(resources,150), "ЖЕЛЕЗНАЯ БРОНЯ x1 " + hasResource(resources,150)}), new ButtonResponse() {
			public void onResponse(Player player, Button button) {
				buyItem(p,150,Item.get(Item.IRON_CHESTPLATE),armorMenu);
			}
		});
		armorMenu.addButton(Lang.send(p, new String[] {"DIAMOND CHESTPLATE x1 " + hasResource(resources,200), "АЛМАЗНАЯ БРОНЯ x1 " + hasResource(resources,200)}), new ButtonResponse() {
			public void onResponse(Player player, Button button) {
				buyItem(p,200,Item.get(Item.DIAMOND_CHESTPLATE),armorMenu);
			}
		});
		
		
		
		
		
		SimpleFormMenu bowMenu = new SimpleFormMenu(Lang.send(p, new String[] {"&l&eBOWS","&l&eЛУКИ"}), Lang.send(p, new String[] {
				"&l&fRESOURCES: &b" + String.valueOf(resources),
				"&l&fРЕСУРСЫ: &b" + String.valueOf(resources)
		}));
		bowMenu.addButton(Lang.send(p, new String[] {"BOW I x1 "+hasResource(resources,150),"ЛУК I x1 " + hasResource(resources,150)}), new ButtonResponse() {
			public void onResponse(Player player, Button button) {
				Item i1 = Item.get(Item.BOW);
				i1.addEnchantment(Enchantment.getEnchantment(Enchantment.ID_BOW_POWER).setLevel(1));
				i1.addEnchantment(Enchantment.getEnchantment(Enchantment.ID_BOW_INFINITY).setLevel(1));
				buyItem(p,150,i1,bowMenu);
			}
		});
		bowMenu.addButton(Lang.send(p, new String[] {"BOW II x1 "+hasResource(resources,250),"ЛУК II x1 " + hasResource(resources,250)}), new ButtonResponse() {
			public void onResponse(Player player, Button button) {
				Item i2 = Item.get(Item.BOW);
				i2.addEnchantment(Enchantment.getEnchantment(Enchantment.ID_BOW_POWER).setLevel(2));
				i2.addEnchantment(Enchantment.getEnchantment(Enchantment.ID_BOW_KNOCKBACK).setLevel(1));
				i2.addEnchantment(Enchantment.getEnchantment(Enchantment.ID_BOW_INFINITY).setLevel(1));
				buyItem(p,250,i2,bowMenu);
			}
		});
		bowMenu.addButton(Lang.send(p, new String[] {"BOW III x1 "+hasResource(resources,450),"ЛУК III x1 " + hasResource(resources,450)}), new ButtonResponse() {
			public void onResponse(Player player, Button button) {
				Item i3 = Item.get(Item.BOW);
				i3.addEnchantment(Enchantment.getEnchantment(Enchantment.ID_BOW_POWER).setLevel(2));
				i3.addEnchantment(Enchantment.getEnchantment(Enchantment.ID_BOW_KNOCKBACK).setLevel(1));
				i3.addEnchantment(Enchantment.getEnchantment(Enchantment.ID_BOW_FLAME).setLevel(1));
				i3.addEnchantment(Enchantment.getEnchantment(Enchantment.ID_BOW_INFINITY).setLevel(1));
				buyItem(p,450,i3,bowMenu);
			}
		});
		bowMenu.addButton(Lang.send(p, new String[]{"ARROW x1 "+hasResource(resources,25),"СТРЕЛА x1 " + hasResource(resources,250)}), new ButtonResponse() {
			public void onResponse(Player player, Button button) {
				buyItem(p,25,Item.get(Item.ARROW),bowMenu);
			}
		});
		
		
		
		
		SimpleFormMenu pickaxeMenu = new SimpleFormMenu(Lang.send(p, new String[] {"&l&ePICKAXES","&l&eКИРКИ"}), Lang.send(p, new String[] {
				"&l&fRESOURCES: &b" + String.valueOf(resources),
				"&l&fРЕСУРСЫ: &b" + String.valueOf(resources)
		}));
		pickaxeMenu.addButton(Lang.send(p, new String[] {"WOODEN PICKAXE x1 "+hasResource(resources, 25),"ДЕРЕВЯННАЯ КИРКА x1 "+hasResource(resources,25)}), new ButtonResponse() {
			public void onResponse(Player player, Button button) {
				buyItem(p,25,Item.get(Item.WOODEN_PICKAXE),pickaxeMenu);
			}
		});
		pickaxeMenu.addButton(Lang.send(p, new String[] {"STONE PICKAXE x1 "+hasResource(resources,50),"КАМЕННАЯ КИРКА x1 "+hasResource(resources,50)}), new ButtonResponse() {
			public void onResponse(Player player, Button button) {
				buyItem(p,50,Item.get(Item.STONE_PICKAXE),pickaxeMenu);
			}
		});
		pickaxeMenu.addButton(Lang.send(p, new String[] {"IRON PICKAXE x1 "+hasResource(resources,100),"ЖЕЛЕЗНАЯ КИРКА x1 "+hasResource(resources,100)}), new ButtonResponse() {
			public void onResponse(Player player, Button button) {
				buyItem(p,100,Item.get(Item.IRON_PICKAXE),pickaxeMenu);
			}
		});
		
		
		
		
		SimpleFormMenu foodMenu = new SimpleFormMenu(Lang.send(p, new String[] {"&l&eFOOD","&l&eЕДА"}), Lang.send(p, new String[] {
				"&l&fRESOURCES: &b" + String.valueOf(resources),
				"&l&fРЕСУРСЫ: &b" + String.valueOf(resources)
		}));
		foodMenu.addButton(Lang.send(p, new String[] {"APPLE x1 " + hasResource(resources,2),"ЯБЛОКО x1 " + hasResource(resources,2)}), new ButtonResponse() {
			public void onResponse(Player player, Button button) {
				buyItem(p,2,Item.get(Item.APPLE),foodMenu);
			}
		});
		foodMenu.addButton(Lang.send(p, new String[] {"APPLE x16 " + hasResource(resources,40),"ЯБЛОКО x16 " + hasResource(resources,40)}), new ButtonResponse() {
			public void onResponse(Player player, Button button) {
				buyItem(p,40,Item.get(Item.APPLE,0,16),foodMenu);
			}
		});
		foodMenu.addButton(Lang.send(p, new String[] {"CHICKEN x1 " + hasResource(resources,4),"КУРИЦА x1 " + hasResource(resources,4)}), new ButtonResponse() {
			public void onResponse(Player player, Button button) {
				buyItem(p,4,Item.get(Item.COOKED_CHICKEN),foodMenu);
			}
		});
		foodMenu.addButton(Lang.send(p, new String[] {"CHICKEN x16 " + hasResource(resources,60),"КУРИЦА x16 " + hasResource(resources,60)}), new ButtonResponse() {
			public void onResponse(Player player, Button button) {
				buyItem(p,60,Item.get(Item.COOKED_CHICKEN,0,16),foodMenu);
			}
		});
		foodMenu.addButton(Lang.send(p, new String[] {"CAKE x1 " + hasResource(resources,80),"ТОРТИК x1 " + hasResource(resources,80)}), new ButtonResponse() {
			public void onResponse(Player player, Button button) {
				buyItem(p,80,Item.get(Item.CAKE),foodMenu);
			}
		});
		
		
		
		
		
		SimpleFormMenu potionMenu = new SimpleFormMenu(Lang.send(p, new String[] {"&l&ePOTIONS","&l&eЗЕЛЬЯ"}), Lang.send(p, new String[] {
				"&l&fRESOURCES: &b" + String.valueOf(resources),
				"&l&fРЕСУРСЫ: &b" + String.valueOf(resources)
		}));
		potionMenu.addButton(Lang.send(p, new String[] {"INSTANT HEALTH I x1 " + hasResource(resources,125),"РЕГЕНЕРАЦИЯ I x1 "+hasResource(resources,125)}), new ButtonResponse() {
			public void onResponse(Player player, Button button) {
				Item potion = Item.get(Item.POTION, ItemPotion.INSTANT_HEALTH,1);
				buyItem(p,125,potion,potionMenu);
			}
		});
		potionMenu.addButton(Lang.send(p, new String[] {"INSTANT HEALTH II x1 " + hasResource(resources,200),"РЕГЕНЕРАЦИЯ II x1 "+hasResource(resources,200)}), new ButtonResponse() {
			public void onResponse(Player player, Button button) {
				Item potion = Item.get(Item.POTION, ItemPotion.INSTANT_HEALTH_II,1);
				buyItem(p,200,potion,potionMenu);
			}
		});
		potionMenu.addButton(Lang.send(p, new String[] {"SPEED II x1 " + hasResource(resources,400),"СКОРОСТЬ II x1 "+hasResource(resources,400)}), new ButtonResponse() {
			public void onResponse(Player player, Button button) {
				Item potion = Item.get(Item.POTION, ItemPotion.SPEED_II,1);
				buyItem(p,400,potion,potionMenu);
			}
		});
		potionMenu.addButton(Lang.send(p, new String[] {"STRENGTH II x1 " + hasResource(resources,500),"СИЛА II x1 "+hasResource(resources,500)}), new ButtonResponse() {
			public void onResponse(Player player, Button button) {
				Item potion = Item.get(Item.POTION, ItemPotion.STRENGTH_II,1);
				buyItem(p,500,potion,potionMenu);
			}
		});
		
		
		
		
		
		SimpleFormMenu chestMenu = new SimpleFormMenu(Lang.send(p, new String[] {"&l&eCHESTS","&l&eСУНДУКИ"}), Lang.send(p, new String[] {
				"&l&fRESOURCES: &b" + String.valueOf(resources),
				"&l&fРЕСУРСЫ: &b" + String.valueOf(resources)
		}));
		chestMenu.addButton(Lang.send(p,new String[] {"LADDER x1 " + hasResource(resources,5),"ЛЕСТНИЦА x1 " + hasResource(resources,5)}), new ButtonResponse() {
			public void onResponse(Player player, Button button) {
				buyItem(p,15,Item.get(Item.LADDER),chestMenu);
			}
		});
		chestMenu.addButton(Lang.send(p,new String[] {"COBWEB x1 " + hasResource(resources,30),"ПАУТИНКА x1 " + hasResource(resources,30)}), new ButtonResponse() {
			public void onResponse(Player player, Button button) {
				buyItem(p,30,Item.get(Item.COBWEB),chestMenu);
			}
		});
		chestMenu.addButton(Lang.send(p,new String[] {"CHEST x1 " + hasResource(resources,75),"СУНДУК x1 "+hasResource(resources,75)}), new ButtonResponse() {
			public void onResponse(Player player, Button button) {
				buyItem(p,75,Item.get(Item.CHEST),chestMenu);
			}
		});
		
		
		
		
		SimpleFormMenu specialMenu = new SimpleFormMenu(Lang.send(p, new String[] {"&l&eSPECIAL ITEMS","&l&eСПЕЦИАЛЬНЫЕ ПРЕДМЕТЫ"}),Lang.send(p, new String[] {
				"&l&fRESOURCES: &b" + String.valueOf(resources),
				"&l&fРЕСУРСЫ: &b" + String.valueOf(resources)
		}));
		specialMenu.addButton(Lang.send(p,new String[] {"BRIDGE BUILDER x1 " + hasResource(resources,50),"АВТОМОСТ x1 " + hasResource(resources,50)}), new ButtonResponse() {
			public void onResponse(Player player, Button button) {
				Item bridge = Item.get(Item.PRISMARINE_CRYSTALS,0,1).setCustomName("§6Bridge Builder");
				buyItem(p,50,bridge,specialMenu);
			}
		});
		specialMenu.addButton(Lang.send(p,new String[] {"BLIND TRAP x1 " + hasResource(resources,120),"СЛЕПОВАЯ ЛОВУШКА x1 " + hasResource(resources,120)}), new ButtonResponse() {
			public void onResponse(Player player, Button button) {
				Item bridge = Item.get(Item.CARPET,14,1).setCustomName("§eBlinding Trap");
				buyItem(p,120,bridge,specialMenu);
			}
		});
		specialMenu.addButton(Lang.send(p,new String[] {"TELEPORT STICK x1 " + hasResource(resources,100),"ТЕЛЕПОРТЕР НА СПАВН x1 " + hasResource(resources,100)}), new ButtonResponse() {
			public void onResponse(Player player, Button button) {
				Item bridge = Item.get(Item.STICK,0,1).setCustomName("§6Teleport to base");
				buyItem(p,100,bridge,specialMenu);
			}
		});
		specialMenu.addButton(Lang.send(p,new String[] {"RESCUE PLATFORM x1 " + hasResource(resources,300),"ПАСАТЕЛЬНАЯ ПЛАТФОРМА x1 " + hasResource(resources,300)}), new ButtonResponse() {
			public void onResponse(Player player, Button button) {
				Item bridge = Item.get(Item.SLIME_BLOCK,0,1).setCustomName("§cRescue Platform");
				buyItem(p,300,bridge,specialMenu);
			}
		});
		specialMenu.addButton(Lang.send(p,new String[] {"ENDERPEARL x1 " + hasResource(resources,500),"ЭНДЕРЖЕМЧУГ x1 " + hasResource(resources,500)}), new ButtonResponse() {
			public void onResponse(Player player, Button button) {
				Item bridge = Item.get(Item.ENDER_PEARL,0,1);
				buyItem(p,500,bridge,specialMenu);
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
	
	public String hasResource(int res, int price) {
		return res >= price ? "§a"+String.valueOf(price) + " §rRESOURCES" : "§c"+String.valueOf(price) + " §rRESOURCES ";
	}
	
	
	public void buyItem(Player p, int price, Item target, SimpleFormMenu menu) {
		Inventory inv = p.getInventory();
		if(BedWars.getPlayer(p.getName()).getGameData().resources >= price) {
			inv.addItem(target);
			BedWars.getPlayer(p.getName()).getGameData().resources -= price;
			menu.show(p);
			return;	
		}
	}

}

package net.novaplay.bedwars.arena.shop.old;

import net.novaplay.bedwars.*;
import net.novaplay.bedwars.arena.Arena;
import net.novaplay.core.*;
import net.novaplay.core.lang.Lang;
import net.novaplay.core.player.NPlayer;
import ru.ragnok123.menuAPI.inventory.InventoryCategory;
import ru.ragnok123.menuAPI.inventory.InventoryMenu;
import ru.ragnok123.menuAPI.inventory.item.ItemClick;
import ru.ragnok123.menuAPI.inventory.item.ItemData;

import java.util.ArrayList;
import java.util.HashMap;

import cn.nukkit.Player;
import cn.nukkit.inventory.Inventory;
import cn.nukkit.item.Item;
import cn.nukkit.item.ItemPotion;
import cn.nukkit.item.enchantment.Enchantment;
import cn.nukkit.utils.TextFormat;

public class ShopManager {
	
	public Arena arena;
	
	private Item bronz = Item.get(Item.BRICK);
	private Item iron = Item.get(Item.IRON_INGOT);
	private Item gold = Item.get(Item.GOLD_INGOT);
	
	public ShopManager(Arena arena) {
		this.arena = arena;
	}
	
	public void createShop(Player p) {
		InventoryMenu menu = new InventoryMenu();
		
		
		InventoryCategory main = new InventoryCategory();
		InventoryCategory blocks = new InventoryCategory();
		InventoryCategory swords = new InventoryCategory();
		InventoryCategory armor = new InventoryCategory();
		InventoryCategory bows = new InventoryCategory();
		InventoryCategory pickaxes = new InventoryCategory();
		InventoryCategory food = new InventoryCategory();
		InventoryCategory potions = new InventoryCategory();
		InventoryCategory chests = new InventoryCategory();
		InventoryCategory specialItems = new InventoryCategory();
		
		
		main.addElement(0, new ItemData(Item.SANDSTONE,0,1,"§l§eBlocks"), new ItemClick() {
			@Override
			public void onClick(Player player, Item item) {
				menu.openCategory("blocks", player);
			}
		});
		main.addElement(1, new ItemData(Item.IRON_SWORD,0,1,"§l§eWeapons"), new ItemClick() {
			@Override
			public void onClick(Player player, Item item) {
				menu.openCategory("swords", player);
			}
		});
		main.addElement(2, new ItemData(Item.BOW,0,1,"§l§eBows"), new ItemClick() {
			@Override
			public void onClick(Player player, Item item) {
				menu.openCategory("bows", player);
			}
		});
		main.addElement(3, new ItemData(Item.DIAMOND_CHESTPLATE,0,1,"§l§eArmory"), new ItemClick() {
			@Override
			public void onClick(Player player, Item item) {
				menu.openCategory("armor", player);
			}
		});
		main.addElement(4, new ItemData(Item.GOLDEN_PICKAXE,0,1,"§l§ePickaxes"), new ItemClick() {
			@Override
			public void onClick(Player player, Item item) {
				menu.openCategory("pickaxes", player);
			}
		});
		main.addElement(5, new ItemData(Item.POTION,0,1,"§l§ePotions"), new ItemClick() {
			@Override
			public void onClick(Player player, Item item) {
				menu.openCategory("potions", player);
			}
		});
		main.addElement(6, new ItemData(Item.APPLE,0,1,"§l§eFood"), new ItemClick() {
			@Override
			public void onClick(Player player, Item item) {
				menu.openCategory("food", player);
			}
		});
		main.addElement(7, new ItemData(Item.CHEST,0,1,"§l§eChests"), new ItemClick() {
			@Override
			public void onClick(Player player, Item item) {
				menu.openCategory("chests", player);
			}
		});
		main.addElement(8, new ItemData(Item.TNT,0,1,"§l§eSpecial Items"), new ItemClick() {
			@Override
			public void onClick(Player player, Item item) {
				menu.openCategory("special_items", player);
			}
		});
		/**
		 * BLOCKS
		 */
		blocks.addElement(0,new ItemData(Item.SANDSTONE,0,2), new ItemClick() {
			public void onClick(Player p, Item i) {
				buyItem(p,1,bronz,i);
			}
		});
		blocks.addElement(1,new ItemData(Item.BRICK,0,1));
		blocks.addElement(2,new ItemData(Item.SANDSTONE,0,16), new ItemClick() {
			public void onClick(Player p, Item i) {
				buyItem(p,8,bronz,i);
			}
		});
		blocks.addElement(3,new ItemData(Item.BRICK,0,8));
		blocks.addElement(4,new ItemData(Item.END_STONE,0,1), new ItemClick() {
			public void onClick(Player p, Item i) {
				buyItem(p,7,bronz,i);
			}
		});
		blocks.addElement(5,new ItemData(Item.BRICK,0,7));
		
		/**
		 * SWORDS
		 */
		swords.addElement(0,new ItemData(Item.STICK,0,1), new ItemClick() {
			public void onClick(Player p, Item i) {
				Item stick = Item.get(Item.STICK);
				stick.addEnchantment(Enchantment.getEnchantment(Enchantment.ID_KNOCKBACK).setLevel(2));
				buyItem(p,8,bronz,stick);
			}
		});
		swords.addElement(1,new ItemData(Item.BRICK,0,8));
		swords.addElement(2,new ItemData(Item.STONE_SWORD), new ItemClick() {
			public void onClick(Player p, Item i) {
				buyItem(p,1,iron,i);
			}
		});
		swords.addElement(3,new ItemData(Item.IRON_INGOT));
		swords.addElement(4,new ItemData(Item.IRON_SWORD), new ItemClick() {
			public void onClick(Player p, Item i) {
				buyItem(p,3,iron,i);
			}
		});
		swords.addElement(5,new ItemData(Item.IRON_INGOT,0,3));
		swords.addElement(6,new ItemData(Item.DIAMOND_SWORD), new ItemClick() {
			public void onClick(Player p, Item i) {
				buyItem(p,5,gold,i);
			}
		});
		swords.addElement(7,new ItemData(Item.GOLD_INGOT,0,5));
		/**
		 * ARMOR
		 */
		armor.addElement(0, new ItemData(Item.LEATHER_CAP), new ItemClick() {
			public void onClick(Player p, Item i) {
				buyItem(p,1,bronz,i);
			}
		});
		armor.addElement(1, new ItemData(Item.BRICK));
		armor.addElement(2, new ItemData(Item.LEATHER_PANTS), new ItemClick() {
			public void onClick(Player p, Item i) {
				buyItem(p,1,bronz,i);
			}
		});
		armor.addElement(3, new ItemData(Item.BRICK));
		armor.addElement(4, new ItemData(Item.LEATHER_BOOTS), new ItemClick() {
			public void onClick(Player p, Item i) {
				buyItem(p,1,bronz,i);
			}
		});
		armor.addElement(5, new ItemData(Item.BRICK));
		armor.addElement(6, new ItemData(Item.LEATHER_TUNIC), new ItemClick() {
			public void onClick(Player p, Item i) {
				buyItem(p,20,bronz,i);
			}
		});
		armor.addElement(7, new ItemData(Item.BRICK,0,20));
		armor.addElement(8, new ItemData(Item.CHAIN_CHESTPLATE), new ItemClick() {
			public void onClick(Player p, Item i) {
				buyItem(p,5,iron,i);
			}
		});
		armor.addElement(9, new ItemData(Item.IRON_INGOT,0,5));
		armor.addElement(10, new ItemData(Item.IRON_CHESTPLATE), new ItemClick() {
			public void onClick(Player p, Item i) {
				buyItem(p,3,gold,i);
			}
		});
		armor.addElement(11, new ItemData(Item.GOLD_INGOT,0,3));
		armor.addElement(12, new ItemData(Item.DIAMOND_CHESTPLATE), new ItemClick() {
			public void onClick(Player p, Item i) {
				buyItem(p,15,gold,i);
			}
		});
		armor.addElement(13, new ItemData(Item.GOLD_INGOT,0,15));
		/**
		 * bows
		 */
		bows.addElement(0, new ItemData(Item.BOW), new ItemClick() {
			public void onClick(Player p, Item i) {
				Item i1 = Item.get(Item.BOW);
				i1.addEnchantment(Enchantment.getEnchantment(Enchantment.ID_BOW_POWER).setLevel(1));
				i1.addEnchantment(Enchantment.getEnchantment(Enchantment.ID_BOW_INFINITY).setLevel(1));
				buyItem(p,1,gold,i1);
			}
		});
		bows.addElement(1,new ItemData(Item.GOLD_INGOT));
		bows.addElement(2, new ItemData(Item.BOW), new ItemClick() {
			public void onClick(Player p, Item i) {
				Item i2 = Item.get(Item.BOW);
				i2.addEnchantment(Enchantment.getEnchantment(Enchantment.ID_BOW_POWER).setLevel(2));
				i2.addEnchantment(Enchantment.getEnchantment(Enchantment.ID_BOW_KNOCKBACK).setLevel(1));
				i2.addEnchantment(Enchantment.getEnchantment(Enchantment.ID_BOW_INFINITY).setLevel(1));
				buyItem(p,10,gold,i2);
			}
		});
		bows.addElement(3,new ItemData(Item.GOLD_INGOT,0,10));
		bows.addElement(4, new ItemData(Item.BOW), new ItemClick() {
			public void onClick(Player p, Item i) {
				Item i3 = Item.get(Item.BOW);
				i3.addEnchantment(Enchantment.getEnchantment(Enchantment.ID_BOW_POWER).setLevel(2));
				i3.addEnchantment(Enchantment.getEnchantment(Enchantment.ID_BOW_KNOCKBACK).setLevel(1));
				i3.addEnchantment(Enchantment.getEnchantment(Enchantment.ID_BOW_FLAME).setLevel(1));
				i3.addEnchantment(Enchantment.getEnchantment(Enchantment.ID_BOW_INFINITY).setLevel(1));
				buyItem(p,20,gold,i3);
			}
		});
		bows.addElement(5,new ItemData(Item.GOLD_INGOT,0,20));
		bows.addElement(6, new ItemData(Item.ARROW), new ItemClick() {
			public void onClick(Player p, Item i) {
				buyItem(p,3,iron,i);
			}
		});
		bows.addElement(7,new ItemData(Item.IRON_INGOT,0,3));
		/**
		 * pickaxes
		 */
		pickaxes.addElement(0, new ItemData(Item.WOODEN_PICKAXE), new ItemClick() {
			public void onClick(Player p, Item i) {
				buyItem(p,4,bronz,i);
			}
		});
		pickaxes.addElement(1, new ItemData(Item.BRICK,0,4));
		pickaxes.addElement(2, new ItemData(Item.STONE_PICKAXE), new ItemClick() {
			public void onClick(Player p, Item i) {
				buyItem(p,4,iron,i);
			}
		});
		pickaxes.addElement(3, new ItemData(Item.IRON_INGOT,0,4));
		pickaxes.addElement(4, new ItemData(Item.IRON_PICKAXE), new ItemClick() {
			public void onClick(Player p, Item i) {
				buyItem(p,2,gold,i);
			}
		});
		pickaxes.addElement(5, new ItemData(Item.GOLD_INGOT,0,2));
		/**
		 * FOOD
		 */
		food.addElement(0, new ItemData(Item.APPLE), new ItemClick() {
			public void onClick(Player p, Item i) {
				buyItem(p,1,bronz,i);
			}
		});
		food.addElement(1, new ItemData(Item.BRICK));
		food.addElement(2, new ItemData(Item.APPLE,0,16), new ItemClick() {
			public void onClick(Player p, Item i) {
				buyItem(p,16,bronz,i);
			}
		});
		food.addElement(3, new ItemData(Item.BRICK,0,16));
		food.addElement(4, new ItemData(Item.COOKED_CHICKEN), new ItemClick() {
			public void onClick(Player p, Item i) {
				buyItem(p,4,bronz,i);
			}
		});
		food.addElement(5, new ItemData(Item.BRICK,0,4));
		food.addElement(6, new ItemData(Item.COOKED_CHICKEN), new ItemClick() {
			public void onClick(Player p, Item i) {
				buyItem(p,64,bronz,i);
			}
		});
		food.addElement(7, new ItemData(Item.BRICK,0,64));
		food.addElement(8, new ItemData(Item.CAKE), new ItemClick() {
			public void onClick(Player p, Item i) {
				buyItem(p,1,iron,i);
			}
		});
		food.addElement(9, new ItemData(Item.IRON_INGOT));
		/**
		 * 
		 * POTIONS
		 */
		potions.addElement(0, new ItemData(Item.POTION, ItemPotion.INSTANT_HEALTH,1), new ItemClick() {
			public void onClick(Player p, Item i) {
				buyItem(p,1,gold,i);
			}
		});
		potions.addElement(1, new ItemData(Item.GOLD_INGOT));
		potions.addElement(2, new ItemData(Item.POTION, ItemPotion.INSTANT_HEALTH_II,1), new ItemClick() {
			public void onClick(Player p, Item i) {
				buyItem(p,3,gold,i);
			}
		});
		potions.addElement(3, new ItemData(Item.GOLD_INGOT,0,3));
		potions.addElement(4, new ItemData(Item.POTION, ItemPotion.SPEED_II,1), new ItemClick() {
			public void onClick(Player p, Item i) {
				buyItem(p,4,gold,i);
			}
		});
		potions.addElement(5, new ItemData(Item.GOLD_INGOT,0,4));
		potions.addElement(6, new ItemData(Item.POTION, ItemPotion.STRENGTH_II,1), new ItemClick() {
			public void onClick(Player p, Item i) {
				buyItem(p,4,gold,i);
			}
		});
		potions.addElement(7, new ItemData(Item.GOLD_INGOT,0,4));
		/**
		 * chests
		 */
		chests.addElement(0,new ItemData(Item.LADDER), new ItemClick() {
			public void onClick(Player p, Item i) {
				buyItem(p,1,bronz,i);
			}
		});
		chests.addElement(1,new ItemData(Item.BRICK));
		chests.addElement(2,new ItemData(Item.COBWEB), new ItemClick() {
			public void onClick(Player p, Item i) {
				buyItem(p,16,bronz,i);
			}
		});
		chests.addElement(3,new ItemData(Item.BRICK,0,16));
		chests.addElement(4,new ItemData(Item.CHEST), new ItemClick() {
			public void onClick(Player p, Item i) {
				buyItem(p,1,iron,i);
			}
		});
		chests.addElement(5,new ItemData(Item.IRON_INGOT));
		/**
		 * SPECIAL ITEMS
		 */
		specialItems.addElement(0,new ItemData(Item.PRISMARINE_CRYSTALS,0,1,"§6Bridge Builder"), new ItemClick() {
			public void onClick(Player p, Item i) {
				buyItem(p,64,bronz,i);
			}
		});
		specialItems.addElement(1, new ItemData(Item.BRICK,0,64));
		specialItems.addElement(2,new ItemData(Item.CARPET,14,1,"§eBlinding Trap"), new ItemClick() {
			public void onClick(Player p, Item i) {
				buyItem(p,10,iron,i);
			}
		});
		specialItems.addElement(3, new ItemData(Item.IRON_INGOT,0,10));
		specialItems.addElement(4,new ItemData(Item.STICK,0,1,"§6Teleport to base"), new ItemClick() {
			public void onClick(Player p, Item i) {
				buyItem(p,20,iron,i);
			}
		});
		specialItems.addElement(5, new ItemData(Item.IRON_INGOT,0,20));
		specialItems.addElement(6,new ItemData(Item.SLIME_BLOCK,0,1,"§cRescue Platform"), new ItemClick() {
			public void onClick(Player p, Item i) {
				buyItem(p,7,gold,i);
			}
		});
		specialItems.addElement(7, new ItemData(Item.GOLD_INGOT,0,7));
		specialItems.addElement(8,new ItemData(Item.ENDER_PEARL), new ItemClick() {
			public void onClick(Player p, Item i) {
				buyItem(p,13,gold,i);
			}
		});
		specialItems.addElement(9, new ItemData(Item.GOLD_INGOT,0,13));
		
		ItemData b1 = new ItemData(Item.WOOL,14,1,Lang.send(p, new String[] {
				"&l&cBACK",
				"&l&cНАЗАД"
		}));
		ItemClick b2 = new ItemClick() {
			public void onClick(Player p, Item i) {
				menu.openMainCategory(p);
			}
		};
		
		
		/**
		 * 
		 * BACK ITEM
		 * 
		 */
		
		 blocks.addElement(20,b1,b2);
		 swords.addElement(20,b1,b2);
		 armor.addElement(20,b1,b2);
		 bows.addElement(20,b1,b2);
		 pickaxes.addElement(20,b1,b2);
		 food.addElement(20,b1,b2);
		 potions.addElement(20,b1,b2);
		 chests.addElement(20,b1,b2);
		 specialItems.addElement(20,b1,b2);
		
		 
		 /***
		  * AND NOW, FINNALY
		  */
		 
		menu.setMainCategory(main);
		menu.addCategory("blocks", blocks);
		menu.addCategory("swords", swords);
		menu.addCategory("armor", armor);
		menu.addCategory("bows", bows);
		menu.addCategory("pickaxes", pickaxes);
		menu.addCategory("food", food);
		menu.addCategory("potions", potions);
		menu.addCategory("chests", chests);
		menu.addCategory("special_items", specialItems);
		
		menu.setName("§l§eSHOP");
		menu.setOnlyRead(true);
		menu.show(p);

		
	}
	
	public void buyItem(Player player, int price, Item price2, Item result) {
		Inventory inv = player.getInventory();
		Item item = new Item(price2.getId(),price2.getDamage(),price);
		if(inv.contains(item)) {
			inv.removeItem(item);
			inv.addItem(result);
		}
	}
	
	public void buyItem(Player p, Item target,Item price) {
		Inventory inv = p.getInventory();
		if(inv.contains(price)) {
			inv.removeItem(price);
			inv.addItem(target);
			//p.getServer().getLogger().info("Bought "+target.getId()+":"+target.getDamage()+":"+target.getCount()+ " for "+price.getId() + ":"+price.getDamage()+":"+price.getCount());
			return;
		}
	}

}

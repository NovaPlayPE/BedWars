package net.novaplay.bedwars.arena.shop;

import java.util.ArrayList;
import java.util.List;

import cn.nukkit.Player;
import cn.nukkit.item.Item;
import cn.nukkit.item.ItemBootsLeather;
import cn.nukkit.item.ItemChestplateLeather;
import cn.nukkit.item.ItemHelmetLeather;
import cn.nukkit.item.ItemLeggingsLeather;
import cn.nukkit.item.ItemPotion;
import cn.nukkit.item.enchantment.Enchantment;
import cn.nukkit.utils.DyeColor;
import lombok.Getter;
import lombok.Setter;
import net.novaplay.api.minigames.team.TeamSettings;
import net.novaplay.bedwars.BedWars;
import net.novaplay.bedwars.arena.Arena;
import net.novaplay.bedwars.arena.object.Material;
import net.novaplay.bedwars.arena.shop.ShopPrice.PriceItem;
import net.novaplay.bedwars.util.Constants;
import net.novaplay.core.item.ItemCrossbow;

public abstract class BWShop {
	
	protected ShopTemplate template;
	protected List<ShopCategory>categories = new ArrayList<ShopCategory>();
	@Getter
	@Setter
	protected boolean upgrade = false;
	
	public BWShop(ShopTemplate template) {
		this.template = template;
	}
	
	public void loadCategories() {
		ShopCategory blocks = new ShopCategory(this, ShopCategory.BLOCK);
		blocks.addShopItem(new ShopItem(Item.get(Item.SANDSTONE, 0, 16), new ShopPrice(Material.TIER_BASIC, 8, 0)));
		blocks.addShopItem(new ShopItem(Item.get(Item.WOOL,0,16), new ShopPrice(Material.TIER_BASIC,8,0)));
		blocks.addShopItem(new ShopItem(Item.get(Item.END_STONE, 0, 8), new ShopPrice(Material.TIER_BETTER, 10, 0)));
		blocks.addShopItem(new ShopItem(Item.get(Item.GLASS, 0, 8), new ShopPrice(Material.TIER_BETTER, 20, 0)));
		blocks.addShopItem(new ShopItem(Item.get(Item.OBSIDIAN,0,4), new ShopPrice(Material.TIER_EXTRA,8,0)));
		categories.add(blocks);
		
		ShopCategory swords = new ShopCategory(this, ShopCategory.WEAPONS);
		swords.addShopItem(new ShopItem(Item.get(Item.STONE_SWORD, 0, 1), new ShopPrice(Material.TIER_BETTER, 3, 0)));
		swords.addShopItem(new ShopItem(Item.get(Item.IRON_SWORD, 0, 1), new ShopPrice(Material.TIER_BETTER, 10, 0)));
		swords.addShopItem(new ShopItem(Item.get(Item.DIAMOND_SWORD, 0, 1), new ShopPrice(Material.TIER_EXTRA, 5, 0)));
		swords.addShopItem(new ShopItem(Item.get(Item.NETHERITE_SWORD, 0, 1), new ShopPrice(Material.TIER_EXTRA, 15, 0)));
		categories.add(swords);
		
		ShopCategory armor = new ShopCategory(this, ShopCategory.ARMOR);
		armor.addShopItem(new ShopItem(Item.get(Item.IRON_CHESTPLATE), new ShopPrice(Material.TIER_BETTER, 15,0), new Item[] {Item.get(Item.IRON_CHESTPLATE), Item.get(Item.IRON_LEGGINGS)}));
		armor.addShopItem(new ShopItem(Item.get(Item.DIAMOND_CHESTPLATE), new ShopPrice(Material.TIER_EXTRA, 6,0), new Item[] {Item.get(Item.DIAMOND_CHESTPLATE), Item.get(Item.DIAMOND_LEGGINGS)}));
		armor.addShopItem(new ShopItem(Item.get(Item.NETHERITE_CHESTPLATE), new ShopPrice(Material.TIER_EXTRA, 15,0), new Item[] {Item.get(Item.NETHERITE_CHESTPLATE), Item.get(Item.NETHERITE_LEGGINGS)}));
		categories.add(armor);
		
		ShopCategory bows = new ShopCategory(this, ShopCategory.BOWS);
		Item bow1 = Item.get(Item.BOW);
		bow1.addEnchantment(Enchantment.get(Enchantment.ID_BOW_POWER).setLevel(1));
		Item bow2 = Item.get(Item.BOW);
		bow2.addEnchantment(Enchantment.get(Enchantment.ID_BOW_POWER).setLevel(2));
		bow2.addEnchantment(Enchantment.get(Enchantment.ID_BOW_KNOCKBACK).setLevel(1));
		Item bow3 = Item.get(Item.BOW);
		bow3.addEnchantment(Enchantment.get(Enchantment.ID_BOW_POWER).setLevel(2));
		bow3.addEnchantment(Enchantment.get(Enchantment.ID_BOW_KNOCKBACK).setLevel(1));
		bow3.addEnchantment(Enchantment.get(Enchantment.ID_BOW_FLAME).setLevel(1));
		ItemCrossbow crossbow = new ItemCrossbow();
		crossbow.addEnchantment(Enchantment.get(Enchantment.ID_BOW_POWER).setLevel(2));
		crossbow.addEnchantment(Enchantment.get(Enchantment.ID_BOW_KNOCKBACK).setLevel(1));
		crossbow.addEnchantment(Enchantment.get(Enchantment.ID_BOW_FLAME).setLevel(1));
		bows.addShopItem(new ShopItem(Item.get(Item.ARROW), new ShopPrice(Material.TIER_BETTER,2,0)));
		bows.addShopItem(new ShopItem(bow1, new ShopPrice(Material.TIER_BETTER,20,0)));
		bows.addShopItem(new ShopItem(bow2, new ShopPrice(Material.TIER_BETTER,40,0)));
		bows.addShopItem(new ShopItem(bow3, new ShopPrice(Material.TIER_BETTER,60,0)));
		bows.addShopItem(new ShopItem(crossbow, new ShopPrice(Material.TIER_EXTRA,2,0)));
		categories.add(bows);
		
		ShopCategory pickaxes = new ShopCategory(this, ShopCategory.PICKAXES);
		pickaxes.addShopItem(new ShopItem(Item.get(Item.WOODEN_PICKAXE), new ShopPrice(Material.TIER_BASIC,5,0)));
		pickaxes.addShopItem(new ShopItem(Item.get(Item.SHEARS), new ShopPrice(Material.TIER_BASIC,5,0)));
		pickaxes.addShopItem(new ShopItem(Item.get(Item.IRON_PICKAXE), new ShopPrice(Material.TIER_BETTER,10,0)));
		pickaxes.addShopItem(new ShopItem(Item.get(Item.DIAMOND_PICKAXE), new ShopPrice(Material.TIER_EXTRA,1,0)));
		categories.add(pickaxes);
		
		ShopCategory potions = new ShopCategory(this, ShopCategory.POTIONS);
		potions.addShopItem(new ShopItem(Item.get(Item.POTION, ItemPotion.INSTANT_HEALTH,1), new ShopPrice(Material.TIER_EXTRA,1,0)));
		potions.addShopItem(new ShopItem(Item.get(Item.POTION, ItemPotion.INSTANT_HEALTH_II,1), new ShopPrice(Material.TIER_EXTRA,3,0)));
		potions.addShopItem(new ShopItem(Item.get(Item.POTION, ItemPotion.SPEED_II,1), new ShopPrice(Material.TIER_EXTRA,4,0)));
		potions.addShopItem(new ShopItem(Item.get(Item.POTION, ItemPotion.STRENGTH_II,1), new ShopPrice(Material.TIER_EXTRA,4,0)));
		categories.add(potions);
		
		ShopCategory chests = new ShopCategory(this, ShopCategory.CHESTS);
		chests.addShopItem(new ShopItem(Item.get(Item.LADDER), new ShopPrice(Material.TIER_BETTER,1,0)));
		chests.addShopItem(new ShopItem(Item.get(Item.COBWEB), new ShopPrice(Material.TIER_BETTER,16,0)));
		chests.addShopItem(new ShopItem(Item.get(Item.CHEST), new ShopPrice(Material.TIER_BETTER,2,0)));
		categories.add(chests);
		
		ShopCategory spec = new ShopCategory(this, ShopCategory.SPECIAL_ITEMS);
		Item bridge = Item.get(Item.PRISMARINE_CRYSTALS,0,1).setCustomName(Constants.BRIDGE);
		Item mine1 = Item.get(Item.CARPET,DyeColor.YELLOW.getWoolData(),1).setCustomName(Constants.MINE_1);
		Item mine2 = Item.get(Item.CARPET,DyeColor.RED.getWoolData(),1).setCustomName(Constants.MINE_2);
		Item teleporter = Item.get(Item.STICK,0,1).setCustomName(Constants.TELEPORTER);
		Item rescue = Item.get(Item.SLIME_BLOCK,0,1).setCustomName(Constants.RESCUE);
		Item pearl = Item.get(Item.ENDER_PEARL,0,1);
		spec.addShopItem(new ShopItem(bridge, new ShopPrice(Material.TIER_BASIC,64,0)));
		spec.addShopItem(new ShopItem(mine1, new ShopPrice(Material.TIER_BETTER,10,0)));
		spec.addShopItem(new ShopItem(mine2, new ShopPrice(Material.TIER_BETTER,10,0)));
		spec.addShopItem(new ShopItem(teleporter, new ShopPrice(Material.TIER_BETTER,20,0)));
		spec.addShopItem(new ShopItem(rescue, new ShopPrice(Material.TIER_EXTRA,1,0)));
		spec.addShopItem(new ShopItem(pearl, new ShopPrice(Material.TIER_EXTRA,4,0)));
		categories.add(spec);
		
		if(isUpgrade()) {
			ShopCategory up = new ShopCategory(this, ShopCategory.UPGRADES);
			up.addShopItem(new ShopItem(Item.get(Item.IRON_SWORD).setCustomName(Constants.UPGRADE_SHARPNESS), new ShopPrice(Material.TIER_UPGRADE, 4, 0)));
			//up.addShopItem(new ShopItem(Item.get(Item.IRON_CHESTPLATE).setCustomName(Constants.UPGRADE_PROTECTION), new ShopPrice(Material.TIER_UPGRADE, 4, 0)));
			up.addShopItem(new ShopItem(Item.get(Item.GOLDEN_APPLE).setCustomName(Constants.UPGRADE_HEAL_POOL), new ShopPrice(Material.TIER_UPGRADE, 4, 0)));
		}
	}
	
	public void checkForArmor(Player p, Item[] items) {
		TeamSettings settings = BedWars.getPlayer(p.getName()).getArena().getTeam(p).getSettings();
		for(Item item : items) {
			if(item instanceof ItemHelmetLeather) {
				ItemHelmetLeather i2 = (ItemHelmetLeather)item;
				i2.setColor(settings.getMeta());
			}
			if(item instanceof ItemChestplateLeather) {
				ItemChestplateLeather i2 = (ItemChestplateLeather)item;
				i2.setColor(settings.getMeta());
			}
			if(item instanceof Item) {
				ItemLeggingsLeather i2 = (ItemLeggingsLeather)item;
				i2.setColor(settings.getMeta());
			}
			if(item instanceof ItemChestplateLeather) {
				ItemBootsLeather i2 = (ItemBootsLeather)item;
				i2.setColor(settings.getMeta());
			}
		}
	}
	
	public abstract void onOpen(Player player, Arena a);
	
}
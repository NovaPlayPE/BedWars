package net.novaplay.bedwars.arena.shop.form;

import cn.nukkit.Player;
import net.novaplay.bedwars.arena.shop.BWShop;
import net.novaplay.bedwars.arena.shop.ShopCategory;
import net.novaplay.core.lang.Lang;

public class FormShopCategory extends ShopCategory {
	
	protected String[] translations;

	public FormShopCategory(BWShop shop, int categoryId) {
		super(shop, categoryId);
		// TODO Auto-generated constructor stub
	}
	
	public void setTranslations(String[] trans) {
		this.translations = trans;
	}
	
	public String getMessage(Player player) {
		return Lang.send(player, translations);
	}
	
	@Override
	public void openCategory(Player player) {
		// TODO Auto-generated method stub

	}

}

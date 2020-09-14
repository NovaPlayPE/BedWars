package net.novaplay.bedwars.arena.object;

import cn.nukkit.item.Item;
import cn.nukkit.math.Vector3;
import cn.nukkit.level.Position;

public class MaterialSpawner {
	
	public Vector3 materializer;
	public Item material;
	
	public MaterialSpawner(Vector3 i, Item m) {
		materializer = i;
		material = m;
	}
	
	public Item getMaterial() {
		return material;
	}
	
	public Vector3 getMaterializer() {
		return materializer;
	}
	
	public int delay() {
		int i = 0;
		if(getMaterial().getId() == Item.BRICK) {
			i = 200;
		} else if(getMaterial().getId() == Item.IRON_INGOT) {
			i = 1200;
		} else if(getMaterial().getId() == Item.GOLD_INGOT) {
			i = 2400;
		} else if(getMaterial().getId() == Item.CLOCK) {
			i = 3600;
		}
		return i;
	}

}

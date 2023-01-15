package net.novaplay.bedwars.arena.object;

import cn.nukkit.item.Item;
import cn.nukkit.math.Vector3;
import cn.nukkit.level.Position;

public class MaterialSpawner {
	
	public Vector3 materializer;
	public Material material;
	
	public MaterialSpawner(Vector3 i, Material m) {
		materializer = i;
		material = m;
	}
	
	public Material getMaterial() {
		return this.material;
	}
	
	public Vector3 getMaterializer() {
		return materializer;
	}
	
	public int delay() {
		int i = 0;
		if(getMaterial().tier == Material.TIER_BASIC) {
			i = 200;
		} else if(getMaterial().tier == Material.TIER_BETTER) {
			i = 1200;
		} else if(getMaterial().tier == Material.TIER_UPGRADE) {
			i = 2400;
		//} else if(getMaterial().getId() == Item.CLOCK) {
		//	i = 3600;
		}
		return i;
	}

}

package net.novaplay.bedwars.entity;

import cn.nukkit.entity.Entity;
import cn.nukkit.entity.projectile.EntityEgg;
import cn.nukkit.level.format.FullChunk;
import cn.nukkit.nbt.tag.CompoundTag;

public class EggBuilderEntity extends EntityEgg{

	public EggBuilderEntity(FullChunk chunk, CompoundTag nbt) {
		super(chunk, nbt);
		// TODO Auto-generated constructor stub
	}
	
	public EggBuilderEntity(FullChunk chunk, CompoundTag nbt, Entity shootingEntity) {
		super(chunk, nbt, shootingEntity);
		// TODO Auto-generated constructor stub
	}

}

package net.novaplay.bedwars.util;

import cn.nukkit.Player;
import cn.nukkit.entity.Entity;
import cn.nukkit.event.entity.EntityDamageByEntityEvent;
import cn.nukkit.event.entity.EntityDamageEvent;
import cn.nukkit.level.Level;
import cn.nukkit.level.Position;
import cn.nukkit.level.particle.HugeExplodeSeedParticle;
import cn.nukkit.math.NukkitMath;
import cn.nukkit.math.SimpleAxisAlignedBB;
import cn.nukkit.math.Vector3;
import cn.nukkit.network.protocol.LevelSoundEventPacket;
import net.novaplay.bedwars.BWPlayer;
import net.novaplay.bedwars.BedWars;
import net.novaplay.bedwars.arena.Arena;

public class ExplosionUtil {
	
	private Level level = null;
	private double size;
	private Position position = null;
	private Entity what = null;
	
	public ExplosionUtil(Position position, double size, Entity what) {
		this.position = position;
		this.size = Math.max(size,0.0);
		this.level = position.getLevel();
		this.what = what;
	}
	
	public void explode(Arena arena, String team) {
		Vector3 source = new Vector3(position.x,position.y,position.z).floor();
		double explo = this.size * 2.0;
		double minX = NukkitMath.floorDouble(source.x - explo - 1.0);
		double maxX = NukkitMath.ceilDouble(source.x + explo + 1);
		double minY = NukkitMath.floorDouble(source.y - explo - 1.0);
		double maxY = NukkitMath.ceilDouble(source.y + explo + 1);
		double minZ = NukkitMath.floorDouble(source.z - explo - 1.0);
		double maxZ = NukkitMath.ceilDouble(source.z + explo + 1);
		SimpleAxisAlignedBB bb = new SimpleAxisAlignedBB(minX,minY,minZ,maxX,maxY,maxZ);
		for(Entity entity : this.level.getNearbyEntities(bb,what)) {
			double distance;
			EntityDamageEvent event;
			if(entity instanceof Player) {
				BWPlayer t = BedWars.getPlayer(((Player)entity).getName());
				if(arena.game((Player)entity)){
					if(arena.getTeam((Player)entity).getName().equals(team)) {
						continue;
					}
				}
			}
			if(!((distance = entity.distance(source) / explo) <= 1.0)) continue;
			Vector3 motion = entity.subtract(source).normalize();
			double explosure = 1.0;
			double impact = (1 - distance) * explosure;
			int damage = (int) (((impact * impact + impact) / 2) * 8 * explo + 1);
			if(this.what != null) {
				event = new EntityDamageByEntityEvent(this.what,entity,EntityDamageEvent.DamageCause.ENTITY_EXPLOSION,(float)damage);
				entity.attack(event);
			} else {
				event = new EntityDamageEvent(entity,EntityDamageEvent.DamageCause.BLOCK_EXPLOSION,(float)damage);
				entity.attack(event);
			}
			entity.setMotion(motion.multiply(impact));
		}
		level.addParticle(new HugeExplodeSeedParticle(source));
		level.addLevelSoundEvent(source,LevelSoundEventPacket.SOUND_EXPLODE);
	}
}
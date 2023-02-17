package net.novaplay.bedwars.util;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

import cn.nukkit.Player;
import cn.nukkit.block.Block;
import cn.nukkit.block.BlockID;
import cn.nukkit.entity.Entity;
import cn.nukkit.entity.passive.EntityVillager;
import cn.nukkit.event.block.BlockUpdateEvent;
import cn.nukkit.event.entity.EntityDamageByEntityEvent;
import cn.nukkit.event.entity.EntityDamageEvent;
import cn.nukkit.level.Level;
import cn.nukkit.level.Position;
import cn.nukkit.level.particle.HugeExplodeSeedParticle;
import cn.nukkit.math.BlockFace;
import cn.nukkit.math.NukkitMath;
import cn.nukkit.math.SimpleAxisAlignedBB;
import cn.nukkit.math.Vector3;
import cn.nukkit.network.protocol.LevelSoundEventPacket;
import cn.nukkit.utils.Hash;
import it.unimi.dsi.fastutil.longs.LongArraySet;
import net.novaplay.bedwars.BWPlayer;
import net.novaplay.bedwars.BedWars;
import net.novaplay.bedwars.arena.Arena;

public class ExplosionUtil {

	private final int rays = 16;
	private final double stepLen = 0.3d;
	private Level level = null;
	private double size;
	private Position position = null;
	private Entity what = null;
	private ArrayList<Block> affectedBlocks = new ArrayList<Block>();

	public ExplosionUtil(Position position, double size, Entity what) {
		this.position = position;
		this.size = Math.max(size, 0.0);
		this.level = position.getLevel();
		this.what = what;
	}

	private boolean explodeA() {
		if (this.size < 0.1) {
			return false;
		}

		Vector3 vector = new Vector3(0, 0, 0);
		Vector3 vBlock = new Vector3(0, 0, 0);

		int mRays = this.rays - 1;
		for (int i = 0; i < this.rays; ++i) {
			for (int j = 0; j < this.rays; ++j) {
				for (int k = 0; k < this.rays; ++k) {
					if (i == 0 || i == mRays || j == 0 || j == mRays || k == 0 || k == mRays) {
						vector.setComponents((double) i / (double) mRays * 2d - 1, (double) j / (double) mRays * 2d - 1,
								(double) k / (double) mRays * 2d - 1);
						double len = vector.length();
						vector.setComponents((vector.x / len) * this.stepLen, (vector.y / len) * this.stepLen,
								(vector.z / len) * this.stepLen);
						double pointerX = this.position.x;
						double pointerY = this.position.y;
						double pointerZ = this.position.z;

						for (double blastForce = this.size * (ThreadLocalRandom.current().nextInt(700, 1301))
								/ 1000d; blastForce > 0; blastForce -= this.stepLen * 0.75d) {
							int x = (int) pointerX;
							int y = (int) pointerY;
							int z = (int) pointerZ;
							vBlock.x = pointerX >= x ? x : x - 1;
							vBlock.y = pointerY >= y ? y : y - 1;
							vBlock.z = pointerZ >= z ? z : z - 1;
							if (vBlock.y < 0 || vBlock.y > 255) {
								break;
							}
							Block block = this.level.getBlock(vBlock);

							if (block.getId() != 0) {
								blastForce -= (block.getResistance() / 5 + 0.3d) * this.stepLen;
								if (blastForce > 0) {
									if (!this.affectedBlocks.contains(block)) {
										this.affectedBlocks.add(block);
									}
								}
							}
							pointerX += vector.x;
							pointerY += vector.y;
							pointerZ += vector.z;
						}
					}
				}
			}
		}

		return true;
	}

	
	public void explode(Arena arena, String team, boolean giveDamage) {
		explodeA();

		LongArraySet updateBlocks = new LongArraySet();
		List<Vector3> send = new ArrayList<>();
		Vector3 source = new Vector3(position.x, position.y, position.z).floor();
		double explo = this.size * 2.0;
		double minX = NukkitMath.floorDouble(source.x - explo - 1.0);
		double maxX = NukkitMath.ceilDouble(source.x + explo + 1);
		double minY = NukkitMath.floorDouble(source.y - explo - 1.0);
		double maxY = NukkitMath.ceilDouble(source.y + explo + 1);
		double minZ = NukkitMath.floorDouble(source.z - explo - 1.0);
		double maxZ = NukkitMath.ceilDouble(source.z + explo + 1);
		SimpleAxisAlignedBB bb = new SimpleAxisAlignedBB(minX, minY, minZ, maxX, maxY, maxZ);
		if(giveDamage) {
			for (Entity entity : this.level.getNearbyEntities(bb, what)) {
				double distance;
				EntityDamageEvent event;
				if(entity instanceof EntityVillager) continue;
				
				if (entity instanceof Player) {
					BWPlayer t = BedWars.getPlayer(((Player) entity).getName());
					if (arena.game((Player) entity)) {
						if (arena.getTeam((Player) entity).getName().equals(team)) {
							continue;
						}
					}
				}
				if (!((distance = entity.distance(source) / explo) <= 1.0))
					continue;
				Vector3 motion = entity.subtract(source).normalize();
				double explosure = 1.0;
				double impact = (1 - distance) * explosure;
				int damage = (int) (((impact * impact + impact) / 2) * 8 * explo + 1);
				if (this.what != null) {
					event = new EntityDamageByEntityEvent(this.what, entity, EntityDamageEvent.DamageCause.ENTITY_EXPLOSION,
							(float) damage);
					entity.attack(event);
				} else {
					event = new EntityDamageEvent(entity, EntityDamageEvent.DamageCause.BLOCK_EXPLOSION, (float) damage);
					entity.attack(event);
				}
				entity.setMotion(motion.multiply(impact));
			}
		}

		for (Block block : this.affectedBlocks) {
			if (arena.placedBlocks.contains(block)) {
				this.level.setBlockAt((int) block.x, (int) block.y, (int) block.z, BlockID.AIR);

				Vector3 pos = new Vector3(block.x, block.y, block.z);

				for (BlockFace side : BlockFace.values()) {
					Vector3 sideBlock = pos.getSide(side);
					long index = Hash.hashBlock((int) sideBlock.x, (int) sideBlock.y, (int) sideBlock.z);
					if (!this.affectedBlocks.contains(sideBlock) && !updateBlocks.contains(index)) {
						BlockUpdateEvent ev = new BlockUpdateEvent(this.level.getBlock(sideBlock));
						this.level.getServer().getPluginManager().callEvent(ev);
						if (!ev.isCancelled()) {
							ev.getBlock().onUpdate(Level.BLOCK_UPDATE_NORMAL);
						}
						updateBlocks.add(index);
					}
				}
				send.add(new Vector3(block.x - source.x, block.y - source.y, block.z - source.z));
			}
		}

		level.addParticle(new HugeExplodeSeedParticle(source));
		level.addLevelSoundEvent(source, LevelSoundEventPacket.SOUND_EXPLODE);
	}
}
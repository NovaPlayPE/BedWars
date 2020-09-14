package net.novaplay.bedwars.entity;

import cn.nukkit.blockentity.BlockEntity;
import cn.nukkit.level.format.FullChunk;
import cn.nukkit.nbt.tag.CompoundTag;
import net.novaplay.bedwars.BedWars;
import net.novaplay.bedwars.arena.Arena;
import net.novaplay.bedwars.arena.object.Team;

public class BlindingTrapBlockEntity extends BlockEntity{

	public BlindingTrapBlockEntity(FullChunk chunk, CompoundTag nbt) {
		super(chunk, nbt);
		// TODO Auto-generated constructor stub
	}
	
	public Arena getArena() {
		Arena a = null;
		if(this.namedTag.contains("ArenaId")) {
			String s = namedTag.getString("ArenaId");
			for(Arena ar : BedWars.getInstance().bedWarsManager.arenas) {
				if(ar.id.equals(s)) {
					a = ar;
				}
			}
		}
		return a;
	}
	
	public Team getTeam() {
		Team team = null;
		if(this.namedTag.contains("Team")) {
			String teamId = this.namedTag.getString("TeamId");
			for(Team teams : getArena().getTeams().values()) {
				if(teams.getName().contains(teamId)) {
					team = teams;
				}
			}
		}
		return team;
	}

	@Override
	public boolean isBlockEntityValid() {
		return getLevel().getBlockIdAt(getFloorX(),getFloorY(),getFloorZ()) == 171;
	}

}

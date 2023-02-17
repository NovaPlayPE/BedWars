package net.novaplay.bedwars.arena.object.trap;

import cn.nukkit.Player;
import cn.nukkit.block.Block;
import cn.nukkit.event.entity.EntityDamageEvent.DamageCause;
import net.novaplay.api.minigames.event.SmartDeathEvent;
import net.novaplay.bedwars.arena.Arena;
import net.novaplay.bedwars.arena.object.BWTeam;
import net.novaplay.bedwars.arena.object.Trap;

public class ExplosiveMine extends Trap {
	
	private Player owner;
	private Arena arena;
	
	public ExplosiveMine(Block trap, BWTeam team, Player owner, Arena arena) {
		super(trap, team);
		this.owner = owner;
		this.arena = arena;
	}

	@Override
	public void activate(Player p) {
		SmartDeathEvent event = new SmartDeathEvent(p, this.owner, DamageCause.ENTITY_EXPLOSION);
		p.getServer().getPluginManager().callEvent(event);
	}

}

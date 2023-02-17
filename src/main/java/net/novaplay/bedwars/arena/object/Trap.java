package net.novaplay.bedwars.arena.object;

import cn.nukkit.Player;
import cn.nukkit.block.Block;
import cn.nukkit.potion.Effect;
import lombok.Getter;
import lombok.Setter;
import net.novaplay.core.lang.Lang;

public abstract class Trap {
	
	@Getter
	@Setter
	public Block trap;
	@Getter
	@Setter
	public BWTeam team;
	
	public Trap(Block trap,BWTeam team) {this.team = team;this.trap = trap;}
	
	public abstract void activate(Player p);

}

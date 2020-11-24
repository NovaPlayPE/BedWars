package net.novaplay.bedwars.arena.object;

import cn.nukkit.Player;
import cn.nukkit.block.Block;
import cn.nukkit.potion.Effect;
import lombok.Getter;
import lombok.Setter;
import net.novaplay.bedwars.BWLang;
import net.novaplay.core.lang.Lang;

public class Trap {
	
	@Getter
	@Setter
	public Block trap;
	@Getter
	@Setter
	public Team team;
	
	public Trap(Block trap,Team team) {this.team = team;this.trap = trap;}
	
	public void activate(Player p) {
		Effect blindness = Effect.getEffect(Effect.BLINDNESS);
		blindness.setAmplifier(100);
		blindness.setDuration(120);
		Effect slowness = Effect.getEffect(Effect.SLOWNESS);
		slowness.setAmplifier(100);
		slowness.setDuration(120);
		p.addEffect(blindness);
		p.addEffect(slowness);
		p.getLevel().setBlock(trap,Block.get(Block.AIR));
		getTeam().players.forEach((is,player) -> {
			player.sendTitle(Lang.send(player, new String[] {"&l&cTRAP ACTIVATED", "&l&АКТИВИРОВАНА ЛОВУШКА"}));
		});
	}

}

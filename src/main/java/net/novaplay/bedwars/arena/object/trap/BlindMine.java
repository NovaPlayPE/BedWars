package net.novaplay.bedwars.arena.object.trap;

import cn.nukkit.Player;
import cn.nukkit.block.Block;
import cn.nukkit.potion.Effect;
import net.novaplay.bedwars.arena.object.BWTeam;
import net.novaplay.bedwars.arena.object.Trap;
import net.novaplay.core.lang.Lang;

public class BlindMine extends Trap {

	public BlindMine(Block trap, BWTeam team) {
		super(trap, team);
	}

	@Override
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

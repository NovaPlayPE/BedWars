package net.novaplay.bedwars.arena.voting;

import java.util.ArrayList;

import cn.nukkit.Player;

public class VotingMap {
	
	public String name = null;
	
	public VotingMap(String map) {
		this.name = map;
	}
	
	public String getName() {
		return this.name;
	}
}

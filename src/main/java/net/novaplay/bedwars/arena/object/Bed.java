package net.novaplay.bedwars.arena.object;

import cn.nukkit.level.Position;
import cn.nukkit.math.Vector3;

public class Bed {
	
	private Vector3 pos1;
	private Vector3 pos2;
	private boolean isDestroyed = false;
	public int time = 300;
	
	public Bed(Vector3 p1,  Vector3 p2) {
		pos1 = p1;
		pos2 = p2;
	}
	
	public Vector3 getPos1() {
		return pos1;
	}
	
	public Vector3 getPos2() {
		return pos2;
	}
	
	public boolean isDestroyed() {
		return isDestroyed;
	}
	
	public void destroyBed() {
		isDestroyed = true;
	}
	
	public void reset() {
		isDestroyed = false;
	}

}

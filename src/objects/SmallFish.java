package objects;

import pt.iscte.poo.game.Room;
import pt.iscte.poo.utils.Vector2D;

public class SmallFish extends GameCharacter {

	private static SmallFish sf = new SmallFish(null);
	private String currentImage = "smallFishLeft";
	
	private SmallFish(Room room) {
		super(room);
	}

	public static SmallFish getInstance() {
		return sf;
	}
	
	public void move(Vector2D dir) {
		if (dir.getX() > 0){
			currentImage = "smallFishRight";
		}
		else if (dir.getX() < 0){
			currentImage = "smallFishLeft";
		} else if (dir.getY()< 0){
			currentImage = "smallFishUp";
		} else if (dir.getY() > 0){
			currentImage = "smallFishDown";
		}
		super.move(dir);
	}

	@Override
	public String getName() {
		return currentImage;
	}

	public void setDead(boolean isDead){
		if (isDead) {
			currentImage = "smallFishDead";
		}else{
			currentImage = "smallFishLeft";
		}
	}

	@Override
	public boolean canPush(MovableObject obj) {
		if (obj.isHeavy()) {
			return false;
		}
		return true;
	}

	@Override
	public int getLayer() {
		return 2;
	}

}

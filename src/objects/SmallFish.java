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
		else {
			currentImage = "smallFishLeft";
		}
		super.move(dir);
	}

	@Override
	public String getName() {
		return currentImage;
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

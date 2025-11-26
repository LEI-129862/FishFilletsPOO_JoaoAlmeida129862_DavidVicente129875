package objects;

import pt.iscte.poo.game.Room;
import pt.iscte.poo.gui.ImageGUI;
import pt.iscte.poo.utils.Vector2D;

public class BigFish extends GameCharacter {

	private static BigFish bf = new BigFish(null);
	private String currentImage = "bigFishLeft";
	
	private BigFish(Room room) {
		super(room);
	}

	public static BigFish getInstance() {
		return bf;
	}
	
		public void move(Vector2D dir) {
		if (dir.getX() > 0){
			currentImage = "bigFishRight";
		}
		else if(dir.getX() < 0){
			currentImage = "bigFishLeft";
		}else if(dir.getY() < 0){
			currentImage = "bigFishUp";
		}
		else if(dir.getY() > 0){
			currentImage = "bigFishDown";
		}
		super.move(dir);
	}

	@Override
	public String getName() {
		return currentImage;
	}

	@Override
	public boolean canPush(MovableObject obj) {
		return true;
	}
	@Override
	public int getLayer() {
		return 2;
	}
}

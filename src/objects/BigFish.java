package objects;

import pt.iscte.poo.game.Room;
import pt.iscte.poo.gui.ImageGUI;

public class BigFish extends GameCharacter {

	private static BigFish bf = new BigFish(null);
	
	private BigFish(Room room) {
		super(room);
	}

	public static BigFish getInstance() {
		return bf;
	}
	
	@Override
	public String getName() {
		int k = ImageGUI.getInstance().keyPressed();
		if (k == 37){
		return "bigFishLeft";
		}
		else{
			return "bigFishRight";
		}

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

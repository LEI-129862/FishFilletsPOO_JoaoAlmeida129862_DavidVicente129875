package objects;

import pt.iscte.poo.game.Room;
import pt.iscte.poo.gui.ImageGUI;

public class SmallFish extends GameCharacter {

	private static SmallFish sf = new SmallFish(null);
	
	private SmallFish(Room room) {
		super(room);
	}

	public static SmallFish getInstance() {
		return sf;
	}
	

	@Override
	public String getName() {
		int k = ImageGUI.getInstance().keyPressed();
		if (k == 39){
			return "smallFishRight";
		}else{
			return "smallFishLeft";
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

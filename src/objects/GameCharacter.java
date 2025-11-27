package objects;

import pt.iscte.poo.game.Room;
import pt.iscte.poo.utils.Point2D;
import pt.iscte.poo.utils.Vector2D;

public abstract class GameCharacter extends GameObject {
	
	public GameCharacter(Room room) {
		super(room);
	}
	
	public void move(Vector2D dir) {

		Point2D destination = getPosition().plus(dir); 

		if (!getRoom().isWithinBounds(destination)){
			getRoom().getEngine().onFishExit(this);
			return; //impede de estragar a posiçao depois de mudar de room
		}
		GameObject obj = getRoom().getObjectAt(destination); 

		if (obj == null) {
			setPosition(destination);
		}else if (obj.interact(this, dir)) {
			setPosition(destination);
			}
		}

	public abstract boolean canPush(MovableObject obj);

	@Override
	public int getLayer() {
		return 2;
	}
	
}
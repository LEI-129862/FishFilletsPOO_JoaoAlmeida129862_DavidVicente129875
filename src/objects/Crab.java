package objects;

import pt.iscte.poo.game.Room;
import pt.iscte.poo.utils.Point2D;
import pt.iscte.poo.utils.Vector2D;

public class Crab extends MovableObject {
    public Crab(Room room) {
        super(room);
    }
     public String getName() {
        return "krab";
    }

    public int getLayer() {
        return 1;
    }

    public boolean isHeavy() {
        return false;
    }
    
    public boolean hasGravity() {
        return true;
    }

    @Override
    public boolean interact(GameCharacter fish, Vector2D dir) {
    if (fish instanceof SmallFish) {
        getRoom().getEngine().TriggerDeath(SmallFish.getInstance());
        return false;
    }
    if (fish instanceof BigFish) {
        getRoom().removeObject(this);
        return true;
    }
    return false;
}

    public void moveRandom(){
        int direction = Math.random() < 0.5 ? -1 : 1;
        Vector2D movement = new Vector2D(direction, 0);
        Point2D newPos = getPosition().plus(movement);

        if (getRoom().isWithinBounds(newPos)) {
            GameObject obj = getRoom().getObjectAt(newPos);
            if (obj == null) {
                setPosition(newPos);
            }else if (obj instanceof WallWithHole) {
                setPosition(newPos);
            }else if (obj instanceof SmallFish){
                getRoom().getEngine().TriggerDeath(SmallFish.getInstance());
            }else if (obj instanceof BigFish){
                getRoom().removeObject(this);
            }else if (obj instanceof Trap){
                getRoom().removeObject(this);
            }
        }
    }
}

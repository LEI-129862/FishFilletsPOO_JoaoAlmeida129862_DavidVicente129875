package objects;
import pt.iscte.poo.game.Room;
import pt.iscte.poo.utils.Point2D;
import pt.iscte.poo.utils.Vector2D;
public abstract class MovableObject extends GameObject {
    

    public MovableObject(Room room) {
        super(room);
    }

    public MovableObject(Point2D position, Room room) {
        super(position, room);
    }

    @Override
    public int getLayer() {
        return 1;
    }

    @Override
    public boolean interact(GameCharacter fish, Vector2D dir) {    
        if (!fish.canPush(this)) {
            return false;
        }
        Point2D newPos = getPosition().plus(dir);

        if (!getRoom().isWithinBounds(newPos)) {
            return false;
        }
        GameObject obj = getRoom().getObjectAt(newPos);
        if (obj == null) {
            setPosition(newPos);
            return true;
        }
        if (this instanceof Cup && obj instanceof WallWithHole) {
            setPosition(newPos);
            return true;
            }
        if (fish instanceof BigFish && dir.getY() ==0 && obj instanceof MovableObject) {
            if (obj.interact(fish, dir)){
                setPosition(newPos);
                return true;
            }

            
        }
    return false; // peixe fraco ou nao da para mover
}

    public abstract boolean isHeavy();
// todos movable sao afetados pela gravidade
    public abstract boolean hasGravity();
}

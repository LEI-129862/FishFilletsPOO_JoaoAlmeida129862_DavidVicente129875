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
    if (fish.canPush(this)) { 
        Point2D newPos = getPosition().plus(dir);
        //pode mover
        if (getRoom().isWithinBounds(newPos) && getRoom().getObjectAt(newPos) == null) {
            setPosition(newPos);
            return true; // o objeto foi movido
        }
    }
    return false; // peixe fraco ou nao da para mover
}

    public abstract boolean isHeavy();
// todos movable sao afetados pela gravidade
    public abstract boolean hasGravity();
}

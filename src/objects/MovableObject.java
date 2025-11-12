package objects;
import pt.iscte.poo.game.Room;
import pt.iscte.poo.utils.Point2D;
public class MovableObject extends GameObject {
    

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
    public abstract String getName() {
    }

}

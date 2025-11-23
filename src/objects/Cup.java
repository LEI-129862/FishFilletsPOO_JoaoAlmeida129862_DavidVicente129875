package objects;
import pt.iscte.poo.game.Room;
public class Cup extends MovableObject{
    public Cup(Room room) {
        super(room);
    }

    public String getName() {
        return "cup";
    }
    
    public int getLayer() {
        return 1;
    }

    @Override
    public boolean isHeavy() {
        return false;
    }

    public boolean hasGravity() {
        return true;
    }
}

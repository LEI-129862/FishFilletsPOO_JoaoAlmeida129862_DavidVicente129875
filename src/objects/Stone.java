package objects;

import pt.iscte.poo.game.Room;
public class Stone extends MovableObject{
    public Stone(Room room) {
        super(room);
    }

    public String getName() {
        return "stone";
    }

    public int getLayer() {
        return 1;
    }

    public boolean isHeavy() {
        return true;
    }

    public boolean hasGravity() {
        return true;
    }
    
}

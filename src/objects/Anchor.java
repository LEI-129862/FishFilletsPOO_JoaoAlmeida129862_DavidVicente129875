package objects;

import pt.iscte.poo.game.Room;
public class Anchor extends MovableObject {
    
    public Anchor(Room room) {
        super(room);
    }
    
    public String getName() {
        return "anchor";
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
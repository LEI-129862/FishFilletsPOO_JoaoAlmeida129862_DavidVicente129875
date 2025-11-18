package objects;

import pt.iscte.poo.game.Room;
public class Anchor extends GameObject {
    
    public Anchor(Room room) {
        super(room);
    }
    
    public String getName() {
        return "anchor";
    }

    public int getLayer() {
        return 1;
    }
}

// bruh

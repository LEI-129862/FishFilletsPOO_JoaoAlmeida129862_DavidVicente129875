package objects;

import pt.iscte.poo.game.Room;
public class Bomb extends GameObject{
    public Bomb(Room room) {
        super(room);
    }

    public String getName() {
        return "Bomb";
    }

    public int getLayer() {
        return 1;
    }
    
}

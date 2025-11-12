package objects;

import pt.iscte.poo.game.Room;
public class Stone extends GameObject{
    public Stone(Room room) {
        super(room);
    }

    public String getName() {
        return "stone";
    }

    public int getLayer() {
        return 1;
    }
    
}

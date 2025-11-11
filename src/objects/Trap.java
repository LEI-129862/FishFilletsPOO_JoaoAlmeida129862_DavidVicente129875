package objects;
import pt.iscte.poo.game.Room;
public class Trap extends GameObject{
    public Trap(Room room) {
        super(room);
    }

    @Override
    public String getName() {
        return "Trap";
    }

    @Override
    public int getLayer() {
        return 1;
    }
    
}

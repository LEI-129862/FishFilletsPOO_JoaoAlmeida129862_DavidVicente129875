package objects;
import pt.iscte.poo.game.Room;
public class SteelTube extends GameObject {
    public SteelTube(Room room) {
        super(room);
    }

    @Override
    public String getName() {
        return "SteelTube";
    }

    @Override
    public int getLayer() {
        return 1;
    }
}

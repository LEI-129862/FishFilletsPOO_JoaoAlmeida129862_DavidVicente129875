package objects;

import pt.iscte.poo.game.Room;

public class WallWithHole extends Wall {
    public WallWithHole(Room room) {
        super(room);
    }

    @Override
    public String getName() {
        return "holedWall";
    }

    @Override
    public int getLayer() {
        return 1;
    }
}
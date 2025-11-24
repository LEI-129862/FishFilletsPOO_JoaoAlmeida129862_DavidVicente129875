package objects;

import pt.iscte.poo.game.Room;
import pt.iscte.poo.utils.Vector2D;

public class WallWithHole extends FixedObject {
    public WallWithHole(Room room) {
        super(room);
    }

    @Override
    public String getName() {
        return "holedWall";
    }

    @Override
    public boolean interact(GameCharacter fish, Vector2D dir) {
        return fish.equals(SmallFish.getInstance());
    }
    @Override
    public int getLayer() {
        return 1;
    }
}
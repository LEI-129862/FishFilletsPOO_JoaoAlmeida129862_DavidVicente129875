package objects;

import pt.iscte.poo.game.Room;
import pt.iscte.poo.utils.Vector2D;

public abstract class FixedObject extends GameObject {

    public FixedObject(Room room) {
        super(room);
    }

    @Override
    public boolean interact(GameCharacter fish, Vector2D dir) {
        // Objetos fixos bloqueiam sempre, exceto casos específicos (WallWithHole, Trap, etc.)
        return false;
    }

    @Override
    public boolean hasGravity() {
        return false; // Objetos fixos nunca caem
    }
}
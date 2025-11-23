package objects;

import pt.iscte.poo.game.Room;
import pt.iscte.poo.utils.Vector2D;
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

    @Override
public boolean interact(GameCharacter fish, Vector2D dir) {
 // ancora so pode ser interagida horizontalmente
    if (dir.getY() != 0) {
        return false; 
    }
    
    return super.interact(fish, dir); 
}
    
}
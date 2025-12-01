package objects;
import pt.iscte.poo.game.Room;
import pt.iscte.poo.utils.Vector2D;
public class Buoy extends MovableObject{
    
    public Buoy(Room room) {
        super(room);
    }

    public String getName() {
        return "buoy";
    }

    public int getLayer() {
        return 1;
    }

    public boolean isHeavy() {
        return false;
    }
    
    public boolean hasGravity() {
        return true;
    }

    @Override
public boolean interact(GameCharacter fish, Vector2D dir) {
 // boia nao pode ser interagida de cima para baixo pelo peixe pequeno
    if (dir.getY() > 0 && fish.equals(SmallFish.getInstance())) {
        return false; 
    }
    
    return super.interact(fish, dir); 
}
}

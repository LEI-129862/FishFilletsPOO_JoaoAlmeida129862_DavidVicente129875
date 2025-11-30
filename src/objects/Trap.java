package objects;
import pt.iscte.poo.game.Room;
import pt.iscte.poo.utils.Vector2D;
public class Trap extends MovableObject{
    public Trap(Room room) {
        super(room);
    }

    @Override
    public String getName() {
        return "trap";
    }

    @Override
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
        //peixe pequeno pode interagir
        if (fish.equals(SmallFish.getInstance())) {
            return true;
        }else if (fish.equals(BigFish.getInstance())) {
            getRoom().getEngine().TriggerDeath(fish);
            return false;
        }
        return false;
    }
   
    
}

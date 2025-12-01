package objects;
import pt.iscte.poo.game.Room;
import pt.iscte.poo.utils.Point2D;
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
            Point2D fishPos = fish.getPosition();
            Point2D trapPos = getPosition();
            //se estiver perto -- morre
            if (Math.abs(fishPos.getX() - trapPos.getX()) + Math.abs(fishPos.getY() - trapPos.getY()) <= 1) {
                getRoom().getEngine().TriggerDeath(fish);
                return false;
            } else {
                // se estiver longe, cc , move
                Point2D newPos = trapPos.plus(dir);
                if (getRoom().isWithinBounds(newPos) && getRoom().getObjectAt(newPos) == null) {
                    setPosition(newPos);
                    return true;
                }
            }
        }
        return false;
    }
   
    
}

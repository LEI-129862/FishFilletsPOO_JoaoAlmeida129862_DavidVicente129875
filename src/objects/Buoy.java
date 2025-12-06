package objects;

import pt.iscte.poo.game.Room;
import pt.iscte.poo.utils.Vector2D;

public class Buoy extends MovableObject {
    
    public Buoy(Room room) {
        super(room);
    }

    @Override
    public String getName() {
        return "buoy";
    }

    @Override
    public int getLayer() {
        return 1;
    }

    @Override
    public boolean isHeavy() {
        return false;
    }
    
    @Override
    public boolean hasGravity() {
        return true;
    }

    @Override
    public boolean interact(GameCharacter fish, Vector2D dir) {
        // A boia não pode ser empurrada de cima para baixo pelo peixe pequeno
        // (porque o peixe pequeno não tem força para afundar a boia)
        if (dir.getY() > 0 && fish instanceof SmallFish) {
            return false; 
        }
        
        return super.interact(fish, dir); 
    }
}
package objects;

import pt.iscte.poo.game.Room;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;
import pt.iscte.poo.utils.Vector2D;
public class Stone extends MovableObject{
    private boolean hasCrabSpawned = false;

    public Stone(Room room) {
        super(room);
    }
    
    public String getName() {
        return "stone";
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
    public boolean interact(GameCharacter fish , Vector2D dir) {
        boolean m = super.interact(fish, dir);
        //so e criado quando empurrado horizontalmente
        if (m && dir.getY() == 0 && !hasCrabSpawned) {
            spawnCrab();
            hasCrabSpawned = true;
        }
        return m;
    }

    public void spawnCrab() {
        Point2D upPos = getPosition().plus(Direction.UP.asVector());
        //so cria se estiver espaço
        if (getRoom().getObjectAt(upPos) == null){
        Crab crab = new Crab(getRoom());
        crab.setPosition(upPos);
        getRoom().addObject(crab);
        }
    }
    }

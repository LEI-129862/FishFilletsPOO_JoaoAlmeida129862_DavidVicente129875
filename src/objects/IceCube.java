package objects;

import pt.iscte.poo.game.Room;
import pt.iscte.poo.utils.Point2D;
import pt.iscte.poo.utils.Vector2D;

public class IceCube extends MovableObject {

    public IceCube(Room room) {
        super(room);
    }

    @Override
    public String getName() {
        return "ice";
    }

    @Override
    public int getLayer() {
        return 1;
    }

    @Override
    public boolean isHeavy() {
        return false; // O peixe pequeno também consegue empurrar
    }

    @Override
    public boolean hasGravity() {
        return true; // O gelo cai se não tiver chao
    }

    @Override
    public boolean interact(GameCharacter fish, Vector2D dir) {
        // Tenta fazer o movimento normal (empurrar 1 casa)
        boolean moved = super.interact(fish, dir);

        
        // Se o objeto se moveu com sucesso  tenta deslizar mais uma casa na mesma direçao, escorrega
        if (moved) {
            Point2D slidePos = getPosition().plus(dir);
            
            // Verifica se a casa extra está livre e dentro do mapa
            if (getRoom().isWithinBounds(slidePos) && getRoom().getObjectAt(slidePos) == null) {
                setPosition(slidePos); // Desliza extra
            }
        }
        
        return moved;
    }
} 


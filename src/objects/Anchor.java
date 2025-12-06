package objects;

import pt.iscte.poo.game.Room;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Vector2D;

public class Anchor extends MovableObject {
	
	private boolean hasMoved = false;
    
    public Anchor(Room room) {
        super(room);
    }
    
    @Override
    public String getName() {
        return "anchor";
    }

    @Override
    public int getLayer() {
        return 1;
    }

    @Override
    public boolean isHeavy() {
        return true;
    }
    
    @Override
    public boolean hasGravity() {
        return true;
    }

    @Override
    public boolean interact(GameCharacter fish, Vector2D dir) {
    	
    	System.out.println("--- Tentativa de interagir com Ancora ---");
        System.out.println("Estado atual hasMoved: " + hasMoved);
        System.out.println("Direção Y: " + dir.getY());

        if (hasMoved) {
            System.out.println("BLOQUEADO: Já se tinha movido antes.");
            return false;
        }

        if (dir.getY() != 0) {
            System.out.println("BLOQUEADO: Tentativa de movimento vertical.");
            return false; 
        }

        boolean success = super.interact(fish, dir);
        System.out.println("Resultado do super.interact: " + success);

        if (success) {
            hasMoved = true;
            System.out.println("SUCESSO: Âncora moveu-se. hasMoved ficou TRUE.");
        } else {
            System.out.println("FALHA: super.interact falhou (parede? peixe fraco?).");
        }

        return success;
    }
    
}
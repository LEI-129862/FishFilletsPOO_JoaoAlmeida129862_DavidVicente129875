package pt.iscte.poo.game;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

import objects.SmallFish;
import objects.BigFish;
import objects.GameCharacter;
import objects.GameObject;
import pt.iscte.poo.gui.ImageGUI;
import pt.iscte.poo.observer.Observed;
import pt.iscte.poo.observer.Observer;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;

public class GameEngine implements Observer {
	
	private Map<String,Room> rooms;
	private Room currentRoom;
	private int lastTickProcessed = 0;
	private GameCharacter currentFish = SmallFish.getInstance();
	private boolean bigFishExited = false;
	private boolean smallFishExited = false;
	private int currentlevelindex = 0;
	
	public GameEngine() {
		rooms = new HashMap<String,Room>();
		loadGame();
		currentRoom = rooms.get("room"+currentlevelindex+".txt");
		resetFishPosition();
		updateGUI();		
	}

	private void loadGame() {
		File[] files = new File("./rooms").listFiles();
		for(File f : files) {
			rooms.put(f.getName(),Room.readRoom(f,this));
		}
	}
	// implementaçao da gravidade
	private void applyGravity() {
		for (GameObject obj : currentRoom.getObjects()) {
			if (obj.hasGravity()) {
					Point2D downPos = obj.getPosition().plus(Direction.DOWN.asVector());
					if (currentRoom.getObjectAt(downPos)== null && currentRoom.isWithinBounds(downPos)) {
						obj.setPosition(downPos);
			}
			}
		}
	}

	public void onFishExit(GameCharacter fish) {
		currentRoom.removeObject(fish);

		if (SmallFish.getInstance()==fish) {  //peixe pequeno sair
			smallFishExited = true;
		}

		if (BigFish.getInstance()==fish) {  //peixe grande sair	
			bigFishExited = true;
		}
		
		if (smallFishExited && bigFishExited) {
			loadNextRoom();
		} else {
			switchFish();
		}
	}

// Em GameEngine.java

private void resetFishPosition() {
    System.out.println("--- A RESETAR POSIÇÕES ---");
    
    // 1. Atualizar a sala
    SmallFish.getInstance().setRoom(currentRoom);
    BigFish.getInstance().setRoom(currentRoom);

    // 2. Buscar posições guardadas na Sala
    Point2D posSmall = currentRoom.getSmallFishStartingPosition();
    Point2D posBig = currentRoom.getBigFishStartingPosition();

    // DEBUG: Escreve na consola para veres se o ficheiro foi bem lido
    System.out.println("Posição Inicial SmallFish: " + posSmall);
    System.out.println("Posição Inicial BigFish: " + posBig);

    // 3. Só mexemos no peixe se a posição for válida (evita erros)
    if (posSmall != null) {
        SmallFish.getInstance().setPosition(posSmall);
        if (!currentRoom.getObjects().contains(SmallFish.getInstance())) {
            currentRoom.addObject(SmallFish.getInstance());
        }
    } else {
        System.err.println("ERRO CRÍTICO: Não encontrei um 'S' no ficheiro " + currentRoom.getName());
    }

    if (posBig != null) {
        BigFish.getInstance().setPosition(posBig);
        if (!currentRoom.getObjects().contains(BigFish.getInstance())) {
            currentRoom.addObject(BigFish.getInstance());
        }
    } else {
        System.err.println("ERRO CRÍTICO: Não encontrei um 'B' no ficheiro " + currentRoom.getName());
    }
    
    // Forçar atualização visual
    updateGUI();
}
	private void loadNextRoom() {
		currentlevelindex++;
		String nextRoomName = "room"+currentlevelindex+".txt";
		if (rooms.containsKey(nextRoomName)) {
			bigFishExited = false;
			smallFishExited = false;
			currentRoom = rooms.get(nextRoomName);
			resetFishPosition();
			currentFish = SmallFish.getInstance();
			updateGUI();
		}
	}
	private void switchFish() {
		if (currentFish == SmallFish.getInstance()) {
			if (!bigFishExited)
			currentFish = BigFish.getInstance();
		} else {
			if (!smallFishExited)
			currentFish = SmallFish.getInstance();
		}
	}
	@Override
	public void update(Observed source) {
		
		if (ImageGUI.getInstance().wasKeyPressed()) {
			int k = ImageGUI.getInstance().keyPressed();
			if (k == 32) {
				currentFish = currentFish == SmallFish.getInstance() ? BigFish.getInstance() : SmallFish.getInstance();
			}
			else if (Direction.isDirection(k)) {
				currentFish.move(Direction.directionFor(k).asVector());
			}
		}
		int t = ImageGUI.getInstance().getTicks();
		while (lastTickProcessed < t) {
			processTick();
			lastTickProcessed++;
		}
		ImageGUI.getInstance().update();
	}

	private void processTick() {		
		applyGravity();
	}

	public void updateGUI() {
		if(currentRoom!=null) {
			ImageGUI.getInstance().clearImages();
			ImageGUI.getInstance().addImages(currentRoom.getObjects());
		}
	}
	
}

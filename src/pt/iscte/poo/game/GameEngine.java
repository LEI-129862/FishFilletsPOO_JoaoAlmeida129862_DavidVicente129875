package pt.iscte.poo.game;

import java.io.File;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import objects.SmallFish;
import objects.BigFish;
import objects.Bomb;
import objects.GameCharacter;
import objects.GameObject;
import objects.MovableObject;
import pt.iscte.poo.gui.ImageGUI;
import pt.iscte.poo.observer.Observed;
import pt.iscte.poo.observer.Observer;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;
import objects.FixedObject;
import objects.Log;
import java.util.List;

public class GameEngine implements Observer {
	private int BigFishSteps;
	private int SmallFishSteps;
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
		for (MovableObject obj : currentRoom.getMovableObjects()) {
			Point2D downPos = obj.getPosition().plus(Direction.DOWN.asVector());
			GameObject bellow = currentRoom.getObjectAt(downPos);
			if (obj.hasGravity()) {
					if ( bellow == null && currentRoom.isWithinBounds(downPos)) {
						obj.setPosition(downPos);
			} else if (bellow instanceof Log && obj.isHeavy()) {
				currentRoom.removeObject(bellow);
			}else if (obj instanceof Bomb && bellow != null){
				explodeBomb((Bomb)obj);
				return;
			}
			}
		}
	}

	private void explodeBomb(Bomb bomb) {
		currentRoom.removeObject(bomb);
		List<Point2D> wideNeighbourhood = bomb.getPosition().getWideNeighbourhoodPoints();
		for (Point2D p : wideNeighbourhood) {
			GameObject target = currentRoom.getObjectAt(p);
			if (target instanceof GameCharacter) {
				resetLevel();
				return;
			}
			if (target != null) {
				currentRoom.removeObject(target);
			}	
		}
	}

	private void resetLevel() {
		rooms.clear();
		loadGame();
		String currentRoomName = "room"+currentlevelindex+".txt";
		currentRoom = rooms.get(currentRoomName);	
		resetFishPosition();
		bigFishExited = false;
		smallFishExited = false;
		resetFishPosition();
		currentFish = SmallFish.getInstance();
		updateGUI();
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

	private void resetFishPosition() {
			SmallFish.getInstance().setRoom(currentRoom);
			BigFish.getInstance().setRoom(currentRoom);
			SmallFish.getInstance().setPosition(currentRoom.getSmallFishStartingPosition());
			BigFish.getInstance().setPosition(currentRoom.getBigFishStartingPosition());
			if (!currentRoom.getObjects().contains(SmallFish.getInstance())) {
        		currentRoom.addObject(SmallFish.getInstance());
    }
    		if (!currentRoom.getObjects().contains(BigFish.getInstance())) {
        		currentRoom.addObject(BigFish.getInstance());
    }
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
			if (k == 82) {
				resetLevel();
				return;
			}
			if (k == 32) {
				currentFish = currentFish == SmallFish.getInstance() ? BigFish.getInstance() : SmallFish.getInstance();
			}
			else if (Direction.isDirection(k)) {
				currentFish.move(Direction.directionFor(k).asVector());
				if (currentFish == SmallFish.getInstance()) {
					SmallFishSteps++;
				} else {
					BigFishSteps++;
				}
				ImageGUI.getInstance().setStatusMessage("Passos do peixe pequeno: " + SmallFishSteps + " Passos do peixe grande: " + BigFishSteps);
			}
		}
		int t = ImageGUI.getInstance().getTicks();
		while (lastTickProcessed < t) {
			processTick();
			lastTickProcessed++;
		}
		ImageGUI.getInstance().update();
	}

	private void checkCrush(GameCharacter fish) {
		int lightObjects = 0;
		int heavyObjects = 0;

		Point2D checkPos = fish.getPosition().plus(Direction.UP.asVector());

		while (currentRoom.isWithinBounds(checkPos)){
			GameObject obj = currentRoom.getObjectAt(checkPos);
			if (obj == null) {
				break;
			}
			if (obj instanceof FixedObject){
				break;
			}
				if (obj instanceof MovableObject) {	
					if (((MovableObject) obj).isHeavy()) {
					heavyObjects++;
						} else {
					lightObjects++;
				}
			}
			checkPos = checkPos.plus(Direction.UP.asVector());
		}
		boolean dies = false;

		if (fish instanceof SmallFish){
			if (heavyObjects > 0) {
				dies = true;
			} else if (lightObjects > 1) {
				dies = true;
			}
			
		} else if (fish instanceof BigFish) {
			if (heavyObjects > 1) {
				dies = true;
			}
		}
		if (dies) {
			resetLevel();
		}
		}

	private void processTick() {		
		applyGravity();
		checkCrush(SmallFish.getInstance());
		checkCrush(BigFish.getInstance());
	}

	public void updateGUI() {
		if(currentRoom!=null) {
			ImageGUI.getInstance().clearImages();
			ImageGUI.getInstance().addImages(currentRoom.getObjects());
		}
	}
	
}

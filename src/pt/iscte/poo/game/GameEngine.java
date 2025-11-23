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
	
	public GameEngine() {
		rooms = new HashMap<String,Room>();
		loadGame();
		currentRoom = rooms.get("room0.txt");
		updateGUI();		
		SmallFish.getInstance().setRoom(currentRoom);
		BigFish.getInstance().setRoom(currentRoom);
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

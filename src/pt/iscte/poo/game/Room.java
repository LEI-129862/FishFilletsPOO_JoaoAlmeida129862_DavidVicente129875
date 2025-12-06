package pt.iscte.poo.game;
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import objects.Water;
import objects.Anchor;
import objects.BigFish;
import objects.Bomb;
import objects.Buoy;
import objects.Cup;
import objects.GameObject;
import objects.Log;
import objects.SmallFish;
import objects.SteelHorizontal;
import objects.SteelVertical;
import objects.Stone;
import objects.Trap;
import objects.Wall;
import objects.WallWithHole;
import pt.iscte.poo.utils.Point2D;
import objects.MovableObject;
import objects.IceCube;

public class Room {
	
	private List<GameObject> objects;
	private String roomName;
	private GameEngine engine;
	private Point2D smallFishStartingPosition;
	private Point2D bigFishStartingPosition;
	private List<MovableObject> movableObjects;
	
	public Room() {
		objects = new ArrayList<GameObject>();
		movableObjects = new ArrayList<MovableObject>();
	}

	private void setName(String name) {
		roomName = name;
	}
	
	public String getName() {
		return roomName;
	}
	
	private void setEngine(GameEngine engine) {
		this.engine = engine;
	}

	public GameEngine getEngine() {
		return engine;
	}

	public void addObject(GameObject obj) {
		objects.add(obj);
		if (obj instanceof MovableObject) {
			movableObjects.add((MovableObject) obj);
		}
		engine.updateGUI();
	}
	
	public void removeObject(GameObject obj) {
		objects.remove(obj);
		if (obj instanceof MovableObject) {
			movableObjects.remove((MovableObject) obj);
		}
		engine.updateGUI();
	}
	
	public List<GameObject> getObjects() {
		return objects;
	}

	public List<MovableObject> getMovableObjects() {
		return movableObjects;
	}

	public void setSmallFishStartingPosition(Point2D heroStartingPosition) {
		this.smallFishStartingPosition = heroStartingPosition;
	}
	
	public Point2D getSmallFishStartingPosition() {
		return smallFishStartingPosition;
	}
	
	public void setBigFishStartingPosition(Point2D heroStartingPosition) {
		this.bigFishStartingPosition = heroStartingPosition;
	}
	
	public Point2D getBigFishStartingPosition() {
		return bigFishStartingPosition;
	}

	public boolean isWithinBounds(Point2D p) {
		return p.getX() >= 0 && p.getY() >= 0 && p.getX() <= 9 && p.getY() <= 9;
	}

	public GameObject getObjectAt(Point2D p) {
		for (GameObject obj : objects) {
			if (obj.getPosition().equals(p) && obj.getLayer() != 0) {
				return obj;
			}
		}
		return null;
	}
	
	public static Room readRoom(File f, GameEngine engine) {
    Room r = new Room();
    r.setEngine(engine);
    r.setName(f.getName());
//ler ficheiro e definir onde tudo fica de acordo com o ficheiro
    try (Scanner sc = new Scanner(f)) {
        int y = 0;
        while (sc.hasNextLine()) {
            String line = sc.nextLine();
            for (int x = 0; x < line.length(); x++) {
                char c = line.charAt(x);
                Point2D pos = new Point2D(x, y);
                GameObject obj = null;
				//agua em todos os casos, para ficar no background, pois tem layer = 0
				GameObject water = new Water(r);
        		water.setPosition(pos);
       			 r.addObject(water);
                switch (c) {
										
                    case 'B': // peixe grande
	                    r.setBigFishStartingPosition(pos);
                        break;
                    case 'S': // peixe pequeno
                        r.setSmallFishStartingPosition(pos);
                        break;

                    case 'W': obj = new Wall(r); break;
                    case 'H': obj = new SteelHorizontal(r); break;
                    case 'V': obj = new SteelVertical(r); break;
                    case 'C': obj = new Cup(r); break;
                    case 'R': obj = new Stone(r); break;
                    case 'A': obj = new Anchor(r); break;
                    case 'b': obj = new Bomb(r); break;
                    case 'T': obj = new Trap(r); break;
                    case 'Y': obj = new Log(r); break;
                    case 'X': obj = new WallWithHole(r); break;
					case 'O': obj = new Buoy(r);break;
					case 'I': obj = new IceCube(r);break;
                   
                }

                if (obj != null) {
                    obj.setPosition(pos);
                    r.addObject(obj);
                }
            }
            y++;
        }
    } catch (FileNotFoundException e) {
		System.out.println("Room " + f.getName() + " not found.");
    }

    return r;
	}
		
	}
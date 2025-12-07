package pt.iscte.poo.game;

import java.io.File;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.swing.JOptionPane;
import objects.SmallFish;
import objects.Wall;
import objects.BigFish;
import objects.Bomb;
import objects.Buoy;
import objects.Crab;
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
import objects.Cup;
import objects.WallWithHole;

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
	private List<Score> scores = new ArrayList<Score>();
	private int initialTick = 0;
	
	
	public GameEngine() {
		rooms = new HashMap<String,Room>();
		loadScores();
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
			if (obj.hasGravity()) {
			Point2D downPos = obj.getPosition().plus(Direction.DOWN.asVector());
			GameObject bellow = currentRoom.getObjectAt(downPos);
			Point2D upPos = obj.getPosition().plus(Direction.UP.asVector());

			if (obj instanceof Buoy){
				Buoy b = (Buoy)obj;
				GameObject above = currentRoom.getObjectAt(upPos);
				if(above instanceof MovableObject){
					if (bellow == null && currentRoom.isWithinBounds(downPos)) {
						b.setPosition(downPos);
					}
				}else if (above == null && currentRoom.isWithinBounds(upPos)) {
					b.setPosition(upPos);
				}
				continue;
			}
			if (bellow instanceof SmallFish){ //peixe pequeno dentro de um buraco nao morre esmagado
				for (GameObject o : currentRoom.getObjects()) {
					if (o.getPosition().equals(downPos) && o instanceof WallWithHole) {
						bellow = o;
						break;
					}
				}
			}
			
				if (obj instanceof Bomb){
				Bomb b = (Bomb)obj;
				if (bellow == null && currentRoom.isWithinBounds(downPos)) {
					b.setPosition(downPos);
					b.setFalling(true);
				}else{
					if (b.isFalling()){
						explodeBomb(b);
						return;
					}
						b.setFalling(false);
					}
					continue;
				}
				if ( bellow == null && currentRoom.isWithinBounds(downPos)) {
						obj.setPosition(downPos);
				} else if (bellow instanceof Log && obj.isHeavy()) {
					currentRoom.removeObject(bellow);
				}else if (obj instanceof Bomb && bellow != null){
					explodeBomb((Bomb)obj);
					return;
				}else if (obj instanceof Cup && bellow instanceof WallWithHole){
					obj.setPosition(downPos);
				} 
			}
		}
	}

	
	private void explodeBomb(Bomb bomb) {
	    currentRoom.removeObject(bomb); // Remove a bomba do mapa

	    // Criar a lista apenas com as 4 posições (Cima, Baixo, Esquerda, Direita)
	    List<Point2D> explosionPoints = new ArrayList<>();
	    Point2D pos = bomb.getPosition();

	    explosionPoints.add(pos.plus(Direction.UP.asVector()));
	    explosionPoints.add(pos.plus(Direction.DOWN.asVector()));
	    explosionPoints.add(pos.plus(Direction.LEFT.asVector()));
	    explosionPoints.add(pos.plus(Direction.RIGHT.asVector()));

	    // Iterar sobre esses 4 pontos
	    for (Point2D p : explosionPoints) {
	        GameObject target = currentRoom.getObjectAt(p);
	        
	        // Se acertar num peixe, mata-o
	        if (target instanceof GameCharacter) {
	            TriggerDeath((GameCharacter) target);
	            return;
	        }
	        
	        // Se houver lá outro objeto (ex: parede destrutível, caixa, etc.), remove-o
	        if (target != null) {
	            currentRoom.removeObject(target);
	        }   
	    }
	}

	
	public void resetLevel() {
	    rooms.clear();
	    loadGame();
	    String currentRoomName = "room" + currentlevelindex + ".txt";
	    currentRoom = rooms.get(currentRoomName);
	    
	    resetFishPosition();
	    bigFishExited = false;
	    smallFishExited = false;
	    currentFish = SmallFish.getInstance();
	    initialTick = -1; 
	    
	    updateGUI();
	}

	
	public void TriggerDeath(GameCharacter fish){
		if (fish instanceof SmallFish){
			((SmallFish)fish).setDead(true);
		}else if (fish instanceof BigFish){
			((BigFish)fish).setDead(true);
		}

		updateGUI();
		ImageGUI.getInstance().update();
		ImageGUI.getInstance().setStatusMessage("O peixe morreu!");

		try{
			Thread.sleep(1000);
		}catch(Exception e){
		}
		resetLevel();
	}

	
	public void onFishExit(GameCharacter fish) {
	    currentRoom.removeObject(fish);
	    
	    // Atualiza logo a GUI para o peixe desaparecer visualmente
	    updateGUI(); 

	    if (SmallFish.getInstance() == fish) {
	        smallFishExited = true;
	    }
	    if (BigFish.getInstance() == fish) {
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

			SmallFish.getInstance().setDead(false);
			BigFish.getInstance().setDead(false);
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
		if(!rooms.containsKey(nextRoomName))
			proccessWin();
	}
	
	private void switchFish() {
	    if (currentFish == SmallFish.getInstance()) {
	        if (!bigFishExited)
	            currentFish = BigFish.getInstance();
	    } else {
	        if (!smallFishExited)
	            currentFish = SmallFish.getInstance();
	    }
	    updateGUI(); 
	}
	
	@Override
	public void update(Observed source) {

	    // --- Lógica de Input (Teclas) ---
	    if (ImageGUI.getInstance().wasKeyPressed()) {
	        int k = ImageGUI.getInstance().keyPressed();

	        if (k == 82) { // Tecla R (Reset)
	            resetLevel(); 
	            return;
	        }

	        if (k == 32) { // Tecla Espaço (Trocar Peixe)
	            currentFish = currentFish == SmallFish.getInstance() ? BigFish.getInstance() : SmallFish.getInstance();
	        } 
	        else if (Direction.isDirection(k)) {
                // 1. Guardar quem era o peixe ANTES de se mexer e em que nível
                GameCharacter fishBeforeMove = currentFish;
                int levelBefore = currentlevelindex;

                // --- ALTERAÇÃO AQUI ---
                // 2. Guardar a posição inicial ANTES do movimento
                Point2D positionBefore = currentFish.getPosition();

                // 3. Realizar o movimento
                currentFish.move(Direction.directionFor(k).asVector());
                
                // 4. Verificações de mudança de nível ou troca de peixe (Mantém isto)
                if (currentlevelindex != levelBefore) {
                    return; 
                }
                if (currentFish != fishBeforeMove) {
                    return;
                }

				moveEnemy();
                // 5. SÓ CONTAR PASSOS SE A POSIÇÃO MUDOU
                // Se a posição atual for diferente da anterior, é porque ele andou.
                if (!currentFish.getPosition().equals(positionBefore)) {
                    if (currentFish == SmallFish.getInstance()) {
                        SmallFishSteps++;   
                    } else {
                        BigFishSteps++;
                    }
                }
            }
	    }

	    // --- Atualizar Ticks do Motor de Jogo ---
	    int t = ImageGUI.getInstance().getTicks();
	    while (lastTickProcessed < t) {
	        processTick();
	        lastTickProcessed++;
	    }

	    // --- LÓGICA DO TIMER ---

	    // 1. Definir o início se for a primeira vez ou após reset
	     if (initialTick == -1) {
	        initialTick = t;
	     }

	    // 2. Calcular a diferença (Tempo decorrido)
	    int rawTime = t - initialTick;
	    int seconds = rawTime; 

	    // --- VISUALIZAÇÃO ---
	    // Criar a mensagem com o tempo
	    String msg = "Peq: " + SmallFishSteps + 
	                 " | Grd: " + BigFishSteps + 
	                 " | Tempo: " + seconds + "s";

	    // Enviar para o ecrã
	    ImageGUI.getInstance().setStatusMessage(msg);
	    ImageGUI.getInstance().update();
	}
	
	
	private void checkCrush(GameCharacter fish) {
		for (GameObject obj : currentRoom.getObjects()) { // impede o peixe de morrer em um buraco
			if (obj instanceof WallWithHole && obj.getPosition().equals(fish.getPosition())) {
				return;
			}
		}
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
			TriggerDeath(fish);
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

	
	private void loadScores(){
		File f = new File("scores.txt");
		if(!f.exists())
			return;

		try(Scanner sc = new Scanner(f)){
			while(sc.hasNextLine()){
				String line = sc.nextLine();
				String[] parts = line.split(",");
				if(parts.length == 3){
				try{
					String name = parts[0];
					int time = Integer.parseInt(parts[1]);
					int ticks = Integer.parseInt(parts[2]);
					scores.add(new Score(name,time,ticks));
				}catch(NumberFormatException e){
					System.err.println("Erro ao ler ficheiro");
				}
				}
			}
		}catch(FileNotFoundException e){
			System.err.println("ficheiro nao encontrado");
		}
	}
	
	
	private void SaveScores(){
		try(PrintWriter pw = new PrintWriter(new File("scores.txt"))){
			for(Score s : scores){
				pw.println(s.getPlayerName() + "," + s.getTicks() + "," + s.getTime());
			}
		}catch(FileNotFoundException e){
			System.err.println("Error saving scores");
		}
	}
	
	
	private void proccessWin(){
		String name = JOptionPane.showInputDialog(null,"Vitoria! Insira o seu nome :");
		if (name == null || name.trim().isEmpty()){
			name = "Anonimo";
		}
		int finalTime = ImageGUI.getInstance().getTicks() - initialTick;
		int totalSteps = SmallFishSteps + BigFishSteps;
		Score existingScore = null;
		for(Score s : scores){
			if (s.getPlayerName().equals(name)){
				existingScore = s;
				break;
			}
		}
		boolean shouldAdd = true;
		if (existingScore != null){
			int response = JOptionPane.showConfirmDialog(null,"O Jogador:" + name + " ja esta na tabela. \n Deseja substituir a pontuacao atual?", "Substituir pontuacao?",JOptionPane.YES_NO_OPTION);
			if (response == JOptionPane.NO_OPTION){
				shouldAdd = false;
			} else {
				scores.remove(existingScore);
				shouldAdd = true;
			}
		}
		if (shouldAdd){
		scores.add(new Score(name,finalTime,totalSteps));
		Collections.sort(scores);
		if (scores.size() > 10)
			scores = scores.subList(0, 10);
		SaveScores();
}

		StringBuilder sb = new StringBuilder();
        sb.append("TOP 10 MELHORES TEMPOS\n");
        
        int i = 1;
        for (Score s : scores) {
            sb.append(String.format("%d. %s\n", i, s.toString()));
            i++;
        }
        
        JOptionPane.showMessageDialog(null, sb.toString());

		System.exit(0);
	}

	
	public void moveEnemy() {
		//copia segura , pois tem bugado
		List<GameObject> enemiesCopy = new ArrayList<>(currentRoom.getObjects());
		for (GameObject obj : enemiesCopy) {
			if (obj instanceof Crab){
				//verficar se o caranguejo existe antes de movelo
				if (currentRoom.getObjects().contains(obj)) {
				((Crab)obj).moveRandom();
				}
			}
		}
		
	}
}

package pt.iscte.poo.game;

public class Score implements Comparable<Score> {
    
    private String playerName;
    private int ticks;
    private int time;
    
    public Score(String playerName, int ticks, int time) {
        this.ticks = ticks;
        this.playerName = playerName;
        this.time = time;
    }
    
    public String getPlayerName() {
        return playerName;
    }
    public int getTicks() {
        return ticks;
    }
    
    public int getTime() {
    	return time;
    }

    @Override
    public int compareTo(Score o) {
        return Integer.compare(this.ticks, o.ticks);
    }
    @Override
    public String toString() {
        return time + ticks + playerName;
    }

}

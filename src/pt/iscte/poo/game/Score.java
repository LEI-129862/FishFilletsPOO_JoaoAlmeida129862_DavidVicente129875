package pt.iscte.poo.game;

public class Score implements Comparable<Score> {
    
    private String playerName;
    private int ticks;
    
    public Score(String playerName, int ticks) {
        this.ticks = ticks;
        this.playerName = playerName;
    }
    
    public String getPlayerName() {
        return playerName;
    }
    public int getTicks() {
        return ticks;
    }

    @Override
    public int compareTo(Score o) {
        return Integer.compare(this.ticks, o.ticks);
    }
    @Override
    public String toString() {
        return playerName + ": " + ticks;
    }

}

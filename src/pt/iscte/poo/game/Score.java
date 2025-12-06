package pt.iscte.poo.game;

public class Score implements Comparable<Score> {
    
    private String playerName;
    private int ticks;
    private int time;
    
    public Score(String playerName, int time,int ticks) {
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
        if (this.time != o.time)
            return Integer.compare(this.time, o.time);
        if (this.ticks != o.ticks)
            return Integer.compare(this.ticks, o.ticks);
        return this.playerName.compareTo(o.playerName);
    }
    @Override
    public String toString() {
        return playerName + "," +" Tempo: " + time + "," + " Passos: " + ticks;
    }

}

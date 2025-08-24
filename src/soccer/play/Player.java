package soccer.play;

public class Player {
    private final String name;
    private int goalScored;

    public Player(String name){
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public int getGoalScored() {
        return goalScored;
    }
    public void addGoal(){
        goalScored++;
    }
    @Override
    public String toString() {
        return name;
    }
}

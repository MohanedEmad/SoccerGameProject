package soccer.play;
import java.util.ArrayList;
import java.util.List;

public class Team implements Comparable<Team> {
    private final String name;
    private final List<Player> players = new ArrayList<>();
    private int points;
    private int goalsFor;

    public Team(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
    public List<Player> getPlayers() {
        return players;
    }
    public int getPoints() {
        return points;
    }
    public int getGoalsFor() {
        return goalsFor;
    }

    public void addPlayer(Player p) {
        players.add(p);
    }

    public void recordGoal(Player p) {
        goalsFor++;
        if (p != null)
            p.addGoal();
    }

    public void addPoints(int p) {
        points += p;
    }

    @Override
    public int compareTo(Team other) {
        int byPoints = Integer.compare(other.points, this.points);
        return (byPoints != 0) ? byPoints : Integer.compare(other.goalsFor, this.goalsFor);
    }
}

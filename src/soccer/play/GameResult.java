package soccer.play;

public class GameResult {
    private final Team home;
    private final Team away;
    private final int homeGoals;
    private final int awayGoals;

    public GameResult(Team home, Team away, int homeGoals, int awayGoals){
        this.home = home;
        this.away = away;
        this.homeGoals = homeGoals;
        this.awayGoals = awayGoals;
    }
    @Override
    public String toString() {
        return home.getName() + " " + homeGoals + " - " + awayGoals + " " + away.getName();
    }
}

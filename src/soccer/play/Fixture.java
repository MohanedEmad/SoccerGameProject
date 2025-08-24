package soccer.play;

public class Fixture {
    private final Team home;
    private final Team away;
    private boolean played = false;

    public Fixture(Team home, Team away) {
        this.home = home;
        this.away = away;
    }

    public Team getHome() {
        return home;
    }
    public Team getAway() {
        return away;
    }
    public boolean isPlayed() {
        return played;
    }
    public void setPlayed(boolean played) {
        this.played = played;
    }

    @Override
    public String toString() {
        return home.getName() + " vs " + away.getName();
    }
}

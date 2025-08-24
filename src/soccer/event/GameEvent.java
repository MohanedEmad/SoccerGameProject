package soccer.event;
import soccer.play.Player;
import soccer.play.Team;

public abstract class GameEvent {
    protected Team team;
    protected Player player;
    protected int minute;

    public GameEvent(Team team, Player player, int minute) {
        this.team = team;
        this.player = player;
        this.minute = minute;

    }

    public Team getTeam() {
        return team;
    }

    public Player getPlayer() {
        return player;
    }

    public int getMinute() {
        return minute;
    }

    public abstract String getEventName();

//    Override
    public String toString() {
        String who = (player != null ? player.getName() : team.getName());
        return String.format("%02d' %-10s - %s", minute, getEventName(), who);
    }
}

package soccer.play;

import soccer.event.*;
import soccer.util.Settings;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Game {
    private final Team home;
    private final Team away;
    private final List<GameEvent> events = new ArrayList<>();
    private int homeGoals;
    private int awayGoals;
    private static final Random RAND = new Random();

    public Game(Team home, Team away) {
        this.home = home;
        this.away = away;
    }
    public GameResult play() {
        events.clear();
        homeGoals = awayGoals = 0;

        events.add(new Kickoff(home, 0));

        int total = Settings.MIN_EVENTS + RAND.nextInt(Settings.EXTRA_EVENTS_RANGE);
        for (int i = 0; i < total; i++) {
            int minute = 1 + RAND.nextInt(90);
            boolean forHome = RAND.nextBoolean();
            Team t = forHome ? home : away;
            Player p = t.getPlayers().get(RAND.nextInt(t.getPlayers().size()));

            int type = RAND.nextInt(3);
            if (type == 1) {
                events.add(new Goal(t, p, minute));
                if (forHome) {
                    homeGoals++;
                    home.recordGoal(p);
                } else {
                    awayGoals++;
                    away.recordGoal(p);
                }
            } else {
                events.add(new Possession(t, p, minute));
            }
        }

        if (homeGoals > awayGoals) home.addPoints(3);
        else if (awayGoals > homeGoals) away.addPoints(3);
        else {
            home.addPoints(1);
            away.addPoints(1);
        }

        return new GameResult(home, away, homeGoals, awayGoals);
    }
    public List<GameEvent> getEvents() {
        return events;
    }
}


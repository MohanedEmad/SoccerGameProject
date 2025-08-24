package soccer.play;

import soccer.event.GameEvent;
import java.util.*;

public class League {
    private final List<Team> teams = new ArrayList<>();
    private final List<Fixture> fixtures = new ArrayList<>();
    private int currentRound = 0;

    public void addTeam(Team t) {
        teams.add(t);
    }

    public void generateFixtures() {
        fixtures.clear();
        for (int i = 0; i < teams.size(); i++) {
            for (int j = i+1; j < teams.size(); j++) {
                fixtures.add(new Fixture(teams.get(i), teams.get(j)));
            }
        }
    }

    public boolean playNextRound(Scanner sc) {
        List<Fixture> available = new ArrayList<>();
        for (Fixture f : fixtures) {
            if (!f.isPlayed()) available.add(f);
        }
        if (available.isEmpty()) {
            System.out.println("\nLeague finished! No more matches.");
            return false;
        }

        currentRound++;
        System.out.println("\n===== Round " + currentRound + " =====");

        Set<Team> used = new HashSet<>();
        while (true) {
            System.out.println("\nAvailable matches:");
            int idx = 1;
            List<Fixture> roundOptions = new ArrayList<>();
            for (Fixture f : available) {
                if (!f.isPlayed() && !used.contains(f.getHome()) && !used.contains(f.getAway())) {
                    System.out.println(idx + ". " + f);
                    roundOptions.add(f);
                    idx++;
                }
            }

            if (roundOptions.isEmpty()) {
                System.out.println("No more matches this round.");
                break;
            }

            System.out.print("Choose match number (or 0 to end round): ");
            int choice = Integer.parseInt(sc.nextLine().trim());
            if (choice == 0) break;

            if (choice < 1 || choice > roundOptions.size()) {
                System.out.println("Invalid choice. Try again.");
                continue;
            }

            Fixture selected = roundOptions.get(choice - 1);

            Game g = new Game(selected.getHome(), selected.getAway());
            GameResult r = g.play();

            System.out.println("\n>>> Match result: " + r);
            System.out.println("---- Match Events ----");
            g.getEvents().stream()
                    .sorted(Comparator.comparingInt(GameEvent::getMinute))
                    .forEach(System.out::println);

            selected.setPlayed(true);
            used.add(selected.getHome());
            used.add(selected.getAway());
        }

        printTable();
        return true;
    }

    public void printTable() {
        List<Team> sorted = new ArrayList<>(teams);
        Collections.sort(sorted);

        System.out.println("\nLeague Table after Round " + currentRound);
        System.out.println("------------------------------------------");
        System.out.println("| Team               | Points | Goals    |");
        System.out.println("------------------------------------------");
        for (Team t : sorted) {
            System.out.printf("| %-18s | %-6d | %-7d |\n",
                    t.getName(), t.getPoints(), t.getGoalsFor());
        }
        System.out.println("------------------------------------------");
    }

    public boolean isFinished() {
        return fixtures.stream().allMatch(Fixture::isPlayed);
    }
}

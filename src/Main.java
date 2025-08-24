import soccer.play.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        League league = new League();

        System.out.print("Enter number of teams: ");
        int n = Integer.parseInt(sc.nextLine().trim());

        for (int i = 0; i < n; i++) {
            System.out.print("Enter team name: ");
            Team t = new Team(sc.nextLine().trim());

            System.out.println("Enter 11 players:");
            for (int j = 0; j < 11; j++) {
                System.out.print("Player " + (j+1) + ": ");
                t.addPlayer(new Player(sc.nextLine().trim()));
            }
            league.addTeam(t);
        }

        league.generateFixtures();

        while (!league.isFinished()) {
            league.playNextRound(sc);
        }

        System.out.println("\nLeague Finished! Final Table:");
        league.printTable();
    }
}

package mechanics;

import characters.allies.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class TeamBuilder {
    public static final int MAX_TEAM_SIZE = 3;

    public static List<PlayerCharacter> buildTeam() {
        List<PlayerCharacter> team = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        System.out.println("Create your team (Max " + MAX_TEAM_SIZE + " members).");

        while (team.size() < MAX_TEAM_SIZE) {
            System.out.println("\nChoose a role to add:");
            System.out.println("1. Attacker");
            System.out.println("2. Healer");
            System.out.println("3. Support");
            System.out.println("4. Defender");

            String choice = scanner.nextLine();

            System.out.print("Enter character name: ");
            String name = scanner.nextLine();

            PlayerCharacter newMember = null;

            switch (choice) {
                case "1":
                    newMember = new Attacker(name);
                    break;
                case "2":
                    newMember = new Healer(name);
                    break;
                case "3":
                    newMember = new Support(name);
                    break;
                case "4":
                    newMember = new Defender(name);
                    break;
                default:
                    System.out.println("Invalid option. Try again.");
                    continue;
            }

            team.add(newMember);
            System.out.println(name + " the " + newMember.getClass().getSimpleName() + " added to the team! (" + team.size() + "/" + MAX_TEAM_SIZE + ")");
        }

        return team;
    }
}

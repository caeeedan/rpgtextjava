package java;

import characters.allies.*;
import characters.enemies.*;
import characters.*;
import mechanics.*;

import java.util.*;

public class RPGGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // TEAM BUILDER
        List<PlayerCharacter> team = TeamBuilder.buildTeam();
        SkillPointManager skillPointManager = new SkillPointManager();

        EnemyCharacter enemy = new Bandit(); // You can randomize or let player pick enemy

        System.out.println("\nA wild " + enemy.name + " appears!");
        // MechanicSimulator simulator = new MechanicSimulator(team, enemy, skillPointManager);
        // The MechanicSimulator class provided is only static, so you need to implement the game loop here.

        boolean battleActive = enemy.isAlive() && team.stream().anyMatch(PlayerCharacter::isAlive);
        int turn = 1;
        while (battleActive) {
            System.out.println("\n--- Turn " + turn + " ---");
            // Player turn
            for (PlayerCharacter pc : team) {
                if (!pc.isAlive()) continue;
                System.out.println(pc.name + "'s turn. Choose action: 1) Attack 2) Ability 3) Spare");
                String input = scanner.nextLine();
                ActionType actionType;
                switch (input) {
                    case "1": actionType = ActionType.ATTACK; break;
                    case "2": actionType = ActionType.ABILITY; break;
                    case "3": actionType = ActionType.SPARE; break;
                    default: actionType = ActionType.ATTACK;
                }
                TurnResult result = pc.performAction(actionType, turn);
                System.out.println(result.summary);
                // If attacking, deal damage to enemy
                if (actionType == ActionType.ATTACK && enemy.isAlive()) {
                    enemy.takeDamage(pc.attack);
                }
            }
            // Enemy turn
            if (enemy.isAlive()) {
                System.out.println(enemy.name + "'s turn!");
                // For demo, enemy attacks first alive player
                PlayerCharacter[] teamArr = team.stream().filter(PlayerCharacter::isAlive).toArray(PlayerCharacter[]::new);
                if (teamArr.length > 0) {
                    enemy.takeTurn(teamArr, new BaseCharacter[]{enemy}, turn);
                }
            }
            // Check battle status
            battleActive = enemy.isAlive() && team.stream().anyMatch(PlayerCharacter::isAlive);
            turn++;
        }

        // Display result
        if (enemy.isAlive()) {
            System.out.println("Your team was defeated!");
        } else {
            System.out.println("Victory! The enemy was defeated!");
        }
        scanner.close();
    }
}

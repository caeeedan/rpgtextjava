package characters.enemies;

import characters.EnemyCharacter;
import characters.PlayerCharacter;

public class Knight extends EnemyCharacter {
    private PlayerCharacter pendingTarget = null;
    private boolean charging = false;

    public Knight() {
        // HP: 2100, ATK: 85, DEF: 28, Crit: 7%, Crit Mult: 180%
        super("Knight", 2100, 85, 28, 7, 180);
    }

    @Override
    public void useAbility(PlayerCharacter[] players) {
        if (!charging) {
            // Start charging attack
            pendingTarget = chooseRandomTarget(players);
            if (pendingTarget != null) {
                System.out.println(name + " is preparing a heavy strike against " + pendingTarget.name + "!");
                charging = true;
            }
        } else {
            // Execute delayed attack
            if (pendingTarget != null && pendingTarget.isAlive()) {
                System.out.println(name + " unleashes the charged attack on " + pendingTarget.name + "!");
                int damage = attack + 50;
                pendingTarget.takeDamage(damage);
            }
            charging = false;
            pendingTarget = null;
        }
    }

    private PlayerCharacter chooseRandomTarget(PlayerCharacter[] players) {
        // ...implement random selection...
        return players.length > 0 ? players[0] : null;
    }
}

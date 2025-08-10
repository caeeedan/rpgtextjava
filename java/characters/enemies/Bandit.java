package characters.enemies;

import characters.EnemyCharacter;
import characters.PlayerCharacter;

public class Bandit extends EnemyCharacter {
    public Bandit() {
        // HP: 520, ATK: 60, DEF: 10, Crit: 10%, Crit Mult: 140%
        super("Bandit", 520, 60, 10, 10, 140);
    }

    @Override
    public void useAbility(PlayerCharacter[] players) {
        // Choose a random target
        PlayerCharacter target = chooseRandomTarget(players);
        if (target == null) return;

        System.out.println(name + " throws a knife at " + target.name + "!");
        int damage = attack + 20; // Knife throw bonus damage
        target.takeDamage(damage);
    }

    private PlayerCharacter chooseRandomTarget(PlayerCharacter[] players) {
        // ...implement random selection...
        return players.length > 0 ? players[0] : null;
    }
}

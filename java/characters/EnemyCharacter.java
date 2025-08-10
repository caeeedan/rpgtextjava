package characters;

import mechanics.TurnResult;

public abstract class EnemyCharacter extends BaseCharacter {

    public EnemyCharacter(String name, int hp, int atk, int def, int critChance, int critMultiplier) {
        super(name, hp, atk, def, critChance, critMultiplier);
    }

    public abstract TurnResult takeTurn(BaseCharacter[] allies, BaseCharacter[] enemies, int turn);
}

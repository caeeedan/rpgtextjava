package characters;

import mechanics.Effect;
import java.util.ArrayList;
import java.util.List;

public abstract class BaseCharacter {
    protected String name;
    protected int maxHP;
    protected int currentHP;
    protected int attack;
    protected int defense;
    protected int critChance; // percentage
    protected int critMultiplier; // percentage
    protected List<Effect> activeEffects;

    public BaseCharacter(String name, int hp, int atk, int def, int critChance, int critMultiplier) {
        this.name = name;
        this.maxHP = hp;
        this.currentHP = hp;
        this.attack = atk;
        this.defense = def;
        this.critChance = critChance;
        this.critMultiplier = critMultiplier;
        this.activeEffects = new ArrayList<>();
    }

    public boolean isAlive() {
        return currentHP > 0;
    }

    public void takeDamage(int damage) {
        int damageTaken = Math.max(0, damage - defense);
        currentHP = Math.max(0, currentHP - damageTaken);
        System.out.println(name + " takes " + damageTaken + " damage (HP: " + currentHP + "/" + maxHP + ")");
    }

    public void heal(int amount) {
        currentHP = Math.min(maxHP, currentHP + amount);
        System.out.println(name + " heals " + amount + " HP (HP: " + currentHP + "/" + maxHP + ")");
    }
}

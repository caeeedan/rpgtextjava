import java.util.List;

public class Skill {
    public String name;
    public TurnMechanic mechanic;
    public List<Effect> effects;
    public int cost; // Skill Points required
    public int cooldown; // Turns before reuse
    public int lastUsedTurn;

    public Skill(String name, TurnMechanic mechanic, List<Effect> effects, int cost, int cooldown) {
        this.name = name;
        this.mechanic = mechanic;
        this.effects = effects;
        this.cost = cost;
        this.cooldown = cooldown;
        this.lastUsedTurn = -99;
    }

    public boolean isUsable(int currentTurn) {
        return (currentTurn - lastUsedTurn) >= cooldown;
    }

    public void markUsed(int turn) {
        lastUsedTurn = turn;
    }
}
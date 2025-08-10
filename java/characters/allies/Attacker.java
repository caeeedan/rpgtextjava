package java.characters.allies;

public class Attacker extends PlayerCharacter {
    private int nukeCooldown = 0;

    public Attacker(String name) {
        // HP: 300, ATK: 75, DEF: 12, Crit: 15%, Crit Mult: 150%
        super(name, 300, 75, 12, 15, 150);
    }

    @Override
    public void useAbility(int abilityChoice, BattleContext context) {
        switch (abilityChoice) {
            case 1: // Sword Blow (Bar Line)
                if (sp >= 2) {
                    sp -= 2;
                    int damage = performBarLineAction(attack + 30); // perfect bar = bonus
                    context.target.takeDamage(damage);
                    System.out.println(name + " performs Sword Blow!");
                } else {
                    System.out.println("Not enough SP!");
                }
                break;

            case 2: // Charge Nuke (Spam)
                if (sp >= 4 && nukeCooldown == 0) {
                    sp -= 4;
                    int power = performSpamClickAction();
                    int damage = attack + power;
                    context.target.takeDamage(damage);
                    nukeCooldown = 2;
                    System.out.println(name + " unleashes a Nuke Attack!");
                } else {
                    System.out.println("Cannot use Nuke yet!");
                }
                break;
        }
    }

    @Override
    public void onTurnStart() {
        if (nukeCooldown > 0) nukeCooldown--;
    }
}

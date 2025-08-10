package characters.allies;

import characters.PlayerCharacter;
import mechanics.*;
import java.util.*;

public class Healer extends PlayerCharacter {
    public Healer(String name) {
        // HP: 340, ATK: 35, DEF: 18, Crit: 8%, Crit Mult: 120%
        super(name, 340, 35, 18, 8, 120);
        skills = new ArrayList<>();
        skills.add(new Skill(
            "Heal",
            TurnMechanic.HOLD_TIMING,
            Arrays.asList(new Effect(EffectType.HEAL, 80, 0, false)),
            2,
            0
        ));
    }

    @Override
    public TurnResult performAction(ActionType actionType, int currentTurn) {
        // Only one ability: Heal
        TurnResult result = new TurnResult();
        if (actionType == ActionType.ABILITY && spManager.consume(skills.get(0).cost)) {
            skills.get(0).markUsed(currentTurn);
            result.healingDone = 80;
            result.summary = name + " uses Heal and restores 80 HP!";
            this.heal(80);
            result.skillSuccess = true;
        } else if (actionType == ActionType.ATTACK) {
            result.summary = name + " attacks for " + attack + " damage.";
        } else if (actionType == ActionType.SPARE) {
            result.summary = name + " tries to spare.";
        } else {
            result.summary = name + " cannot use Heal (not enough SP).";
        }
        return result;
    }
}

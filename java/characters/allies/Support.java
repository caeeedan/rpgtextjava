package characters.allies;

import characters.PlayerCharacter;
import mechanics.*;
import java.util.*;

public class Support extends PlayerCharacter {
    private int atkBuffTurns = 0;
    private int critBuffStacks = 0;
    private int critBuffTurns = 0;

    public Support(String name) {
        // HP: 320, ATK: 38, DEF: 15, Crit: 12%, Crit Mult: 130%
        super(name, 320, 38, 15, 12, 130);
        skills = new ArrayList<>();
        skills.add(new Skill(
            "ATK Buff (3 turns)",
            TurnMechanic.SPAM_CLICK,
            Arrays.asList(new Effect(EffectType.ATK_BUFF, 20, 3, false)),
            3,
            0
        ));
        skills.add(new Skill(
            "Crit Buff (stackable, 2 turns)",
            TurnMechanic.HOLD_TIMING,
            Arrays.asList(new Effect(EffectType.CRIT_BUFF, 20, 2, true)),
            2,
            0
        ));
    }

    @Override
    public TurnResult performAction(ActionType actionType, int currentTurn) {
        TurnResult result = new TurnResult();
        if (actionType == ActionType.ABILITY) {
            // Choose which ability (for demo, always first)
            Skill skill = skills.get(0);
            if (spManager.consume(skill.cost)) {
                skill.markUsed(currentTurn);
                atkBuffTurns = 3;
                result.summary = name + " buffs ATK for 3 turns!";
                result.skillSuccess = true;
            } else {
                result.summary = name + " cannot use ATK Buff (not enough SP).";
            }
        } else if (actionType == ActionType.ATTACK) {
            result.summary = name + " attacks for " + attack + " damage.";
        } else if (actionType == ActionType.SPARE) {
            result.summary = name + " tries to spare.";
        }
        return result;
    }

    public void useCritBuff(int currentTurn) {
        Skill skill = skills.get(1);
        if (spManager.consume(skill.cost) && critBuffStacks < 2) {
            skill.markUsed(currentTurn);
            critBuffStacks++;
            critBuffTurns = 2;
            critChance += 20;
        }
    }

    public void onTurnStart() {
        if (atkBuffTurns > 0) atkBuffTurns--;
        if (critBuffTurns > 0) {
            critBuffTurns--;
            if (critBuffTurns == 0 && critBuffStacks > 0) {
                critChance -= 20 * critBuffStacks;
                critBuffStacks = 0;
            }
        }
    }
}
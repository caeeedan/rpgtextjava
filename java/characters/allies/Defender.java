package characters.allies;

import characters.PlayerCharacter;
import mechanics.*;
import java.util.*;

public class Defender extends PlayerCharacter {
    private int defendTurns = 0;
    private PlayerCharacter defendedAlly = null;
    private int shieldTurns = 0;
    private boolean defendingActive = false;

    public Defender(String name) {
        // HP: 420, ATK: 32, DEF: 35, Crit: 5%, Crit Mult: 110%
        super(name, 420, 32, 35, 5, 110);
        skills = new ArrayList<>();
        skills.add(new Skill(
            "Defend Ally (2 turns)",
            TurnMechanic.HOLD_TIMING,
            Arrays.asList(new Effect(EffectType.DEFEND, 0, 2, false)),
            1,
            0
        ));
        skills.add(new Skill(
            "Shield (self, 4 turns)",
            TurnMechanic.BAR_LINE,
            Arrays.asList(new Effect(EffectType.SHIELD, 20, 4, false)),
            2,
            0
        ));
    }

    @Override
    public TurnResult performAction(ActionType actionType, int currentTurn) {
        TurnResult result = new TurnResult();
        if (actionType == ActionType.ABILITY) {
            // For demo, always first skill (Defend)
            Skill skill = skills.get(0);
            if (defendingActive) {
                result.summary = name + " is already defending an ally!";
            } else if (spManager.consume(skill.cost)) {
                skill.markUsed(currentTurn);
                defendTurns = 2;
                defendingActive = true;
                // defendedAlly should be set externally
                result.summary = name + " is defending " + (defendedAlly != null ? defendedAlly.name : "an ally") + " for 2 turns!";
                result.skillSuccess = true;
            } else {
                result.summary = name + " cannot use Defend (not enough SP).";
            }
        } else if (actionType == ActionType.ATTACK) {
            result.summary = name + " attacks for " + attack + " damage.";
        } else if (actionType == ActionType.SPARE) {
            result.summary = name + " tries to spare.";
        }
        return result;
    }

    public void useShield(int currentTurn) {
        Skill skill = skills.get(1);
        if (spManager.consume(skill.cost)) {
            skill.markUsed(currentTurn);
            shieldTurns = 4;
            defense += 20;
        }
    }

    public void onTurnStart() {
        if (defendTurns > 0) {
            defendTurns--;
            if (defendTurns == 0) {
                defendingActive = false;
                defendedAlly = null;
            }
        }
        if (shieldTurns > 0) {
            shieldTurns--;
            if (shieldTurns == 0) {
                defense -= 20;
            }
        }
    }

    // Call this when defended ally is attacked
    public void parry(PlayerCharacter ally, int damage) {
        if (defendingActive && defendedAlly == ally) {
            int parryDamage = (int)(damage * 0.2);
            int takenDamage = (int)(damage * 0.6);
            this.takeDamage(takenDamage);
            // Parry back to attacker (implement as needed)
        }
    }

    public void setDefendedAlly(PlayerCharacter ally) {
        this.defendedAlly = ally;
    }
}
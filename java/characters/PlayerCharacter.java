package characters;

import mechanics.ActionType;
import mechanics.Skill;
import mechanics.SkillPointManager;
import mechanics.TurnResult;

import java.util.List;

public abstract class PlayerCharacter extends BaseCharacter {
    protected SkillPointManager spManager;
    protected List<Skill> skills;

    public PlayerCharacter(String name, int hp, int atk, int def, int critChance, int critMultiplier) {
        super(name, hp, atk, def, critChance, critMultiplier);
        this.spManager = new SkillPointManager();
    }

    public SkillPointManager getSkillPointManager() {
        return spManager;
    }

    public List<Skill> getSkills() {
        return skills;
    }

    public abstract TurnResult performAction(ActionType actionType, int currentTurn);
}

public class SkillPointManager {
    private int points;
    private final int maxPoints = 4;

    public SkillPointManager() {
        this.points = 0;
    }

    public int getPoints() {
        return points;
    }

    public boolean consume(int cost) {
        if (points >= cost) {
            points -= cost;
            return true;
        }
        return false;
    }

    public void gain(int amount) {
        points = Math.min(maxPoints, points + amount);
    }

    public void reset() {
        points = 0;
    }
}

public class TurnResult {
    public String summary;
    public int damageDealt;
    public int healingDone;
    public boolean skillSuccess;
    public List<String> appliedEffects;

    public TurnResult() {
        summary = "";
        damageDealt = 0;
        healingDone = 0;
        skillSuccess = false;
        appliedEffects = new java.util.ArrayList<>();
    }
}

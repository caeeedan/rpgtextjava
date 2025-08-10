public class MechanicSimulator {

    public static boolean performMechanic(TurnMechanic mechanic, double accuracy) {
        switch (mechanic) {
            case BAR_LINE:
                return accuracy >= 0.7;  // bar stopped within the green zone
            case TIMED_CLICK:
                return accuracy >= 0.5;  // clicked enough buttons in time
            case SPAM_CLICK:
                return accuracy >= 0.6;  // filled the bar sufficiently
            case HOLD_TIMING:
                return accuracy >= 0.65; // released at right time
            default:
                return false;
        }
    }
}

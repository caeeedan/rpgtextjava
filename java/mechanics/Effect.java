public class Effect {
    public EffectType type;
    public int value;
    public int duration;
    public boolean stackable;

    public Effect(EffectType type, int value, int duration, boolean stackable) {
        this.type = type;
        this.value = value;
        this.duration = duration;
        this.stackable = stackable;
    }
}

package keniu;

public abstract class HomeMode {
    protected final AlarmSystem alarmSystem;
    protected final Conditioning conditioning;
    protected final Light light;

    protected HomeMode(AlarmSystem alarmSystem, Conditioning conditioning, Light light) {
        this.alarmSystem = alarmSystem;
        this.conditioning = conditioning;
        this.light = light;
    }

    abstract void activate();
}

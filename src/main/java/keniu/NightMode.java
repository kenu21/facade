package keniu;

public class NightMode extends HomeMode {
    protected NightMode(AlarmSystem alarmSystem, Conditioning conditioning, Light light) {
        super(alarmSystem, conditioning, light);
    }

    @Override
    void activate() {
        alarmSystem.turnOn();
        conditioning.setQuietMode();
        light.turnOff();
    }
}

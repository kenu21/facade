package keniu;

public class SmartHome {
    private final AlarmSystem alarmSystem;
    private final Conditioning conditioning;
    private final Light light;

    public SmartHome() {
        this.alarmSystem = new AlarmSystem();
        this.conditioning = new Conditioning();
        this.light = new Light();
    }

    public void activateDayMode() {
        alarmSystem.turnOff();
        conditioning.normal();
        light.turnOn();

    }

    public void activateNightMode() {
        alarmSystem.turnOn();
        conditioning.setQuietMode();
        light.turnOff();
    }
}

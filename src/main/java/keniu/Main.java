package keniu;

public class Main {
    public static void main(String[] args) {
        SmartHome smartHome = new SmartHome();
        System.out.println("Day mode:");
        smartHome.activateDayMode();
        System.out.println("Night mode:");
        smartHome.activateNightMode();
    }
}

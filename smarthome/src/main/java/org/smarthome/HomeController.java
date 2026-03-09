package org.smarthome;

import java.util.List;

public class HomeController {
    private List<Room> rooms = new java.util.ArrayList<>();

    public void addRoom(Room room) { rooms.add(room); }

    // Interakcja: Włączenie TV przyciemnia światło
    public void startMovieMode(TV tv, Light light) {
        System.out.println("\n[SYSTEM] Aktywacja trybu kinowego...");
        tv.turnOn();
        light.turnOn();
        light.setBrightness(40);
        System.out.println("[SYSTEM] TV włączony, światło przyciemnione do 40%.");
    }

    // Interakcja: Tryb Nocny (Rolety w dół, 18 stopni, wszystko OFF)
    public void activateNightMode() {
        System.out.println("\n[SYSTEM] Aktywacja trybu nocnego...");
        for (Room room : rooms) {
            for (SmartDevice d : room.getDevices()) {
                if (d instanceof Blinds) ((Blinds) d).setPosition(0); // Zasuń
                if (d instanceof Thermostat) ((Thermostat) d).setTargetTemp(18);
                if (!(d instanceof SmokeDetector)) d.turnOff(); // Wszystko poza czujnikiem dymu off
            }
        }
    }

    // Interakcja: Tryb Dzienny (Rolety w górę, 20 stopni)
    public void activateDayMode() {
        System.out.println("\n[SYSTEM] Aktywacja trybu dziennego...");
        for (Room room : rooms) {
            for (SmartDevice d : room.getDevices()) {
                if (d instanceof Blinds) ((Blinds) d).setPosition(100); // Odsłoń
                if (d instanceof Thermostat) ((Thermostat) d).setTargetTemp(20);
            }
        }
    }

    public void showFullHouseStatus() {
        for (Room room : rooms) room.printStatus();
    }
}
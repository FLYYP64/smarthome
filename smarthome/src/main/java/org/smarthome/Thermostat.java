package org.smarthome;

public class Thermostat extends SmartDevice {
    private double currentTemp = 20.5;
    private double targetTemp = 21.0;

    // Definiujemy stałe dla zakresu temperatur
    private final double MIN_TEMP = 16.0;
    private final double MAX_TEMP = 28.0;

    public Thermostat(String name) { super(name); }

    public void setTargetTemp(double newTemp) {
        // Logika sprawdzająca zakres
        if (newTemp >= MIN_TEMP && newTemp <= MAX_TEMP) {
            this.targetTemp = newTemp;
            System.out.println("[Termostat] Ustawiono temperaturę na: " + newTemp + "°C");
        } else {
            System.out.println("[BŁĄD] Nieprawidłowa wartość! Zakres temperatury to " + MIN_TEMP + " - " + MAX_TEMP + "°C.");
        }
    }

    @Override
    public String getStatus() {
        return "[Termostat] " + getName() + " | Obecna: " + currentTemp + "°C | Cel: " + targetTemp + "°C";
    }
}
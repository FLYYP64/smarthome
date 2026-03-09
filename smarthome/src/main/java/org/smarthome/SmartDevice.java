package org.smarthome;

public abstract class SmartDevice {
    private String name;
    private boolean isOn;

    public SmartDevice(String name) {
        this.name = name;
        this.isOn = false;
    }

    public void turnOn() { this.isOn = true; }
    public void turnOff() { this.isOn = false; }

    public String getName() { return name; }
    public boolean isOn() { return isOn; }

    public abstract String getStatus();
}
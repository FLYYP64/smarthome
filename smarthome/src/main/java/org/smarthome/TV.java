package org.smarthome;

public class TV extends SmartDevice implements WiFiDevice {
    private int channel = 1;

    public TV(String name) { super(name); }

    @Override
    public void connectToWifi() { System.out.println(getName() + " łączy się z Wi-Fi..."); }

    @Override
    public String getStatus() {
        return "[TV] " + getName() + " | Kanał: " + channel + " | Włączony: " + isOn();
    }
}
package org.smarthome;

public class Light extends SmartDevice {
    private int brightness = 100;

    public Light(String name) { super(name); }

    public void setBrightness(int level) { this.brightness = level; }

    @Override
    public String getStatus() {
        return "[Światło] " + getName() + " | Jasność: " + brightness + "% | Włączone: " + isOn();
    }
}
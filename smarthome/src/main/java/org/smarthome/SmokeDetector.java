package org.smarthome;

public class SmokeDetector extends SmartDevice {
    private boolean isAlarmActive = false;

    public SmokeDetector(String name) { super(name); }

    public void triggerAlarm() { this.isAlarmActive = true; }

    @Override
    public String getStatus() {
        return "[Czujnik Dymu] " + getName() + " | ALARM: " + (isAlarmActive ? "!!! ZAGROŻENIE !!!" : "OK");
    }
}
package org.smarthome;

public class Blinds extends SmartDevice {
    private int position = 0; // 0 = zamknięte, 100 = otwarte

    public Blinds(String name) { super(name); }

    public void setPosition(int position) { this.position = position; }

    @Override
    public String getStatus() {
        return "[Rolety] " + getName() + " | Poziom otwarcia: " + position + "%";
    }
}
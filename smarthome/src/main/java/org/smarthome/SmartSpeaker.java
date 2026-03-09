package org.smarthome;

public class SmartSpeaker extends SmartDevice {
    private String currentSong = "Cisza";

    public SmartSpeaker(String name) { super(name); }

    public void playMusic(String title) {
        this.currentSong = title;
        turnOn();
        System.out.println("[Głośnik] Gramy: " + title);
    }

    @Override
    public String getStatus() {
        return "[Głośnik] " + getName() + " | Utwór: " + currentSong + " | Gra: " + isOn();
    }
}
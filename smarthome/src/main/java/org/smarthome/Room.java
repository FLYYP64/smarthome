package org.smarthome;
import java.util.ArrayList;
import java.util.List;

public class Room {
    private String name;
    private List<SmartDevice> devices = new ArrayList<>();

    public Room(String name) { this.name = name; }

    public void addDevice(SmartDevice device) { devices.add(device); }

    public void printStatus() {
        System.out.println("\n--- Pomieszczenie: " + name + " ---");
        for (SmartDevice device : devices) {
            System.out.println(device.getStatus());
        }
    }

    public List<SmartDevice> getDevices() {
        return devices;
    }
}
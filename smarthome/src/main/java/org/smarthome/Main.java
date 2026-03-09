package org.smarthome;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        HomeController controller = new HomeController();

        // --- KONFIGURACJA SALONU ---
        TV tv = new TV("Salon TV");
        Light swiatloSalon = new Light("Sufit Salon");
        Thermostat termostat = new Thermostat("Termostat Główny");
        Blinds rolety = new Blinds("Rolety Okienne");
        SmartSpeaker glosnik = new SmartSpeaker("Głośnik Echo");

        Room salon = new Room("Salon");
        salon.addDevice(tv);
        salon.addDevice(swiatloSalon);
        salon.addDevice(termostat);
        salon.addDevice(rolety);
        salon.addDevice(glosnik);

        // --- KONFIGURACJA KUCHNI ---
        CoffeeMaker ekspres = new CoffeeMaker("Siemens EQ6");
        SmokeDetector czujnik = new SmokeDetector("Czujnik Kuchnia");

        Room kuchnia = new Room("Kuchnia");
        kuchnia.addDevice(ekspres);
        kuchnia.addDevice(czujnik);

        // Dodanie pokoi do sterownika
        controller.addRoom(salon);
        controller.addRoom(kuchnia);

        boolean running = true;
        System.out.println("Witaj w pełnym systemie Smart Home!");

        while (running) {
            System.out.println("\n--- MENU STEROWANIA ---");
            System.out.println("1. Stan całego domu");
            System.out.println("2. Zmień temperaturę (16-28°C)");
            System.out.println("3. Zrób kawę (Logika wyjątków)");
            System.out.println("4. Tryb Kinowy (TV + Światło 40%)");
            System.out.println("5. Tryb Nocny (Zasuń rolety, 18°C, OFF)");
            System.out.println("6. Tryb Dzienny (Odsłoń rolety, 20°C)");
            System.out.println("7. Puść muzykę");
            System.out.println("0. Wyjdź");
            System.out.print("Wybór: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // Czyszczenie bufora

            switch (choice) {
                case 1:
                    controller.showFullHouseStatus();
                    break;
                case 2:
                    System.out.print("Podaj nową temperaturę: ");
                    double t = scanner.nextDouble();
                    termostat.setTargetTemp(t);
                    break;
                case 3:
                    try {
                        ekspres.brewCoffee();
                    } catch (WaterLevelException e) {
                        // Wyświetlenie błędu, jeśli braknie wody (klasa WaterLevelException)
                        System.err.println(e.getMessage());
                    }
                    break;
                case 4:
                    controller.startMovieMode(tv, swiatloSalon);
                    break;
                case 5:
                    controller.activateNightMode();
                    break;
                case 6:
                    controller.activateDayMode();
                    break;
                case 7:
                    System.out.print("Jaką piosenkę puścić? ");
                    String piosenka = scanner.nextLine();
                    glosnik.playMusic(piosenka);
                    break;
                case 0:
                    running = false;
                    System.out.println("Zamykanie systemu...");
                    break;
                default:
                    System.out.println("Niepoprawny wybór!");
            }
        }
        scanner.close();
    }
}
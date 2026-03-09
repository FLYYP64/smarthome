package org.smarthome;

public class CoffeeMaker extends SmartDevice {
    private int waterLevel = 20; // Startujemy z małą ilością dla testu

    public CoffeeMaker(String name) { super(name); }

    // Słowo 'throws' informuje, że ta metoda może wygenerować błąd
    public void brewCoffee() throws WaterLevelException {
        if (waterLevel < 20) {
            throw new WaterLevelException("BŁĄD: Za mało wody w ekspresie " + getName() + "!");
        }
        waterLevel -= 20;
        System.out.println("Parzę pyszną kawę...");
    }

    @Override
    public String getStatus() {
        return "[Ekspres] " + getName() + " | Woda: " + waterLevel + "%";
    }
}
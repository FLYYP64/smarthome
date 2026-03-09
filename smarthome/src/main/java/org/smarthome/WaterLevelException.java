package org.smarthome;

// Dziedziczenie po Exception sprawia, że Java traktuje to jako błąd do obsłużenia
public class WaterLevelException extends Exception {
    public WaterLevelException(String message) {
        super(message);
    }
}
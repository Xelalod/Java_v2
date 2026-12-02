package org.example;

// Checked-исключение варианта
public class InvalidDistanceException extends Exception {
    public InvalidDistanceException(String message) {
        super(message);
    }
}
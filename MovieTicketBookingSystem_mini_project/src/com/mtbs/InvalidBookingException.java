package com.mtbs;

public class InvalidBookingException extends Exception {
    public InvalidBookingException(String message) {
        super(message); 
    }
}
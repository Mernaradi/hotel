package com.example.hotel.exception;

public class RoomFullyBookedException extends RuntimeException {

    public RoomFullyBookedException(String message) {
        super(message);
    }
}
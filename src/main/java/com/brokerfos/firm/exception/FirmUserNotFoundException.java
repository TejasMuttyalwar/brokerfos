package com.brokerfos.firm.exception;

public class FirmUserNotFoundException extends RuntimeException {

    public FirmUserNotFoundException(String message) {
        super(message);
    }
}
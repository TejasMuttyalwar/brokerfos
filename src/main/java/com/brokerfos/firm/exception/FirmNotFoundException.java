package com.brokerfos.firm.exception;

public class FirmNotFoundException extends RuntimeException {

    public FirmNotFoundException(String message) {
        super(message);
    }
}
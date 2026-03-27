package com.example.pricetrackerservice.exception;

public class CryptoApiException extends RuntimeException {
    public CryptoApiException(String message) {
        super(message);
    }
}

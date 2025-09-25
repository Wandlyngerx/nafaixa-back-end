package com.app.nafaixa.exceptions.custom;

public class LoginApiException extends RuntimeException {
    public LoginApiException(String message) {
        super(message);
    }
}

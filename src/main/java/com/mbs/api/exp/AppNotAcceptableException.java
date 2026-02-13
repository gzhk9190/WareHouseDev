package com.mbs.api.exp;

public class AppNotAcceptableException extends RuntimeException{
    public AppNotAcceptableException(String message) {
        super(message);
    }
}

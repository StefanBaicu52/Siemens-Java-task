package com.trainticket.exception;

public class NoRouteException extends AppException {
    public NoRouteException(String from, String to) {
        super("No route found between '" + from + "' and '" + to + "'.");
    }
}

package com.trainticket.exception;

public class OverbookingException extends AppException {
    public OverbookingException(int requested, int available) {
        super("Cannot book " + requested + " ticket(s), only " + available + " available.");
    }
}

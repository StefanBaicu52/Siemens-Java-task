package com.trainticket.exception;

public class NotFoundException extends AppException {
    public NotFoundException(String entity, String id) {
        super(entity + " not found: " + id);
    }
}

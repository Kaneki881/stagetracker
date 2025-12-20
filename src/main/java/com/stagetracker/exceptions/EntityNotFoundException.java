package com.stagetracker.exceptions;

import lombok.Getter;

@Getter
public class EntityNotFoundException extends RuntimeException {
    private final String errorCode;

    public EntityNotFoundException(String message) {
        super(message);
        this.errorCode = "NOT_FOUND";
    }

    public EntityNotFoundException(String message, String errorCode) {
        super(message);
        this.errorCode = errorCode;
    }

}

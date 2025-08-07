package me.deblambert.tchora.common.exceptions.errors.entities;

public class EntityAlreadyExistsException extends RuntimeException {
    public EntityAlreadyExistsException(String message) {
        super(message);
    }
}

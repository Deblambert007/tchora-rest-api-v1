package me.deblambert.tchorarestapiv1.common.exceptions.errors;

public class EntityAlreadyExistsException extends  RuntimeException {
    public EntityAlreadyExistsException(String message) {
        super(message);
    }
}

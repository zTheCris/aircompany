package it.zthecris.aircompany.exception;

public class AeroportoAlreadyExistsException extends RuntimeException {
    public AeroportoAlreadyExistsException(String message) {
        super(message);
    }
}

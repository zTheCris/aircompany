package it.zthecris.aircompany.exception;

public class AeroportoNotFoundException extends RuntimeException {
    public AeroportoNotFoundException(String message) {
        super(message);
    }
}

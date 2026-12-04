package it.zthecris.aircompany.exception;

public class ClienteAlreadyExistsException extends RuntimeException {
    public ClienteAlreadyExistsException(String s) {
        super(s);
    }
}

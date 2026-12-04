package it.zthecris.aircompany.exception;

public class PasswordInvalidException extends RuntimeException {
    public PasswordInvalidException(String s) {
        super(s);
    }
}

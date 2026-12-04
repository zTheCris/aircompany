package it.zthecris.aircompany.exception;

public class AereoAlreadyExistsException extends RuntimeException{
    public AereoAlreadyExistsException(String message){
        super(message);
    }
}

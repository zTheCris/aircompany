package it.zthecris.aircompany.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {
    private ResponseEntity<Map<String,Object>> buildResponse(HttpStatus stato,String messaggio ) {
        Map<String,Object> corpoRet = new HashMap<>();
        corpoRet.put("stato:", stato.value());
        corpoRet.put("messaggio:", messaggio);
        return ResponseEntity.status(stato).body(corpoRet);
    }

    @ExceptionHandler(AereoNotFoundException.class)
    public ResponseEntity<Map<String,Object>> AereoNotFoundException(AereoNotFoundException e){
        return buildResponse(HttpStatus.NOT_FOUND,e.getMessage());
    }
}

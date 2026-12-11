package it.zthecris.aircompany.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {
    private ResponseEntity<Map<String,Object>> buildResponse(HttpStatus stato,String messaggio ) {
        Map<String,Object> corpoRet = new HashMap<>();
        corpoRet.put("stato", stato.value());
        corpoRet.put("messaggio", messaggio);
        return ResponseEntity.status(stato).body(corpoRet);
    }

    /**
     * Gestisce gli errori generati quando un DTO non supera la validazione (usando {@code Validation}).
     *  <br>
     * Tramite {@code BindingResult} della libreria {@code Bind} recuperiamo tutti gli errori riscontrati.
     * <br>
     * Con getDefaultMessage() estraiamo i messaggi personalizzati
     * definiti nelle annotazioni come @NotBlank, @NotNull ecc.
     *
     * @param e eccezione contenente gli errori di validazione
     * @return risposta HTTP 400 (Bad Request) con il messaggio di errore
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String,Object>> validazioneArgomenti(MethodArgumentNotValidException e){
        // Il messaggio di errore contiene una stringa lunghissima. Le validation
        return buildResponse(HttpStatus.BAD_REQUEST,e.getBindingResult()
                .getAllErrors()
                .stream()
                .map(error -> error.getDefaultMessage())
                .collect(Collectors.joining("; ")));
    }
    // Invece per i tipi di conversione, posso usare il
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<Map<String,Object>> validazioneTipi(MethodArgumentTypeMismatchException e){
        return buildResponse(HttpStatus.BAD_REQUEST,e.getMessage());
    }
    // Gestore per la formattazione JSON/se la richiesta è stata fatta male
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<Map<String,Object>> validazioneHTTP(HttpMessageNotReadableException e){
        return buildResponse(HttpStatus.BAD_REQUEST, "Formattazione JSON errata. Assicurati di aver inserito tutti i campi correttamente.");
    }
    @ExceptionHandler(NullPointerException.class)
    public ResponseEntity<Map<String,Object>> gestisciNullPointerException(NullPointerException e){
        return buildResponse(HttpStatus.INTERNAL_SERVER_ERROR,"Errore interno al server. Contattate amministratore.");
    }
    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public ResponseEntity<Map<String,Object>> gestisciMetodoNonSupportato(HttpRequestMethodNotSupportedException e){
        return buildResponse(HttpStatus.BAD_REQUEST,e.getLocalizedMessage());
    }
    // Se un Cliente autenticato accede a una risorsa a cui non gli appartiene, lancio quest'eccezione.
    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<Map<String,Object>> AccessDeniedException(AccessDeniedException e){
        return buildResponse(HttpStatus.FORBIDDEN,e.getMessage());
    }


    /*
    ======================================================================
                        ECCEZZIONI NOT FOUND
    ======================================================================
     */
    @ExceptionHandler(AereoNotFoundException.class)
    public ResponseEntity<Map<String,Object>> AereoNotFoundException(AereoNotFoundException e){
        return buildResponse(HttpStatus.NOT_FOUND,e.getMessage());
    }
    @ExceptionHandler(ClienteNotFoundException.class)
    public ResponseEntity<Map<String,Object>> ClientNotFoundException(ClienteNotFoundException e){
        return buildResponse(HttpStatus.NOT_FOUND,e.getMessage());
    }
    @ExceptionHandler(AeroportoNotFoundException.class)
    public ResponseEntity<Map<String,Object>> AeroportoNotFoundException(AeroportoNotFoundException e){
        return buildResponse(HttpStatus.NOT_FOUND,e.getMessage());
    }
    @ExceptionHandler(StatoVoloNotFoundException.class)
    public ResponseEntity<Map<String,Object>> StatoVoloNotFoundException(StatoVoloNotFoundException e){
        return buildResponse(HttpStatus.NOT_FOUND,e.getMessage());
    }
    @ExceptionHandler(VoloNotFoundException.class)
    public ResponseEntity<Map<String,Object>> VoloNotFoundException(VoloNotFoundException e){
        return buildResponse(HttpStatus.NOT_FOUND,e.getMessage());
    }
    @ExceptionHandler(PrenotazioneNotFoundException.class)
    public ResponseEntity<Map<String,Object>> PrenotazioneNotFoundException(PrenotazioneNotFoundException e){
        return buildResponse(HttpStatus.NOT_FOUND,e.getMessage());
    }
    @ExceptionHandler(PagamentoNotFoundException.class)
    public ResponseEntity<Map<String,Object>> PagamentoNotFoundException(PagamentoNotFoundException e){
        return buildResponse(HttpStatus.NOT_FOUND,e.getMessage());
    }
    @ExceptionHandler(StatoPagamentoNotFoundException.class)
    public ResponseEntity<Map<String,Object>> StatoPagamentoNotFoundException(StatoPagamentoNotFoundException e){
        return buildResponse(HttpStatus.NOT_FOUND,e.getMessage());
    }
    /*
    ======================================================================
                        ECCEZZIONI INVALID
    ======================================================================
     */
    @ExceptionHandler(PasswordInvalidException.class)
    public ResponseEntity<Map<String,Object>> PasswordInvalidException(PasswordInvalidException e){
        return buildResponse(HttpStatus.BAD_REQUEST,e.getMessage());
    }
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String,Object>> IllegalArgumentException(IllegalArgumentException e){
        return buildResponse(HttpStatus.BAD_REQUEST,e.getMessage());
    }

     /*
    ======================================================================
                        ECCEZZIONI ALREADY EXISTS
    ======================================================================
     */
    @ExceptionHandler(ClienteAlreadyExistsException.class)
    public ResponseEntity<Map<String,Object>> ClienteAlreadyExistsException(ClienteAlreadyExistsException e){
        return buildResponse(HttpStatus.CONFLICT,e.getMessage());
    }
    @ExceptionHandler(AereoAlreadyExistsException.class)
    public ResponseEntity<Map<String,Object>> AereoAlreadyExistsException(AereoAlreadyExistsException e){
        return buildResponse(HttpStatus.CONFLICT,e.getMessage());
    }
    @ExceptionHandler(AeroportoAlreadyExistsException.class)
    public ResponseEntity<Map<String,Object>> AeroportoAlreadyExistsException(AeroportoAlreadyExistsException e){
        return buildResponse(HttpStatus.CONFLICT,e.getMessage());
    }
    @ExceptionHandler(StatoVoloAlreadyExistsException.class)
    public ResponseEntity<Map<String,Object>> StatoVoloAlreadyExistsException(StatoVoloAlreadyExistsException e){
        return buildResponse(HttpStatus.CONFLICT,e.getMessage());
    }

}

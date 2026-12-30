package it.exolab.progetto_finale_java.exceptions;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

@RestControllerAdvice                                   //intercetta gli errori di tutti i controller
public class GestioniErrori {
    
    //cattura le eccezioni lanciate da me nelle service e restituisce il messaggio che ho scritto
    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<Map<String, String>> erroreService(ResponseStatusException e){
        return ResponseEntity.status(e.getStatusCode()).body(Map.of("messaggio", e.getReason()));
    }


    //cattura le eccezioni lanciate da Spring quando un controllo di @Valid fallisce (@NotBlank, @Size, @Email, @NotNull, @Positive, @Min)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> erroreValidazione(MethodArgumentNotValidException e){
        FieldError errore = e.getBindingResult().getFieldErrors().get(0);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(Map.of("messaggio", errore.getDefaultMessage()));
    }




    
}

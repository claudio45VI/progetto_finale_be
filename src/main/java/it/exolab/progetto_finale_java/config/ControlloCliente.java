package it.exolab.progetto_finale_java.config;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.HandlerInterceptor;

import it.exolab.progetto_finale_java.models.Utente;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component //Spring crea l'oggetto, così in WebConfig possiamo usare @Autowired
public class ControlloCliente implements HandlerInterceptor {   //HandlerInterceptor intercetta le richieste prima che arrivano al controller

    //viene eseguito PRIMA di arrivare al controller
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {

        //prendo dalla sessione l'utente salvato durante il login
        Utente utente = (Utente) request.getSession().getAttribute("utente");

        //se nessuno ha fatto il login: errore 401
        if (utente == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Devi effettuare il login");
        }

        //c'è un utente: la richiesta può proseguire
        return true;
    }
}

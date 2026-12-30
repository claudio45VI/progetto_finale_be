package it.exolab.progetto_finale_java.config;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.HandlerInterceptor;

import it.exolab.progetto_finale_java.models.Utente;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

//controlla che chi usa gli indirizzi /api/admin sia davvero un admin
//@Component: Spring gestisce questa classe e quindi è possibile iniettarla con @Autowired
@Component
public class ControlloAdmin implements HandlerInterceptor{  //HandlerInterceptor intercetta le richieste prima del controller
    
    //il metodo che Spring esegue PRIMA del controller, se restituisce true la richiesta prosegue
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler){
        //prende dalla sessione l'utente salvato durante il login (null se nessuno ha fatto il login)
        Utente utente = (Utente) request.getSession().getAttribute("utente");

        //errore 401 se nessuno ha fatto il login
        if(utente == null){
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Devi effettuare il login");
        }
        //errore 403 se ha fatto il login, ma non è un admin
        if(!(utente.getRuolo().equals("ADMIN"))){
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Non hai i permessi per questa operazione");
        }
        //se non è entrato in nessuno dei due if, significa che è un ADMIN e la richiesta arriva al controller
        return true;
    }

}

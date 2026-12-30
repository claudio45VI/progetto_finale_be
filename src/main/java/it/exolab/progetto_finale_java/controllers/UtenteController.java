package it.exolab.progetto_finale_java.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import it.exolab.progetto_finale_java.models.Utente;
import it.exolab.progetto_finale_java.services.UtenteService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/utenti")
public class UtenteController {
    
    @Autowired
    private UtenteService utenteService;


    //POST /api/utenti/registrazione -> registra un nuovo utente
    @PostMapping("/registrazione")
    @ResponseStatus(HttpStatus.CREATED)                                     //201 (created) se la registrazione va a buon fine
    public Utente registrazione(@Valid @RequestBody Utente utente){         //@Valid (fa partire i controlli) controlla i dati (se email è valida e password rientra nei caratteri scelti)
        return utenteService.registrazione(utente);                         //@RequestBody trasforma il JSON in oggetto
    }


    //POST /api/utenti/login -> controlla email e password, se sono giuste restituisce l'utente, e apre la sessione
    @PostMapping("/login")
    public Utente login(@RequestBody Utente utente, HttpSession session){
        Utente utenteLoggato = utenteService.login(utente.getEmail(), utente.getPassword());            //se le credenziali sono sbagliate il metodo login della service lo ferma
        session.setAttribute("utente", utenteLoggato);                                            //l'utente che ha fatto il login viene salvato nella sessione
        return utenteLoggato;
    }


    //POST /api/utenti/logout -> chiude la sessione
    @PostMapping("/logout")
    @ResponseStatus(HttpStatus.NO_CONTENT)                      //se l'operazione è andata a buon fine (204)
    public void logout(HttpSession session){
        session.invalidate();                                   //cancella la sessione
    }

}

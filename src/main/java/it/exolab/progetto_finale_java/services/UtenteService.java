package it.exolab.progetto_finale_java.services;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import it.exolab.progetto_finale_java.models.Utente;
import it.exolab.progetto_finale_java.repositories.UtenteRepository;

@Service
public class UtenteService {
    
    @Autowired
    private UtenteRepository utenteRepository;

    //BCryptPasswordEncoder (BCrypt), trasforma le password in un testo illeggibile (hash)
    private PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();        


    //REGISTRAZIONE: crea un nuovo utente
    public Utente registrazione(Utente nuovoUtente){
        //errore se l'email esiste già
        if(utenteRepository.existsByEmail(nuovoUtente.getEmail())){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Esiste già un utente con questa email");
        }
        Utente utente = new Utente();                                            //in un nuovo utente, il ruolo è sempre CLIENTE
        utente.setNome(nuovoUtente.getNome());
        utente.setCognome(nuovoUtente.getCognome());
        utente.setEmail(nuovoUtente.getEmail());
        utente.setPassword(passwordEncoder.encode(nuovoUtente.getPassword()));   //salva l'hash, non la password vera
        return utenteRepository.save(utente);
    }



    //LOGIN: controlla email e password, se sono giuste restituisce l'utente
    public Utente login(String email, String password){
        //cerca l'utente con questa email
        Optional<Utente> risultatoUtente = utenteRepository.findByEmail(email);

        //errore se l'email non esiste o se la password è sbagliata (risultatoUtente è la scatola che contiene utente con email cercata sopra)
        if(risultatoUtente.isEmpty() || !passwordEncoder.matches(password, risultatoUtente.get().getPassword())){ //matches abbina la prima password, ovvero passata al metodo login, con la seconda, ovvero quella dell'email trovata con findByEmail       
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Email o password non corretti");                                             
        }
        return risultatoUtente.get();
    }

}

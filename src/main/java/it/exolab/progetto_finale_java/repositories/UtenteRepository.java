package it.exolab.progetto_finale_java.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import it.exolab.progetto_finale_java.models.Utente;

//estendendo JpaRepository Spring capisce già che è una Repository, per questo da warning, è come ripetrlo due volte
//@Repository
public interface UtenteRepository extends JpaRepository<Utente, Long>{
    
    //REGISTRAZIONE: controlla se l'email inserita dall'utente è già presente nel database
    boolean existsByEmail(String email);

    //LOGIN: cerca nel database l'utente associato a questa email
    Optional<Utente> findByEmail(String email);

}

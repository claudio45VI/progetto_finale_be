package it.exolab.progetto_finale_java.services;

import java.util.Optional;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import it.exolab.progetto_finale_java.models.Prodotto;
import it.exolab.progetto_finale_java.models.Utente;
import it.exolab.progetto_finale_java.repositories.UtenteRepository;

@Service
public class WishlistService {
    
    @Autowired
    private UtenteRepository utenteRepository;

    @Autowired
    private ProdottoService prodottoService;                                    //ha già i metodi che cercano un libro (findAttivoById (solo se in vendita) e findById (in entrambi i casi)) e danno errore 404


    //Restituisce i libri salvati dall'utente, anche quelli disattivati (non più in vendita)
    @Transactional                                                              //operazione unica: o riesce tutto (COMMIT), o non cambia niente (ROLLBACK)
    public Set<Prodotto> vediWishlist(Long utenteId){                           //uso Set perchè è una collezione di elementi che non ammette duplicati
        Optional<Utente> risultatoUtente = utenteRepository.findById(utenteId); //cerco l'utente nel db tramite id
        if(risultatoUtente.isEmpty()){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Utente non trovato");
        }
        Utente utente = risultatoUtente.get();                                  //ottengo l'utente (potrebbe non servire isEmpty(), visto che l'id arriva dalla sessione (ottenuta dai metodi di WishlistController) e quindi l'utente esiste)
        utente.getWishlist().size();                                            //carica i suoi libri
        return utente.getWishlist();                                            //restituisce i libri salvati
    } 

    //Salva un libro nella wishlist (solo se attivo/in vendita)
    @Transactional
    public Set<Prodotto> aggiungi(Long utenteId, Long prodottoId){
        Optional<Utente> risultatoUtente = utenteRepository.findById(utenteId);
        if(risultatoUtente.isEmpty()){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Utente non trovato");
        }
        Utente utente = risultatoUtente.get(); 
        Prodotto libro = prodottoService.findAttivoById(prodottoId);            //prende il libro solo se attivo (in vendita), altrimenti lancia errore 404 (non in vendita o non esiste)
        utente.getWishlist().add(libro);                                        //lo aggiunge, se c'è già, il Set non lo ripete
        utenteRepository.save(utente);                                          //salva la modifica: Hibernate aggiunge la riga (utente_id, prodotto_id) nella tabella ponte wishlist (in Utente)
        return utente.getWishlist();                                            //restituisce la wishlist aggiornata
    }

    //Toglie un libro dalla wishlist (anche se è disattivato/non in vendita)
    @Transactional
    public Set<Prodotto> togli(Long utenteId, Long prodottoId){
        Optional<Utente> risultatoUtente = utenteRepository.findById(utenteId);
        if(risultatoUtente.isEmpty()){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Utente non trovato");
        }
        Utente utente = risultatoUtente.get();
        Prodotto libro = prodottoService.findById(prodottoId);                  //prende il libro (sia se attivo che non), lancia errore 404 se non esiste
        utente.getWishlist().remove(libro);                                     //togli il libro dalla wishlist (remove() è un metodo di set)
        utenteRepository.save(utente);                                          //salva la modifica: Hibernate cancella la riga (utente_id, prodotto_id) dalla tabella ponte wishlist (in Utente)
        return utente.getWishlist();
    }

}

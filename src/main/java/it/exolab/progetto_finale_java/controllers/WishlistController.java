package it.exolab.progetto_finale_java.controllers;

import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import it.exolab.progetto_finale_java.models.Prodotto;
import it.exolab.progetto_finale_java.models.Utente;
import it.exolab.progetto_finale_java.services.WishlistService;
import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping("/api/cliente/wishlist")        //inizia con /api/cliente, quindi è protetto da ControlloCliente (serve il login)
public class WishlistController {
    
    @Autowired
    private WishlistService wishlistService;


    //GET /api/cliente/wishlist -> restituisce i libri nella wishlist
    @GetMapping
    public Set<Prodotto> vediWishlist(HttpSession session){             //session: la sessione di chi fa la richiesta (l'utente che ha fatto il login)
        Utente utente = (Utente) session.getAttribute("utente");  //prende dalla sessione l'utente (l'etichetta deve corrispondere a quella del metodo login in UtenteController (session.setAttribute("utente", utenteLoggato)), ovvero l'utente salvato in sessione)
        return wishlistService.vediWishlist(utente.getId());            //prende il suo id e lo passa al metodo vediWishlist della service
    }


    //POST /api/cliente/wishlist/{prodottoId} -> aggiunge un libro
    @PostMapping("/{prodottoId}")
    public Set<Prodotto> aggiungi(@PathVariable Long prodottoId, HttpSession session){  //prodottoId arriva dall'indirizzo ("/{prodottoId}")
        Utente utente = (Utente) session.getAttribute("utente");
        return wishlistService.aggiungi(utente.getId(), prodottoId);                    //passa id utente e id prodotto al metodo aggiungi della service
    }

    //DELETE /api/cliente/wishlist/{prodottoId} -> toglie un libro
    @DeleteMapping("/{prodottoId}")
    public Set<Prodotto> togli(@PathVariable Long prodottoId, HttpSession session){     //prodottoId arriva dall'indirizzo ("/{prodottoId}")
        Utente utente = (Utente) session.getAttribute("utente");
        return wishlistService.togli(utente.getId(), prodottoId);                       //passa id utente e id prodotto al metodo togli della service
    }

}

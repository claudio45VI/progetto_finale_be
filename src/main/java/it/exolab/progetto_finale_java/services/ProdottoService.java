package it.exolab.progetto_finale_java.services;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import it.exolab.progetto_finale_java.models.Categoria;
import it.exolab.progetto_finale_java.models.Prodotto;
import it.exolab.progetto_finale_java.repositories.CategoriaRepository;
import it.exolab.progetto_finale_java.repositories.ProdottoRepository;

@Service
public class ProdottoService {
    
    @Autowired
    private ProdottoRepository prodottoRepository;

    @Autowired
    private CategoriaRepository categoriaRepository;    //serve per leggere le categorie


    //CLIENTE: catalogo con ricerca (nome libro) e filtro (id categoria), solo libri attivi (il cliente può vedere solo i libri in vendita, cioè quelli attivi)
    public List<Prodotto> findCatalogo(String nome, Long categoriaId){
        //se non si inserise l'id, cerca solo per il nome (titolo)
        if(categoriaId == null){
            return prodottoRepository.findByAttivoTrueAndNomeContainingIgnoreCase(nome);
        }
        //altrimenti cerca il titolo dentro quella categoria
        return prodottoRepository.findByAttivoTrueAndNomeContainingIgnoreCaseAndCategorieId(nome, categoriaId);
    }


    //CLIENTE: cerca un libro per id solo se attivo (se è in vendita)
    public Prodotto findAttivoById(Long id){
        Optional<Prodotto> prodotto = prodottoRepository.findByIdAndAttivoTrue(id);
        if(prodotto.isEmpty()){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Libro non trovato");
        }
        return prodotto.get();
    }


    //ADMIN: chi gestisce il negozio deve vedere tutti i libri, anche quelli disattivati (che non sono in vendita)
    public List<Prodotto> findAll(){
        return prodottoRepository.findAll();
    }


    //ADMIN: cerca un libro per id anche se disattivato (che non è in vendita)
    public Prodotto findById(Long id){
        Optional<Prodotto> prodotto = prodottoRepository.findById(id);
        if(prodotto.isEmpty()){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Libro non trovato");
        }
        return prodotto.get();
    }


    //ADMIN: crea/inserisci un nuovo libro
    public Prodotto save(Prodotto nuovoProdotto){           //libro passato (nuovoProdotto) (inviati dall'admin da react)
        Prodotto prodotto = new Prodotto();                 //creo un nuovo libro vuoto (prodotto)
        copiaDati(prodotto, nuovoProdotto);                 //i dati del libro passato (nuovoProdotto) vengono copiati in quello vuoto (prodotto)
        return prodottoRepository.save(prodotto);           //(prodotto) viene salvato nel database       
    }


    //ADMIN: modifica un libro esistente
    //id = quale libro modificare presente nel db, prodottoModificato = i nuovi dati (inviati dall'admin da react)
    public Prodotto update(Long id, Prodotto prodottoModificato){       
        Prodotto prodotto = findById(id);                   //cerca nel db il libro tramite id, se non lo trova lancia l'eccezione del metodo findById(Long id) scritto sopra
        copiaDati(prodotto, prodottoModificato);            //aggiorna i vecchi dati con quelli nuovi
        return prodottoRepository.save(prodotto);           //salva la modifica nel db
    }


    //ADMIN: attiva (true) o disattiva (false) un libro
    public Prodotto cambiaAttivo(Long id, Boolean attivo){
        Prodotto prodotto = findById(id);                   //cerca il libro nel db
        prodotto.setAttivo(attivo);                         //gli cambio lo stato tramite il parametro attivo
        return prodottoRepository.save(prodotto);           //salva la modifica nel db
    }
    




    //copia i dati scritti dall'admin nel libro da salvare
    public void copiaDati(Prodotto libroDaSalvare, Prodotto datiAdmin){
        
        //gli id delle categorie del prodotto ricevuto (Prodotto datiAdmin) vengono salvate in idCategorie
        Set<Long> idCategorie = new HashSet<>();               //collezione dove inserirò gli id delle categorie
        for(Categoria categoria : datiAdmin.getCategorie()){   //scorre una alla volta le categorie (di Prodotto datiAdmin)
            idCategorie.add(categoria.getId());                //aggiunge alla collezione gli id delle categorie (di Prodotto datiAdmin)
        }

        //cerca nel database le categorie che hanno quegli id, e le inserisce nella lista 
        List<Categoria> categorie = categoriaRepository.findAllById(idCategorie);

        //viene lanciata un eccezione se non sono state scelte categorie o se il database ne trova di meno (riga sopra) di quelle richieste (che si trovano in idCategorie)
        if(categorie.isEmpty() || categorie.size() != idCategorie.size()){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Scegli almeno una categoria valida");
        }


        //i dati del prodotto (datiAdmin) vengono copiati nel nuovo prodotto (libroDaSalvare) 
        libroDaSalvare.setNome(datiAdmin.getNome());
        libroDaSalvare.setAutore(datiAdmin.getAutore());
        libroDaSalvare.setDescrizione(datiAdmin.getDescrizione());
        libroDaSalvare.setPrezzo(datiAdmin.getPrezzo());
        libroDaSalvare.setGiacenza(datiAdmin.getGiacenza());
        libroDaSalvare.setImmagine(datiAdmin.getImmagine());


        //sostituire le categorie del libro
        libroDaSalvare.getCategorie().clear();              //svuota le categorie che il libro aveva prima
        libroDaSalvare.getCategorie().addAll(categorie);    //aggiunge le nuove categorie (di Prodotto datiAdmin)
    }

}

package it.exolab.progetto_finale_java.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import it.exolab.progetto_finale_java.models.Prodotto;

//estendendo JpaRepository Spring capisce già che è una Repository, per questo da warning, è come ripetrlo due volte
//@Repository
public interface ProdottoRepository extends JpaRepository<Prodotto, Long>{
    
    //trova i libri attivi (presenti nel catalogo) che hanno nel titolo la parola cercata, se il testo è vuoto restituisce tutto il catalogo
    List<Prodotto> findByAttivoTrueAndNomeContainingIgnoreCase(String nome);

    //trova i libri attivi che hanno questa parola nel titolo e che hanno questa categoria (come sopra ma con una condizione in più)
    List<Prodotto> findByAttivoTrueAndNomeContainingIgnoreCaseAndCategorieId(String nome, Long categoriaId);

    //cerca un libro per id, solo se è attivo
    //Optional perchè il risultato può essere uno o nessuno visto che id è univoco, a differenza di List che può avere più di un risultato
    Optional<Prodotto> findByIdAndAttivoTrue(Long id);

}

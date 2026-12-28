package it.exolab.progetto_finale_java.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import it.exolab.progetto_finale_java.models.Categoria;

//estendendo JpaRepository Spring capisce già che è una Repository, per questo da warning, è come ripetrlo due volte
//@Repository
public interface CategoriaRepository extends JpaRepository<Categoria, Long>{
    
    //controlla se esiste già una categoria con quel nome
    boolean existsByNome(String nome);

    //Controlla se esiste un'altra categoria con lo stesso nome, escludendo quella con l'ID specificato
    boolean existsByNomeAndIdNot(String nome, Long id);

}

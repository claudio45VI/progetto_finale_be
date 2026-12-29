package it.exolab.progetto_finale_java.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import it.exolab.progetto_finale_java.models.Categoria;
import it.exolab.progetto_finale_java.repositories.CategoriaRepository;

@Service
public class CategoriaService {
    
    //Spring inietta automaticamente il Repository in questo campo
    @Autowired
    private CategoriaRepository categoriaRepository;


    //restituisce tutte le categorie
    public List<Categoria> findAll(){
        return categoriaRepository.findAll();
    }


    //cerca una categoria per id, se non esiste dà errore 404
    public Categoria findById(Long id){
        //Optional è un oggetto Java che può essere vuoto oppure no, in questo caso se pieno contiene una categoria
        Optional<Categoria> categoria = categoriaRepository.findById(id);
        //se la categoria non esiste, lanci errore 
        if(categoria.isEmpty()){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Categoria non trovata");
        }
        //categoria trovata
        return categoria.get();
    }


    //crea una nuova categoria (non possono esserci due categorie uguali)
    public Categoria save(Categoria nuovaCategoria){
        if(categoriaRepository.existsByNome(nuovaCategoria.getNome())){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Esiste già una categoria con questo nome");
        }
        Categoria categoria = new Categoria();
        categoria.setNome(nuovaCategoria.getNome());
        return categoriaRepository.save(categoria);
    }


    //modifica una categoria esistente
    public Categoria update(Long id, Categoria categoriaModificata){
        //cerca la categoria, se non esiste findById lancia errore
        Categoria categoria = findById(id);
        //controlla che il nome non sia usato da un'altra categoria
        if(categoriaRepository.existsByNomeAndIdNot(categoriaModificata.getNome(), id)){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Esiste già una categoria con questo nome");
        }
        categoria.setNome(categoriaModificata.getNome());
        return categoriaRepository.save(categoria);
    }

}

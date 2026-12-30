package it.exolab.progetto_finale_java.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import it.exolab.progetto_finale_java.models.Categoria;
import it.exolab.progetto_finale_java.services.CategoriaService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api")
public class CategoriaController {
    
    //Spring inietta automaticamente la Service in questo campo
    @Autowired
    private CategoriaService categoriaService;


    //CLIENTE (anche senza login)
    //GET /api/categorie -> restituisce tutte le categorie
    @GetMapping("/categorie")
    public List<Categoria> findAll(){
        return categoriaService.findAll();
    }
    

    //GET /api/categorie/{id} -> restituisce la categoria con quell'id
    @GetMapping("/categorie/{id}")
    public Categoria findById(@PathVariable Long id){
        return categoriaService.findById(id);
    }


    //ADMIN (indirizzi protetti da ControlloAdmin)
    //POST /api/admin/categorie -> crea una nuova categoria
    @PostMapping("/admin/categorie")
    @ResponseStatus(HttpStatus.CREATED)                                 //se la richiesta POST viene eseguita correttamente, il server restituisce il codice HTTP 201 (Created).
    public Categoria save(@Valid @RequestBody Categoria categoria){     //@Valid permette il controllo di @NotBlank e @Size nella classe model
        return categoriaService.save(categoria);                        //@RequestBody trasforma il JSON inviato dall'utente in un oggetto Categoria,  perchè Java lavora con gli oggetti e non direttamente con il JSON
    }



    //PUT /api/admin/categorie/{id} -> modifica il nome di una categoria
    @PutMapping("/admin/categorie/{id}")
    public Categoria update(@PathVariable Long id, @Valid @RequestBody Categoria categoria){
        return categoriaService.update(id, categoria);
    }

}

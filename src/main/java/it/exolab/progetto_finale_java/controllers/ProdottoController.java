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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import it.exolab.progetto_finale_java.models.Prodotto;
import it.exolab.progetto_finale_java.services.ProdottoService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api")
public class ProdottoController {
    
    @Autowired
    private ProdottoService prodottoService;


    //CLIENTE (anche senza login)
    //GET /api/prodotti                         -> tutto il catalogo (ma solo libri attivi/in vendita)
    //GET /api/prodotti?nome=rosa&categoriaId=3 -> catalogo con ricerca e filtro (i due valori della query string entrano nei parametri del metodo)
    @GetMapping("/prodotti")
    public List<Prodotto> findCatalogo(
        @RequestParam(defaultValue = "") String nome,           //se manca il nome viene usato un testo vuoto (""), e saranno restituiti tutti i libri (se c'è anche categoriaId, vengono restituiti tutti i libri con quella categoria)
        @RequestParam(required = false) Long categoriaId)       //categoriaId non è obbligatorio metterlo 
    {
        return prodottoService.findCatalogo(nome, categoriaId);
    }


    //GET /api/prodotti/{id} -> mostra il libro con questo id, ma solo se attivo (in vendita)
    @GetMapping("/prodotti/{id}")
    public Prodotto findAttivoById(@PathVariable Long id){     //prende l'id dall'URL e lo inserisce nel parametro del metodo
        return prodottoService.findAttivoById(id);
    }




    //ADMIN     (tutto ciò che inizia con /api/admin è protetto da ControlloAdmin)
    //GET /api/admin/prodotti -> mostra tutti i libri, anche quelli disattivati(non in vendita)
    @GetMapping("/admin/prodotti")
    public List<Prodotto> findAll(){
        return prodottoService.findAll();
    }


    //GET /api/admin/prodotti/{id} -> mostra il libro con questo id, anche se disattivato
    @GetMapping("/admin/prodotti/{id}")
    public Prodotto findById(@PathVariable Long id){
        return prodottoService.findById(id);
    }


    //POST /api/admin/prodotti -> crea/inserisci un nuovo libro
    @PostMapping("/admin/prodotti")
    @ResponseStatus(HttpStatus.CREATED)                             //se va tutto bene risponde con il codice 201 (Created)
    public Prodotto save(@Valid @RequestBody Prodotto prodotto){    //@RequestBody trasforma il JSON in un Prodotto, @Valid fa partire i controlli della model (@NotBlank, @Size, @NotNull, @Positive, @Min(0))
        return prodottoService.save(prodotto);
    }


    //PUT /api/admin/prodotti/{id} -> modifica un libro esistente
    @PutMapping("/admin/prodotti/{id}")
    public Prodotto update(@PathVariable Long id, @Valid @RequestBody Prodotto prodotto){   //id = quale libro modificare, prodotto = i nuovi dati che modificheranno quelli vecchi
        return prodottoService.update(id, prodotto);
    }


    //PUT /api/admin/prodotti/{id}/attivo?attivo=false -> attiva (true è in vendita) o disattiva (false non è in vendita) un libro
    @PutMapping("/admin/prodotti/{id}/attivo")
    public Prodotto cambiaAttivo(@PathVariable Long id, @RequestParam Boolean attivo){   //@RequestParam legge il valore scritto dopo il ?
        return prodottoService.cambiaAttivo(id, attivo);
    }

}

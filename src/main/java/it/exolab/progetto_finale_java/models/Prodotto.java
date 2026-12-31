package it.exolab.progetto_finale_java.models;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "prodotto")
public class Prodotto {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Il titolo è obbligatorio")
    @Size(max = 100, message = "Il titolo può avere al massimo 100 caratteri")
    private String nome;                                                       //titolo del libro

    @NotBlank(message = "L'autore è obbligatorio")
    @Size(max = 100, message = "L'autore può avere al massimo 100 caratteri")
    private String autore;

    @Column(columnDefinition = "TEXT")
    private String descrizione;                                       //nel database la colonna è di tipo TEXT, per testi più lunghi

    @NotNull(message = "Il prezzo è obbligatorio")                    //controllo: il prezzo deve esserci (NotNull per i numeri, NotBlank per le strighe)
    @Positive(message = "Il prezzo deve essere maggiore di zero")     //controllo: il prezzo deve essere maggiore di zero
    private BigDecimal prezzo;

    @NotNull(message = "La giacenza è obbligatoria")
    @Min(value = 0, message = "La giacenza non può essere negativa") //controllo: le copie non devono scendere sotto lo 0
    private Integer giacenza;                                        //copie disponibili

    @Size(max = 500, message = "Il percorso dell'immagine può avere al massimo 500 caratteri")                                       
    private String immagine;                                         //percorso immagine

    @NotNull
    private Boolean attivo = true;                                   //false = tolto dal catalogo

    @ManyToMany                                                      //relazione molti a molti, un libro può avere più categorie, una categoria può avere più libri
    @JoinTable(                                                      //annotazione tabella ponte
        name = "prodotto_categoria",                                 //nome della tabella ponte
        joinColumns = @JoinColumn(name = "prodotto_id"),             //colonna (fk) che punta alla pk di prodotto (libro)
        inverseJoinColumns = @JoinColumn(name = "categoria_id")      //colonna (fk) che punta alla pk di categoria
    )
    private Set<Categoria> categorie = new HashSet<>();              //categorie di questo libro

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getAutore() {
        return autore;
    }

    public void setAutore(String autore) {
        this.autore = autore;
    }

    public String getDescrizione() {
        return descrizione;
    }

    public void setDescrizione(String descrizione) {
        this.descrizione = descrizione;
    }

    public BigDecimal getPrezzo() {
        return prezzo;
    }

    public void setPrezzo(BigDecimal prezzo) {
        this.prezzo = prezzo;
    }

    public Integer getGiacenza() {
        return giacenza;
    }

    public void setGiacenza(Integer giacenza) {
        this.giacenza = giacenza;
    }

    public String getImmagine() {
        return immagine;
    }

    public void setImmagine(String immagine) {
        this.immagine = immagine;
    }

    public Boolean getAttivo() {
        return attivo;
    }

    public void setAttivo(Boolean attivo) {
        this.attivo = attivo;
    }

    public Set<Categoria> getCategorie() {
        return categorie;
    }

    public void setCategorie(Set<Categoria> categorie) {
        this.categorie = categorie;
    }

}

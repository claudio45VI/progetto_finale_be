package it.exolab.progetto_finale_java.models;

import java.util.HashSet;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "utente")
public class Utente {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Il nome è obbligatorio")
    @Size(max = 50, message = "Il nome può avere al massimo 50 caratteri")
    private String nome;

    @NotBlank(message = "Il cognome è obbligatorio")
    @Size(max = 50, message = "Il cognome può avere al massimo 50 caratteri")
    private String cognome;

    @NotBlank(message = "L'email è obbligatoria")
    @Email(message = "L'email non è valida")                                          //controlla che abbia un formato valido per un indirizzo email 
    @Size(max = 100, message = "L'email può avere al massimo 100 caratteri")
    @Column(unique = true)                                                            //nel database l'email è univoca, due utenti non possono avere la stessa email
    private String email;

    @NotBlank(message = "La password è obbligatoria")
    @Size(min = 8, max = 72, message = "La password deve avere tra 8 e 72 caratteri") //la password deve avere almeno 8 caratteri e non più di 72 (limite di BCrypt che rende la password illeggibile)
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)                            //la password si riceve, ma non viene mai mandata nelle risposte JSON
    private String password;

    @NotBlank
    private String ruolo = "CLIENTE";                                                 //CLIENTE o ADMIN, chi si registra parte sempre da CLIENTE

    //i libri che l'utente ha salvato nella wishlist
    @ManyToMany                                                                       //relazione molti a molti, un utente salva tanti libri, un libro è salvato da tanti utenti
    @JoinTable(                                                                       //annotazione tabella ponte
        name = "wishlist",                                                            //nome della tabella ponte
        joinColumns = @JoinColumn(name = "utente_id"),                                //colonna (fk) che punta alla pk di utente
        inverseJoinColumns = @JoinColumn(name = "prodotto_id")                        //colonna (fk) che punta alla pk di prodotto (libro)
    )
    @JsonIgnore                                                                       //la wishlist non compare nel JSON dell'utente (vengono mostrati solo i suoi dati)
    private Set<Prodotto> wishlist = new HashSet<>();                                 //il set impedisce doppioni, quindi nella wishlist non si possono salvare più di una copia di ogni libro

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

    public String getCognome() {
        return cognome;
    }

    public void setCognome(String cognome) {
        this.cognome = cognome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRuolo() {
        return ruolo;
    }

    public void setRuolo(String ruolo) {
        this.ruolo = ruolo;
    }

    public Set<Prodotto> getWishlist() {
        return wishlist;
    }

    public void setWishlist(Set<Prodotto> wishlist) {
        this.wishlist = wishlist;
    }

}

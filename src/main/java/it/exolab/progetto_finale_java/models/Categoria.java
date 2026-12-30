package it.exolab.progetto_finale_java.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "categoria")
public class Categoria {
    
    @Id                                                                                      //chiave primaria della tabella
    @GeneratedValue(strategy=GenerationType.IDENTITY)                                        //auto increment
    private Long id;

    @NotBlank(message = "Il nome della categoria è obbligatorio")                            //controllo: la stringa non deve essere null, vuota o fatta solo di spazi
    @Size(max = 50, message = "Il nome della categoria può avere al massimo 50 caratteri")   //controllo: la stringa non deve superare i 50 caratteri
    @Column(unique = true, length = 50)                                                      //colonna univoca con VARCHAR(50)
    private String nome;                                                                     //categoria esempio fantasy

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
}

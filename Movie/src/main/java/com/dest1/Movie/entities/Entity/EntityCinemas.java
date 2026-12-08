package com.dest1.Movie.entities.Entity;

import com.dest1.Movie.entities.Entity.Enum.Genero;
import com.dest1.Movie.entities.Entity.Enum.cinemas;
import com.dest1.Movie.entities.Entity.Enum.shopping;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class EntityCinemas {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    private int id;
    private cinemas cinemas;
    private shopping Shopping;
    private String cidade;
    private String endereco;
    private Genero estado;


    public EntityCinemas() {
    }

    public EntityCinemas(Genero estado, String endereco, String cidade, shopping shopping, cinemas cinemas, int id) {
        this.estado = estado;
        this.endereco = endereco;
        this.cidade = cidade;
        Shopping = shopping;
        this.cinemas = cinemas;
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public cinemas getCinemas() {
        return cinemas;
    }

    public void setCinemas(cinemas cinemas) {
        this.cinemas = cinemas;
    }

    public shopping getShopping() {
        return Shopping;
    }

    public void setShopping(shopping shopping) {
        Shopping = shopping;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public Genero getEstado() {
        return estado;
    }

    public void setEstado(Genero estado) {
        this.estado = estado;
    }
}

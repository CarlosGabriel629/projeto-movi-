package com.dest1.Movie.entities.Entity;

import com.dest1.Movie.entities.Entity.Enum.Genero;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;


@Entity
public class EntityFilmes {

    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    private int id;
    private Genero genero;
    private String titulo;
    private int duracao;
    private String classificacao;
    private String sinopsis;
    private String dataStreia;

    public EntityFilmes() {
    }

    public EntityFilmes(int id, Genero genero, String titulo, int duracao, String classificacao, String sinopsis, String dataStreia) {
        this.id = id;
        this.genero = genero;
        this.titulo = titulo;
        this.duracao = duracao;
        this.classificacao = classificacao;
        this.sinopsis = sinopsis;
        this.dataStreia = dataStreia;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Genero getGenero() {
        return genero;
    }

    public void setGenero(Genero genero) {
        this.genero = genero;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getDuracao() {
        return duracao;
    }

    public void setDuracao(int duracao) {
        this.duracao = duracao;
    }

    public String getClassificacao() {
        return classificacao;
    }

    public void setClassificacao(String classificacao) {
        this.classificacao = classificacao;
    }

    public String getSinopsis() {
        return sinopsis;
    }

    public void setSinopsis(String sinopsis) {
        this.sinopsis = sinopsis;
    }

    public String getDataStreia() {
        return dataStreia;
    }

    public void setDataStreia(String dataStreia) {
        this.dataStreia = dataStreia;
    }
}

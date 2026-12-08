package com.dest1.Movie.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class EntityIngressos {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    private int id;
    private int precoIngresso;
    private int tipoIngresso;

    public EntityIngressos(int id, int precoIngresso, int tipoIngresso) {
        this.id = id;
        this.precoIngresso = precoIngresso;
        this.tipoIngresso = tipoIngresso;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getPrecoIngresso() {
        return precoIngresso;
    }

    public void setPrecoIngresso(int precoIngresso) {
        this.precoIngresso = precoIngresso;
    }

    public int getTipoIngresso() {
        return tipoIngresso;
    }

    public void setTipoIngresso(int tipoIngresso) {
        this.tipoIngresso = tipoIngresso;
    }
}

package com.dest1.Movie.entities.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class EntitySessoes {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    private int id;
    private int dataSessao;
    private int horaSessao;
    private int precoSessao;

    public EntitySessoes() {
    }

    public EntitySessoes(int id, int dataSessao, int horaSessao, int precoSessao) {
        this.id = id;
        this.dataSessao = dataSessao;
        this.horaSessao = horaSessao;
        this.precoSessao = precoSessao;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getDataSessao() {
        return dataSessao;
    }

    public void setDataSessao(int dataSessao) {
        this.dataSessao = dataSessao;
    }

    public int getHoraSessao() {
        return horaSessao;
    }

    public void setHoraSessao(int horaSessao) {
        this.horaSessao = horaSessao;
    }

    public int getPrecoSessao() {
        return precoSessao;
    }

    public void setPrecoSessao(int precoSessao) {
        this.precoSessao = precoSessao;
    }
}

package com.dest1.Movie.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
@Entity
public class EntityCompra  {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    private int id;
    private int dataCompra;
    private int valorTotal;
    private int statusCompra;

    public EntityCompra() {
    }

    public EntityCompra(int id, int dataCompra, int valorTotal, int statusCompra) {
        this.id = id;
        this.dataCompra = dataCompra;
        this.valorTotal = valorTotal;
        this.statusCompra = statusCompra;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getDataCompra() {
        return dataCompra;
    }

    public void setDataCompra(int dataCompra) {
        this.dataCompra = dataCompra;
    }

    public int getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(int valorTotal) {
        this.valorTotal = valorTotal;
    }

    public int getStatusCompra() {
        return statusCompra;
    }

    public void setStatusCompra(int statusCompra) {
        this.statusCompra = statusCompra;
    }
}

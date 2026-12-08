package com.dest1.Movie.repositories;

import com.dest1.Movie.entities.Entity.*;
import com.dest1.Movie.entities.EntityCompra;
import com.dest1.Movie.entities.EntityIngressos;
import com.dest1.Movie.entities.EntityUsuario;
import org.springframework.data.jpa.repository.JpaRepository;

import javax.swing.text.html.parser.Entity;

@org.springframework.stereotype.Repository
public interface Repository extends JpaRepository<Entity, Integer> {
}

package com.frig0polla.practica9roguelikesergioluna.types;


import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

@Data
@Entity
@Table(name = "juego")
public class Juego {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column( nullable = false)
    private String titulo;

    @Column(name ="anio_lanzamiento", nullable = false)
    private Integer anioLanzamiento;

    @Column(nullable = false)
    private String estudio;

    @Column(nullable = true)
    private String descripcion;

    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    @OneToMany(
            mappedBy = "juego",
            cascade = CascadeType.PERSIST,
            fetch = FetchType.LAZY)
    private List<Personaje> personajes = new ArrayList<>();



}

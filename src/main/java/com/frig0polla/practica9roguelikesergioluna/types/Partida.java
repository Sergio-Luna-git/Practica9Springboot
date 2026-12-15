package com.frig0polla.practica9roguelikesergioluna.types;


import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Data
@Entity
@Table( name = "partida")
public class Partida {
    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String semilla;

    @Column( nullable = false)
    private LocalDate fecha;

    @Column(name = "piso_alcanzado", nullable = false )
    private Integer pisoAlcanzado;

    @Column(nullable = false)
    private Integer finalizada;

    @Column(name = "duracion_segundos", nullable = true)
    private Integer duracionSegundos;

    @ManyToOne( cascade = CascadeType.PERSIST )
    @JoinColumn(
            name = "personaje_id",
            foreignKey = @ForeignKey( name = "FK_PART_PERS"))
    private Personaje personaje;

    @OneToMany(
            mappedBy = "partida",
            cascade = CascadeType.PERSIST,
            fetch = FetchType.LAZY)
    private List<ObjetoRecogido> objetos = new ArrayList<>();

}

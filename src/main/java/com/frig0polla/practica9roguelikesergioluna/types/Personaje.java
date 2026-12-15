package com.frig0polla.practica9roguelikesergioluna.types;


import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.data.repository.query.parser.Part;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Data
@Entity
@Table(name = "personaje")
public class Personaje {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String nombre;

    @Column(nullable = false)
    private Integer vida_inicial;

    @Column(precision =3, scale = 1, nullable = false)
    private BigDecimal velocidad;

    @Column(nullable = true)
    private String descripcion;

    @ManyToOne( cascade = CascadeType.PERSIST)
    @JoinColumn(
            name = "juego_id",
            foreignKey = @ForeignKey( name = "FK_PERS_PART"))
    private Juego juego;

    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    @OneToMany(
            mappedBy = "personaje",
            cascade = CascadeType.PERSIST,
            fetch = FetchType.LAZY)
    private List<Partida> partidas = new ArrayList<>();

}

package com.frig0polla.practica9roguelikesergioluna.types;

import com.frig0polla.practica9roguelikesergioluna.enums.Rareza;
import com.frig0polla.practica9roguelikesergioluna.enums.Tipo;
import jakarta.persistence.*;
import lombok.Data;
import lombok.ToString;
import lombok.extern.apachecommons.CommonsLog;
import org.hibernate.annotations.ConcreteProxy;
import org.hibernate.annotations.OnDelete;

import java.util.ArrayList;
import java.util.List;

@Data
@Entity
@Table( name = "objeto")
public class Objeto {
    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column( nullable = false)
    private String nombre;

    @Enumerated( EnumType.STRING)
    @Column( nullable = false)
    private Tipo tipo;

    @Enumerated( EnumType.STRING)
    @Column( nullable = false )
    private Rareza rareza;

    @Column( nullable = false )
    private Integer calidad;

    @Column( nullable = true )
    private String descripcion;

    @OneToMany(
            mappedBy = "objeto",
            cascade = CascadeType.PERSIST,
            fetch = FetchType.LAZY)
    private List<ObjetoRecogido> partidas = new ArrayList<>();

}

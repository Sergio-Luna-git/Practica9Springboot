package com.frig0polla.practica9roguelikesergioluna.types;

import jakarta.persistence.*;
import lombok.Data;
import lombok.ToString;

@Data
@ToString
@Embeddable
class ClaveCompuesta{
    private Integer partidaId;
    private Integer objetoId;
}

@Data
@Entity
@Table(name = "objeto_recogido")
public class ObjetoRecogido {

    @EmbeddedId
    private ClaveCompuesta id;

    @ManyToOne
    @MapsId("objetoId")
    @JoinColumn(
            name = "objeto_id"
    )
    private Objeto objeto;

    @ManyToOne
    @MapsId("partidaId")
    @JoinColumn(
            name = "partida_id"
    )
    private Partida partida;

    @Column( name = "piso_recogido",nullable = false )
    private Integer pisoRecogido;

    @Column( nullable = false )
    private Integer orden;

}

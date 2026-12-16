package com.frig0polla.practica9roguelikesergioluna.repositories;


import com.frig0polla.practica9roguelikesergioluna.enums.Rareza;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class Consultas {
    @PersistenceContext
    private EntityManager entityManager;


    //Partidas de cada personaje. Muestra el nombre
    // del personaje, la semilla y el piso alcanzado
    // de cada partida jugada con él.
    public List<Object[]> consulta1(){
        return entityManager
                .createQuery(
                        "select c.nombre, p.semilla, p.pisoAlcanzado " +
                                "from Partida p " +
                                "left join p.personaje c ",
                        Object[].class
                ).getResultList();
    }

    //Objetos recogidos en una partida concreta.
    // Dada una semilla, muestra los objetos recogidos
    // en esa partida, con el piso en el que se recogió
    // cada uno y el orden de recogida (ordenados por ese orden).
    public List<Object[]> consulta2(String semilla) {
        return entityManager
                .createQuery(
                        "select p.semilla, o.nombre, ro.pisoRecogido, ro.orden " +
                                "from Partida p " +
                                "left join p.objetos ro " +
                                "left join ro.objeto o " +
                                "where p.semilla =: semilla " +
                                "order by ro.orden",
                        Object[].class
                )
                .setParameter("semilla", semilla)
                .getResultList();
    }

    //Popularidad de los objetos. Para cada objeto,
    // cuántas veces se ha recogido en total (en cualquier partida),
    // de más a menos recogido.
    public List<Object[]> consulta3() {
        return entityManager
                .createQuery(
                        "select o.nombre, count(p.id) as total " +
                                "from ObjetoRecogido ro " +
                                "left join ro.partida p " +
                                "left join ro.objeto o " +
                                "group by o.nombre " +
                                "order by total DESC",
                        Object[].class
                ).getResultList();
    }

    //Partidas por personaje. Para cada personaje, cuántas
    // partidas se han jugado en total y cuántas de ellas están
    // finalizadas.
    public List<Object[]> consulta4() {
        return entityManager
                .createQuery(
                        "select c.nombre, count(p) as total_partidas," +
                                "sum( case when p.finalizada = true then 1 else 0 end) " +
                                "from Personaje c " +
                                "left join c.partidas p " +
                                "group by c.nombre",
                        Object[].class
                ).getResultList();
    }

    //Cantidad de objetos únicos recogidos en partidas finalizadas,
    // agrupados por personaje y piso.
    public List<Object[]> consulta5 () {
        return entityManager
                .createQuery(
                        "select count(r), c.nombre, r.pisoRecogido " +
                                "from Partida p " +
                                "join p.personaje c " +
                                "join p.objetos r " +
                                "join r.objeto o " +
                                "where o.rareza = :rareza " +
                                "and p.finalizada = true " +
                                "group by c.nombre, r.pisoRecogido",
                        Object[].class
                )
                //crear var rareza en consulta
                //y entonces aqui ponerle el valor para
                //hacer guay la condicion
                .setParameter("rareza", Rareza.UNICA)
                .getResultList();
    }

    // Partidas jugadas por juego. Para cada juego del catálogo, cuántas
    // partidas se han registrado en total (sumando las de todos sus personajes),
    // de más a menos jugado.
    public List<Object[]> consulta6() {
        return entityManager
                .createQuery(
                        "select j.titulo, count(p) " +
                                "from Juego j " +
                                "left join j.personajes c " +
                                "left join c.partidas p " +
                                "group by j.id, j.titulo " +
                                "order by count(p)",
                        Object[].class
                ).getResultList();
    }

}

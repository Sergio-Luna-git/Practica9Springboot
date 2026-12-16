package com.frig0polla.practica9roguelikesergioluna;

import com.frig0polla.practica9roguelikesergioluna.repositories.Consultas;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Arrays;
import java.util.List;

@SpringBootApplication
public class Practica9RoguelikeSergioLunaApplication implements CommandLineRunner {

    private Consultas consultas;


    public Practica9RoguelikeSergioLunaApplication(Consultas consultas) {
        this.consultas = consultas;
    }

    @Override
    public void run(String... args) {
        mostrar("Consulta 1", consultas.consulta1());
        mostrar("Consulta 2", consultas.consulta2("semilla_ejemplo"));
        mostrar("Consulta 3", consultas.consulta3());
        mostrar("Consulta 4", consultas.consulta4());
        mostrar("Consulta 5", consultas.consulta5());
        mostrar("Consulta 6", consultas.consulta6());
    }


    public void mostrar(String texto, List<Object[]> lista_consultas) {
        System.out.println(texto);
        lista_consultas.forEach(fila -> System.out.println(Arrays.toString(fila)));
    }

    public static void main(String[] args) {
        SpringApplication.run(Practica9RoguelikeSergioLunaApplication.class, args);
    }

}

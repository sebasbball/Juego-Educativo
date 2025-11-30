package edu.juego;

//Pregunta.java
import java.util.List;
import java.util.Random;

/**
* Representa una operación matemática y sus posibles respuestas.
*/
public class Pregunta {
 private String enunciado;
 private List<Respuesta> opciones;

 public Pregunta() {
     generarOperacionAleatoria();
 }

 private void generarOperacionAleatoria() {
     Random rand = new Random();
     int a = rand.nextInt(10);
     int b = rand.nextInt(10);
     enunciado = a + " + " + b;
     int resultado = a + b;

     // Crear respuestas (una correcta y otras incorrectas)
     opciones = List.of(
         new Respuesta(resultado, true),
         new Respuesta(resultado + 1, false),
         new Respuesta(resultado - 1, false)
     );
 }

 public String getEnunciado() { return enunciado; }
 public List<Respuesta> getOpciones() { return opciones; }
}

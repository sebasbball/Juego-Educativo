package edu.juego;

//Juego.java
import java.util.ArrayList;
import java.util.List;

/**
* Clase que administra el flujo del juego:
* rondas, puntuación y vidas.
*/
public class Juego {
 private Jugador jugador;
 private int puntuacion;
 private int vidas;
 private List<Pregunta> preguntas;

 public Juego(Jugador jugador) {
     this.jugador = jugador;
     this.puntuacion = 0;
     this.vidas = 3; // número inicial de vidas
     this.preguntas = new ArrayList<>();
 }

 public void iniciarRonda() {
     // Generar nueva pregunta
     Pregunta p = new Pregunta();
     preguntas.add(p);
 }

 public boolean responder(Respuesta respuesta) {
     if (respuesta.esCorrecta()) {
         puntuacion += 10;
         return true;
     } else {
         vidas--;
         return false;
     }
 }

 public boolean juegoTerminado() {
     return vidas <= 0;
 }

 // Getters
 public int getPuntuacion() { return puntuacion; }
 public int getVidas() { return vidas; }
}

package edu.juego;

//Respuesta.java
/**
* Representa una opción de respuesta en pantalla.
*/
public class Respuesta {
 private int valor;
 private boolean correcta;

 public Respuesta(int valor, boolean correcta) {
     this.valor = valor;
     this.correcta = correcta;
 }

 public int getValor() { return valor; }
 public boolean esCorrecta() { return correcta; }
}

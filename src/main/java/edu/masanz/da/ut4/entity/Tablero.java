package edu.masanz.da.ut4.entity;

import edu.masanz.da.ut4.util.Util;

public class Tablero {

    private int anchura;
    private int altura;
    private String nombreJugador;
    private Barco barco1;
    private Barco barco2;
    private Barco barco3;

    public Tablero(int anchura, int altura, String nombreJugador) {
        this.anchura = anchura;
        this.altura = altura;
        this.nombreJugador = nombreJugador;
    }

    // region getters

    public int getAnchura() {
        return anchura;
    }

    public int getAltura() {
        return altura;
    }

    public String getNombreJugador() {
        return nombreJugador;
    }

    // endregion

    public boolean sePuedeColocar(Barco barco) {
        if (barco.getFila() < 0) {
            return false;
        }
        if (barco.getFila() >= altura) {
            return false;
        }
        if (barco.getColumna() < 0) {
            return false;
        }
        if (barco.getColumna() >= anchura) {
            return false;
        }
        if (barco.isVertical()) {
//            if (barco.getFila() + barco.getLongitud()) {
//                return false;
//            }
            return false;
        }
        return true;
    }

    public boolean hayColision(Barco barco1, Barco barco2) {
        return false;
    }

    public boolean colocarBarco(Barco barco) {
        return false;
    }

    public void mostrarTablero() {
    }

    public void generarTablero() {
    }

    public boolean haPerdido() {
        return false;
    }

    public void recibirDisparo(int fila, int columna) {
    }

}

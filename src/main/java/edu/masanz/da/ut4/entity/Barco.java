package edu.masanz.da.ut4.entity;

import edu.masanz.da.ut4.util.Util;

import java.util.Random;

public class Barco {

    private int fila;
    private int columna;
    private boolean vertical;
    private int longitud;
    private int vidas;
    private String color;

    public Barco(int fila, int columna, boolean vertical, int longitud, String color) {
        this.fila = fila;
        this.columna = columna;
        this.vertical = vertical;
        this.longitud = longitud;
        if(longitud < Util.LONG_MIN_BARCO){
            this.longitud = Util.LONG_MIN_BARCO;
        }
        if(longitud > Util.LONG_MAX_BARCO){
            this.longitud = Util.LONG_MAX_BARCO;
        }
        this.color = color;
        this.vidas = Util.VIDAS_BARCO;
    }

    public Barco() {
        Random generador = new Random();
        this.fila = generador.nextInt(0, Util.ALTURA_TABLERO);
        this.columna = generador.nextInt(0, Util.ANCHURA_TABLERO);
        if(generador.nextInt(0,2) == 0){
            this.vertical = true;
        } else {
            this.vertical = false;
        }
        this.longitud = generador.nextInt(Util.LONG_MIN_BARCO, Util.LONG_MAX_BARCO+1);
        this.vidas = Util.VIDAS_BARCO;
        int numAleatorio = generador.nextInt(0,5);
        switch (numAleatorio){
            case 0 -> this.color = Util.ROJO;
            case 1 -> this.color = Util.AMARILLO;
            case 2 -> this.color = Util.CIAN;
            case 3 -> this.color = Util.MAGENTA;
            case 4 -> this.color = Util.VERDE;
        }
    }

    // region getters

    public int getFila() {
        return fila;
    }

    public int getColumna() {
        return columna;
    }

    public boolean isVertical() {
        return vertical;
    }

    public int getLongitud() {
        return longitud;
    }

    public int getVidas() {
        return vidas;
    }

    public String getColor() {
        return color;
    }

    // endregion

    public boolean estaEn(int fila, int columna) {
        if (vertical) {
            if (this.columna != columna) {
                return false;
            }
            if (fila < this.fila) {
                return false;
            }
            if (fila >= this.fila + longitud) {
                return false;
            }
            return true;
        } else {
            if (fila != this.fila) {
                return false;
            }
            if (columna < this.columna) {
                return false;
            }
            if (columna >= this.columna + longitud) {
                return false;
            }
            return true;
        }
    }

    public void tocado(int numBarco, String nombreJugador) {
        if (vidas > 0) {
            vidas--;
            String txt = String.format("EL BARCO [%d] DE %s HA SIDO TOCADO\n", numBarco, nombreJugador);
            if (vidas == 0) {
                hundido();
            }
        }
    }

    public void hundido() {
        System.out.println("¡Y HUNDIDO!");
    }

    @Override
    public String toString() {
        return this.color + "Barco{" +
                "fila: \"" + fila + "\"" +
                ", columna: \"" + columna + "\"" +
                ", esVertical: \"" + vertical + "\"" +
                ", longitud: \"" + longitud + "\"" +
                ", vidas: \"" + vidas + "\"" +
                '}' + Util.RESET;
    }
}

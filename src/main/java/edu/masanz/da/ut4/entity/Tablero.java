package edu.masanz.da.ut4.entity;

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
}

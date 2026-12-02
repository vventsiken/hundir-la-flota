package edu.masanz.da.ut4.entity;

public class tablero {
    int anchura;
    int altura;
    String nombreJugador;
    Barco barco1;
    Barco barco2;
    Barco barco3;

    public tablero(int anchura, int altura, String nombreJugador) {
        this.anchura = anchura;
        this.altura = altura;
        this.nombreJugador = nombreJugador;
    }

    public boolean sePuedeColocar (){
        return false;
    }

    public boolean hayColision(Barco barco1, Barco barco2){
        return false;

    }
}

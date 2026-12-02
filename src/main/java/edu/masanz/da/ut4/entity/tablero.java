package edu.masanz.da.ut4.entity;

import edu.masanz.da.ut4.util.Util;

public class tablero {
    private int anchura;
    private int altura;
    private String nombreJugador;
    private Barco barco1;
    private Barco barco2;
    private Barco barco3;

    public tablero(int anchura, int altura, String nombreJugador) {
        this.anchura = anchura;
        this.altura = altura;
        this.nombreJugador = nombreJugador;
    }

    public boolean sePuedeColocarBarco (Barco barco){

        if (barco.getFila() < 0) {return false;}
        if (barco.getFila() >= altura) {return false;}
        if (barco.getColumna() > Util.ANCHURA_TABLERO) {return false;}
        if (barco.getColumna() >= anchura) {return false;}
        if (barco.isVertical()){
//            if (barco.getFila() + barco.getLongitud())
        }
        return true;
    }

    public boolean hayColision(Barco barco1, Barco barco2){
        return false;

    }
}

package modelos;

import arkanoid.Juego;

import java.util.Observable;

public class ModeloAjustes extends Observable {

    private String modoDaltonico;
    private int velocidad;

    public ModeloAjustes(String modoDaltonico, int velocidadBola) {
        this.modoDaltonico = modoDaltonico;
        this.velocidad = velocidadBola;
    }

    public String getModoDaltonico() {
        return modoDaltonico;
    }

    public void setModoDaltonico(String modoDaltonico) {
        this.modoDaltonico = modoDaltonico;
    }

    public int getVelocidad() {
        return velocidad;
    }

    public void setVelocidad(int velocidad) {
        this.velocidad = velocidad;
        Juego.FPS = velocidad;
    }
}
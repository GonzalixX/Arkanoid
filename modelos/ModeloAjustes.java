package modelos;

import java.util.Observable;

public class ModeloAjustes extends Observable {

    private String modoDaltonico;
    private int dificultad;

    public ModeloAjustes(String modoDaltonico, int dificultad) {
        this.modoDaltonico = modoDaltonico;
        this.dificultad = dificultad;
    }

    public String getModoDaltonico() {
        return modoDaltonico;
    }

    public void setModoDaltonico(String modoDaltonico) {
        this.modoDaltonico = modoDaltonico;
    }

    public int getDificultad() {
        return dificultad;
    }

    public void setDificultad(int dificultad) {
        this.dificultad = dificultad;
    }
}
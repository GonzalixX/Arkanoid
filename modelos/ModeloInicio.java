package modelos;

import javax.sound.sampled.Clip;
import java.awt.*;
import java.util.Observable;

public class ModeloInicio extends Observable {
    private boolean modo;
    private int tamanio;
    private Font letra = new Font("Tahoma", Font.BOLD, 16);
    private Font letra2 = new Font("Tahoma", Font.BOLD, 32);
    private String español = "INICIAR SESIÓN";
    private String mensajeInicio = "INICIO DE SESIÓN";
    private String ingles = "LOG IN";
    private String idiomaTexto = español;

    public String getTexto(){
        return idiomaTexto;
    }
    public String getMensajeInicio(){
        return mensajeInicio;
    }

    public Font getLetra(){
        return letra;
    }
    public int getTamanio(){
        return tamanio;
    }

}

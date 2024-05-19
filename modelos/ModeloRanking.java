package modelos;

import java.awt.*;
import java.util.Observable;

public class ModeloRanking extends Observable {
    private final Font letra = new Font("Tahoma", Font.BOLD, 16);
    private final Font letra2 = new Font("Tahoma", Font.BOLD, 32);
    private final String español = "INICIAR SESIÓN";
    private final String mensajeInicio = "INICIO DE SESIÓN";
    private final String idiomaTexto = español;

    public String getTexto() {
        return idiomaTexto;
    }

    public String getMensajeInicio() {
        return mensajeInicio;
    }

    public Font getLetra() {
        return letra;
    }
}

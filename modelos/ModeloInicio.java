package modelos;

import java.awt.*;
import java.util.Observable;

public class ModeloInicio extends Observable {

    private final Font letra = new Font("Tahoma", Font.BOLD, 16);
    private final String español = "INICIAR SESIÓN";
    private final String idiomaTexto = español;

    public String getTexto() {
        return idiomaTexto;
    }

    public Font getLetra() {
        return letra;
    }


}

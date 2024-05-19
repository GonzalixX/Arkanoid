package bloockbreaker;

import java.io.Serializable;

public class Usuario implements Serializable {
    private final String nombre;
    public boolean[] niveles = {true, false, false, false, false, false, false, false, false};
    public int mejorPuntuacion = 0;

    public Usuario(String nombre) {
        this.nombre = nombre;
        if (nombre.equals("admin")) {
            for (int i = 0; i < 9; i++) {
                niveles[i] = true;
            }
        }
    }

    public String getNombre() {
        return nombre;
    }

    public int getPuntuacion() {
        return mejorPuntuacion;
    }
}

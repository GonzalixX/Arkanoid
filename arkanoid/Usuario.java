package arkanoid;

import java.io.Serializable;

public class Usuario implements Serializable {
    private String nombre;
    public boolean niveles[]={true,false,false,false,false,false,false,false,false};
    public int mejorPuntuacion = 0;

    public Usuario(String nombre){
        this.nombre = nombre;
    }
    public String getNombre(){
        return nombre;
    }
    public int getPuntuacion(){return mejorPuntuacion;}
}

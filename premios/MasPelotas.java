package premios;

import javax.swing.*;
import java.awt.*;

import static assets.constantes.*;

public class MasPelotas extends Premio {


    public MasPelotas(int posx, int posy) {
        super(posx, posy, ANCHO_PELOTA, ALTO_PELOTA);
        setFondo(new ImageIcon(this.getClass().getResource("/assets/imagenes/bola_trans.png")).getImage());
    }

    public static int getAncho() {
        return ANCHO_PELOTA;
    }

    public static int getAlto() {
        return ALTO_PELOTA;
    }

    public void pinta(Graphics gr) {
        gr.setColor(GREEN);
        gr.fillOval(getPosX(), getPosY(), ANCHO_PELOTA - 1, ALTO_PELOTA - 1);
        super.pinta(gr);
    }
}

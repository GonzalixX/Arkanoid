package premios;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;

import static assets.constantes.ALTO_PREMIO;
import static assets.constantes.ANCHO_PREMIO;

public class Acelerador extends Premio {

    public Acelerador(int posx, int posy) {
        super(posx, posy, ANCHO_PREMIO, ALTO_PREMIO);
        redimensionarImagen();
    }

    public static int getAncho() {
        return ANCHO_PREMIO;
    }

    /**
     * Redimensiona la imagen del premio
     */
    public void redimensionarImagen() {
        // Cargar la imagen original
        Image imagenOriginal = new ImageIcon(this.getClass().getResource("/assets/imagenes/acelerar.png")).getImage();
        // Dimensiones deseadas para la imagen redimensionada
        int nuevoAncho = 40;
        int nuevoAlto = 20;
        // Crear una imagen vacía con las dimensiones deseadas
        BufferedImage imagenRedimensionada = new BufferedImage(nuevoAncho, nuevoAlto, BufferedImage.TYPE_INT_RGB);
        // Redimensionar la imagen original a la nueva imagen
        Graphics2D g = imagenRedimensionada.createGraphics();
        g.drawImage(imagenOriginal, 0, 0, nuevoAncho, nuevoAlto, null);
        g.dispose();
        // Establecer la imagen redimensionada como fondo del premio
        setFondo(imagenRedimensionada);

    }

    public int getAlto() {
        return ALTO_PREMIO;
    }
}
package modelos;

import javax.swing.*;
import java.awt.*;

public class Raqueta {

    // Constants
    public static int RACKET_W = 50;
    public static int RACKET_H = 15;
    public static int DESPL = 5;

    // Attributes
    private int coordX;
    private int coordY;

    // Images for the racket
    private Image leftImage;
    private Image centerImage;
    private Image rightImage;

    public Raqueta(int coordX, int coordY, int windowWidth, int windowHeight) {
        this.coordX = coordX;
        this.coordY = coordY;
        initializeImages(windowWidth, windowHeight);
    }

    private void initializeImages(int windowWidth, int windowHeight) {
        RACKET_W = 20 + 30 * windowWidth / 277;
        RACKET_H = 10 + 5 * windowHeight / 450;

        leftImage = new ImageIcon(getClass().getResource("/imagenes/raq_l.png")).getImage();
        centerImage = new ImageIcon(getClass().getResource("/imagenes/raq_c.png")).getImage();
        rightImage = new ImageIcon(getClass().getResource("/imagenes/raq_r.png")).getImage();
    }

    public int getCoordX() {
        return coordX;
    }

    public void setCoordX(int coordX) {
        this.coordX = coordX;
    }

    public int getCoordY() {
        return coordY;
    }

    public void setCoordY(int coordY) {
        this.coordY = coordY;
    }

    public void moverDcha() {
        this.coordX += DESPL;
    }

    public void moverIzda() {
        this.coordX -= DESPL;
    }

    public double[] calcularCentroRaqueta() {
        double centroX = coordX + (RACKET_W / 2);
        double centroY = coordY + (RACKET_H / 2);
        return new double[]{centroX, centroY};
    }

    public void ampliar() {
        RACKET_W += 20;
        if (RACKET_W >= 200) {
            RACKET_W = 200;
        }
    }

    public void reduir() {
        RACKET_W -= 20;
        if (RACKET_W <= 14) {
            RACKET_W = 14;
        }
    }

    public void paint(Graphics gr) {
        int sideWidth = RACKET_W - leftImage.getWidth(null) - rightImage.getWidth(null);

        gr.drawImage(leftImage, coordX, coordY, null);
        for (int x = 0; x < sideWidth; x++) {
            gr.drawImage(centerImage, coordX + leftImage.getWidth(null) + x, coordY, null);
        }
        gr.drawImage(rightImage, coordX + RACKET_W - rightImage.getWidth(null), coordY, null);
    }
}


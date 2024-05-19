package bloockbreaker;

import modelos.ModeloAjustes;

import javax.imageio.ImageIO;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;

import static assets.constantes.RED;

public class Pelota {

    /**
     * La anchura de la pelota
     */
    public static int ANCHO_PELOTA = 15;

    /**
     * La altura de la pelota
     */
    public static int ALTO_PELOTA = 15;

    //--------------- Atributos ---------------
    private final ModeloAjustes modeloAjustes;
    /**
     * Coordenada X de la pelota
     */
    private double bx;
    /**
     * Coordenada Y de la pelota
     */
    private double by;
    /**
     * Incremento en X de la pelota, tras cada cambio de posición
     */
    private double bdx;
    /**
     * Incremento en Y de la pelota, tras cada cambio de posición
     */
    private double bdy;
    private boolean baixant = false;
    private Image fondo = null;
    private double defaultBdx = 2;
    // Declaración de clips de sonido
    private Clip bounceSound;

    public Pelota(double posX, double posY, int anchoVentana, int altoVentana, ModeloAjustes modeloAjustes) {
        Pelota.ANCHO_PELOTA = 10 + anchoVentana * 5 / 300;
        Pelota.ALTO_PELOTA = Pelota.ANCHO_PELOTA;
        this.bx = posX;
        this.by = posY;
        this.bdx = 0;
        this.bdy = 0;
        this.modeloAjustes = modeloAjustes;
        try {
            InputStream imgStream = getClass().getResourceAsStream("/assets/imagenes/bola_trans.png");
            BufferedImage img = ImageIO.read(imgStream);
            if (img != null) {
                Image dimg = img.getScaledInstance(ANCHO_PELOTA, ALTO_PELOTA, Image.SCALE_SMOOTH);
                this.fondo = dimg;
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Inicializar el sonido de rebote
        try {
            AudioInputStream bounceInputStream = AudioSystem.getAudioInputStream(
                    getClass().getResourceAsStream("../assets/sonidos/weakball2.wav"));
            bounceSound = AudioSystem.getClip();
            bounceSound.open(bounceInputStream);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    // Método para reproducir el sonido de rebote
    private void playBounceSound() {
        if (bounceSound != null) {
            bounceSound.setFramePosition(0); // Reiniciar el sonido para que se pueda reproducir nuevamente
            bounceSound.start(); // Reproducir el sonido
        }
    }

    public double getCoordX() {
        return this.bx;
    }

    public void setCoordX(double posX) {
        this.bx = posX;
    }

    public double getCoordY() {
        return this.by;
    }

    public double getMovX() {
        return this.bdx;
    }

    public void setMovX(double movX) {
        this.bdx = movX;
    }

    public double getMovY() {
        return this.bdy;
    }

    public void setMovY(double movY) {
        this.bdy = movY;
    }

    public boolean isDown() {
        return this.baixant;
    }

    public void setDown(boolean down) {
        this.baixant = down;
    }

    public void acelera() {
        this.setMovX(this.getMovX() * 1.5);
        this.setMovY(this.getMovY() * 1.5);
        this.defaultBdx = defaultBdx * 1.5;
    }

    public void frena() {
        if (this.getMovY() > 1) {
            this.setMovX(this.getMovX() / 1.5);
            this.setMovY(this.getMovY() / 1.5);
            this.defaultBdx = defaultBdx / 1.5;
        }
    }

    public void move(int width, int height) throws IOException {
        this.bx += this.bdx;
        this.by += this.bdy;
        if ((this.bx + ANCHO_PELOTA > width && this.bdx > 0) || (this.bx < 0 && this.bdx < 0)) {
            this.bdx = -this.bdx;
        }
        if (this.by + ALTO_PELOTA >= height || this.by <= 30) {
            this.bdy = -this.bdy;
        }
        if (this.by <= 30) {
            this.setDown(true);
        }
    }

    public void paint(Graphics gr) {
        gr.setColor(FiltroModoDaltonico.aplicarModoDaltonico(RED, modeloAjustes.getModoDaltonico()));
        gr.fillOval((int) this.getCoordX(), (int) this.getCoordY(), ANCHO_PELOTA - 1, ALTO_PELOTA - 1);
        gr.drawImage(fondo, (int) this.getCoordX(), (int) this.getCoordY(), null);
    }

    public boolean rebota(int posX, int posY, int width, int height, Ladrillo ladrillo) {
        if (ladrillo == null) {
            ajustarMovimientoRaqueta(posX, width);
            invertirMovimientoY();
            playBounceSound();
            return true;
        } else {
            return manejarReboteConLadrillo(posX, posY, ladrillo);
        }
    }

    private void ajustarMovimientoRaqueta(int posX, int width) {
        double pelotaCentroX = this.getCoordX() + Pelota.ANCHO_PELOTA / 2;

        if (dentroDeRango(pelotaCentroX, posX + 2 * width / 5, posX + 3 * width / 5)) {
            ajustarMovX(defaultBdx / 4);
        } else if (dentroDeRango(pelotaCentroX, posX + width / 5, posX + 2 * width / 5)) {
            this.setMovX(-defaultBdx);
        } else if (dentroDeRango(pelotaCentroX, posX + 3 * width / 5, posX + 4 * width / 5)) {
            this.setMovX(defaultBdx);
        } else if (dentroDeRango(pelotaCentroX, posX, posX + width / 5)) {
            this.setMovX(-defaultBdx * 1.5);
        } else if (dentroDeRango(pelotaCentroX, posX + 4 * width / 5, posX + width)) {
            this.setMovX(defaultBdx * 1.5);
        } else if (pelotaCentroX < posX) {
            this.setMovX(-defaultBdx * 2);
        } else {
            this.setMovX(defaultBdx * 2);
        }
    }

    private boolean dentroDeRango(double valor, int inicio, int fin) {
        return valor >= inicio && valor <= fin;
    }

    private void ajustarMovX(double factor) {
        if (this.getMovX() > 0) {
            this.setMovX(factor);
        } else {
            this.setMovX(-factor);
        }
    }

    private void invertirMovimientoY() {
        this.setMovY(-this.getMovY());
    }

    private boolean manejarReboteConLadrillo(int posX, int posY, Ladrillo ladrillo) {
        boolean rebote = colisionHorizontal(posX, ladrillo);

        if (colisionVertical(posY, ladrillo)) {
            if (rebote) {
                this.setMovX(-this.getMovX());
                reducirVidaLadrillo(ladrillo);
                playBounceSound();
                return true;
            }
        } else if (colisionCompleta(posX, posY, ladrillo)) {
            if (this.isDown()) {
                if (colisionInferior(posY, ladrillo)) {
                    this.setDown(false);
                    invertirMovimientoY();
                    reducirVidaLadrillo(ladrillo);
                    playBounceSound();
                    return true;
                }
            } else {
                if (colisionSuperior(posY, ladrillo)) {
                    this.setDown(true);
                    invertirMovimientoY();
                    reducirVidaLadrillo(ladrillo);
                    playBounceSound();
                    return true;
                }
            }
        }
        return false;
    }

    private boolean colisionHorizontal(int posX, Ladrillo ladrillo) {
        return (this.getCoordX() + Pelota.ANCHO_PELOTA > posX - 3 && this.getCoordX() + Pelota.ANCHO_PELOTA <= posX + 3 && this.getMovX() > 0) ||
                (this.getCoordX() >= posX + Ladrillo.BlqWidth - 3 && this.getCoordX() < posX + Ladrillo.BlqWidth + 3 && this.getMovX() < 0);
    }

    private boolean colisionVertical(int posY, Ladrillo ladrillo) {
        return this.getCoordY() >= posY - 3 * Pelota.ALTO_PELOTA / 4 && this.getCoordY() <= posY + Ladrillo.BlqHeight - Pelota.ALTO_PELOTA / 4;
    }

    private boolean colisionCompleta(int posX, int posY, Ladrillo ladrillo) {
        return (this.getCoordX() + Pelota.ANCHO_PELOTA >= posX && this.getCoordX() <= posX + Ladrillo.BlqWidth) &&
                ((this.getCoordY() + Pelota.ALTO_PELOTA >= posY && this.getCoordY() < posY + Ladrillo.BlqHeight) ||
                        (this.getCoordY() <= posY + Ladrillo.BlqHeight && this.getCoordY() + Pelota.ALTO_PELOTA > posY));
    }

    private boolean colisionInferior(int posY, Ladrillo ladrillo) {
        return this.getCoordY() + Pelota.ALTO_PELOTA >= posY && this.getCoordY() < posY + Ladrillo.BlqHeight;
    }

    private boolean colisionSuperior(int posY, Ladrillo ladrillo) {
        return this.getCoordY() <= posY + Ladrillo.BlqHeight && this.getCoordY() + Pelota.ALTO_PELOTA > posY;
    }

    private void reducirVidaLadrillo(Ladrillo ladrillo) {
        if (ladrillo.getLifes() > 0) {
            ladrillo.setLifes(ladrillo.getLifes() - 1);
        }
        if (ladrillo.getLifes() == 0) {
            Juego.puntuacion += ladrillo.getPoints();
        }
    }
}

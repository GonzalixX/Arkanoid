package modelos;

import javax.imageio.ImageIO;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;

public class Pelota {

    // Constants
    public static int BW = 15;
    public static final int BH = 15;
    public static final int DESPL = 5;

    // Attributes
    private double bx;
    private double by;
    private double bdx;
    private double bdy;
    private boolean baixant = false;
    private boolean isStuck = true;// para ver si la pelota está pegada a la raqueta

    private Image fondo = null;
    private double defaultBdx = 2;

    // Sound clip
    private Clip bounceSound;

    public Pelota(double posX, double posY, int ancho, int alto) {
        this.bx = posX;
        this.by = posY;
        this.bdx = 0;
        this.bdy = 0;
        loadBallImage();
        loadBounceSound();
    }

    // Load the ball image
    private void loadBallImage() {
        try (InputStream imgStream = getClass().getResourceAsStream("/imagenes/bola_trans.png")) {
            BufferedImage img = ImageIO.read(imgStream);
            if (img != null) {
                this.fondo = img.getScaledInstance(Pelota.BW, Pelota.BH, Image.SCALE_SMOOTH);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Load the bounce sound
    private void loadBounceSound() {
        try (AudioInputStream bounceInputStream = AudioSystem.getAudioInputStream(
                getClass().getResourceAsStream("../sonidos/weakball2.wav"))) {
            bounceSound = AudioSystem.getClip();
            bounceSound.open(bounceInputStream);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    // Play the bounce sound
    private void playBounceSound() {
        if (bounceSound != null) {
            bounceSound.setFramePosition(0);
            bounceSound.start();
        }
    }

    // Getters and Setters
    public double getCoordX() {
        return bx;
    }

    public void setCoordX(double posX) {
        bx = posX;
    }

    public double getCoordY() {
        return by;
    }

    public double getMovX() {
        return bdx;
    }

    public void setMovX(double movX) {
        bdx = movX;
    }

    public double getMovY() {
        return bdy;
    }

    public void setMovY(double movY) {
        bdy = movY;
    }

    public boolean isDown() {
        return baixant;
    }

    public void setDown(boolean down) {
        baixant = down;
    }

    public boolean isStuck() {
        return isStuck;
    }

    // Movement methods
    public void moverDcha() {
        bx += DESPL;
    }

    public void moverIzda() {
        bx -= DESPL;
    }

    public void acelera() {
        setMovX(getMovX() * 1.5);
        setMovY(getMovY() * 1.5);
        defaultBdx *= 1.5;
    }

    public void frena() {
        if (getMovY() > 1) {
            setMovX(getMovX() / 1.5);
            setMovY(getMovY() / 1.5);
            defaultBdx /= 1.5;
        }
    }

    // Calculate the center of the ball
    public double[] calcularCentroPelota() {
        double centroX = bx + (BW / 2);
        double centroY = by + (BH / 2);
        return new double[]{centroX, centroY};
    }

    // Move the ball
    public void move(int width, int height) {
        bx += bdx;
        by += bdy;
        if ((bx + BW > width && bdx > 0) || (bx < 0 && bdx < 0)) {
            bdx = -bdx;
        }
        if (by + BH >= height || by <= 30) {
            bdy = -bdy;
        }
        if (by <= 30) {
            setDown(true);
        }
    }

    // Paint the ball
    public void paint(Graphics gr) {
        gr.setColor(Color.red);
        gr.fillOval((int) bx, (int) by, BW - 1, BH - 1);
        gr.drawImage(fondo, (int) bx, (int) by, null);
    }

    // Handle bounce
    public boolean rebota(int posX, int posY, int width, int height, modelos.Ladrillo ladrillo) {
        if (ladrillo == null) {
            handleRaquetaCollision(posX, width);
            setMovY(-getMovY());
            playBounceSound();
            return true;
        } else {
            return handleLadrilloBounce(posX, posY, width, height, ladrillo);
        }
    }

    private void handleRaquetaCollision(int posX, int width) {
        if ((getCoordX() + BW / 2 >= posX + 2 * width / 5) && (getCoordX() + BW / 2 <= posX + 3 * width / 5)) {
            setMovX(getMovX() > 0 ? defaultBdx / 4 : -defaultBdx / 4);
        } else if ((getCoordX() + BW / 2 >= posX + width / 5) && (getCoordX() + BW / 2 < posX + 2 * width / 5)) {
            setMovX(-defaultBdx);
        } else if ((getCoordX() + BW / 2 > posX + 3 * width / 5) && (getCoordX() + BW / 2 <= posX + 4 * width / 5)) {
            setMovX(defaultBdx);
        } else if ((getCoordX() + BW / 2 >= posX) && (getCoordX() + BW / 2 < posX + width / 5)) {
            setMovX(-defaultBdx * 1.5);
        } else if ((getCoordX() + BW / 2 > posX + 4 * width / 5) && (getCoordX() + BW / 2 <= posX + width)) {
            setMovX(defaultBdx * 1.5);
        } else if (getCoordX() + BW / 2 < posX) {
            setMovX(-defaultBdx * 2);
        } else {
            setMovX(defaultBdx * 2);
        }
    }

    private boolean handleLadrilloBounce(int posX, int posY, int width, int height, modelos.Ladrillo ladrillo) {
        boolean rebote = false;
        if ((getCoordX() + BW > posX - 3) && (getCoordX() + BW <= posX + 3) && (getMovX() > 0)) {
            rebote = true;
        } else if ((getCoordX() >= posX + modelos.Ladrillo.BlqWidth - 3) &&
                (getCoordX() < posX + modelos.Ladrillo.BlqWidth + 3) && (getMovX() < 0)) {
            rebote = true;
        }
        if ((getCoordY() >= posY - 3 * BH / 4) && (getCoordY() <= posY + modelos.Ladrillo.BlqHeight - BH / 4)) {
            if (rebote) {
                setMovX(-getMovX());
                ladrilloDamage(ladrillo);
                playBounceSound();
                return true;
            }
        } else if (((getCoordX() + BW) >= posX) && (getCoordX() <= posX + modelos.Ladrillo.BlqWidth)) {
            if (isDown()) {
                if (((getCoordY() + BH) >= posY) && (getCoordY() < (posY + modelos.Ladrillo.BlqHeight))) {
                    setDown(false);
                    setMovY(-getMovY());
                    ladrilloDamage(ladrillo);
                    playBounceSound();
                    return true;
                }
            } else {
                if ((getCoordY() <= (posY + modelos.Ladrillo.BlqHeight)) &&
                        ((getCoordY() + BH) > posY)) {
                    setDown(true);
                    setMovY(-getMovY());
                    ladrilloDamage(ladrillo);
                    playBounceSound();
                    return true;
                }
            }
        }
        return false;
    }

    private void ladrilloDamage(modelos.Ladrillo ladrillo) {
        if (ladrillo.getLifes() > 0) {
            ladrillo.setLifes(ladrillo.getLifes() - 1);
        }
        if (ladrillo.getLifes() == 0) {
            modelos.modeloJuego.puntuacion += ladrillo.getPoints();
        }
    }
}

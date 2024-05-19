package arkanoid;

import modelos.ModeloAjustes;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;

public class Ladrillo {
    public static int BlqWidth;

    public static int BlqHeight;

    public static int posYinicial = 50;

    public static int Immortales = 0;

    private int posX;

    private int posY;

    private int lifes;

    private int points;

    private Image fondo = null;

    private int premio = 0;

    private final ModeloAjustes modeloAjustes;


    public Ladrillo(int posX, int posY, int life, int anchoVentana, int altoVentana, ModeloAjustes modeloAjustes) {
        Ladrillo.BlqWidth = anchoVentana * 30 / 277;
        Ladrillo.BlqHeight = altoVentana * 15 / 450;
        this.setCoordX(posX);
        this.setCoordY(posY);
        this.setLifes(life);
        this.modeloAjustes = modeloAjustes;

//this.fondo = new ImageIcon(this.getClass().getResource("/assets.imagenes/ladrillo.png")).getImage();  ya no nos hace falta
        BufferedImage img = null;
        //con esto conseguiremos reescalar la imagen, se utiliza un código similar al usado en los fondos
        try {
            InputStream imgStream = getClass().getResourceAsStream("/assets/imagenes/ladrillo.png");
            img = ImageIO.read(imgStream);
        } catch (IOException e) {
            //podemos poner una excepción, da igual
        }
        if (img != null) {
            Image dimg = img.getScaledInstance(Ladrillo.BlqWidth, Ladrillo.BlqHeight, Image.SCALE_SMOOTH);
            this.fondo = dimg;
        }
        this.setPoints(life * 100);

    }

    public void setLifes(int life) {
        this.lifes = life;
    }

    public int getLifes() {
        return this.lifes;
    }

    public void setCoordX(int pos) {
        this.posX = pos;
    }

    public int getCoordX() {
        return this.posX;
    }

    public void setCoordY(int pos) {
        this.posY = pos;
    }

    public int getCoordY() {
        return this.posY;
    }

    public void setPoints(int puntos) {
        this.points = puntos;
    }

    public int getPoints() {
        return this.points;
    }

    public void setPremio(int prem) {
        this.premio = prem;
    }

    public int getPremio() {
        return this.premio;
    }

    public void paint(Graphics gr) {
        if (this.getLifes() != 0) {
            switch (this.getLifes()) {
                case -1:
                    gr.setColor(FiltroModoDaltonico.aplicarModoDaltonico(Color.BLACK, modeloAjustes.getModoDaltonico()));
                    break;
                case 1:
                    gr.setColor(FiltroModoDaltonico.aplicarModoDaltonico(Color.GREEN, modeloAjustes.getModoDaltonico()));
                    break;
                case 2:
                    gr.setColor(FiltroModoDaltonico.aplicarModoDaltonico(Color.YELLOW, modeloAjustes.getModoDaltonico()));
                    break;
                case 3:
                    gr.setColor(FiltroModoDaltonico.aplicarModoDaltonico(Color.CYAN, modeloAjustes.getModoDaltonico()));
                    break;
                case 4:
                    gr.setColor(FiltroModoDaltonico.aplicarModoDaltonico(Color.ORANGE, modeloAjustes.getModoDaltonico()));
                    break;
                case 5:
                    gr.setColor(FiltroModoDaltonico.aplicarModoDaltonico(Color.MAGENTA, modeloAjustes.getModoDaltonico()));
                    break;
                case 6:
                    gr.setColor(FiltroModoDaltonico.aplicarModoDaltonico(Color.PINK, modeloAjustes.getModoDaltonico()));
                    break;
                case 7:
                    gr.setColor(FiltroModoDaltonico.aplicarModoDaltonico(Color.WHITE, modeloAjustes.getModoDaltonico()));
                    break;
                case 8:
                    gr.setColor(FiltroModoDaltonico.aplicarModoDaltonico(Color.RED, modeloAjustes.getModoDaltonico()));
                    break;
                default:
                    break;
            }
            gr.fillRect(this.getCoordX(), this.getCoordY(), BlqWidth, BlqHeight);
            gr.setColor(Color.GRAY);
            gr.drawRect(this.getCoordX(), this.getCoordY(), BlqWidth, BlqHeight);
            gr.drawImage(fondo, this.getCoordX(), this.getCoordY(), null);
        }
    }

    public boolean destruido(Pelota pelota) throws IOException {
        return pelota.rebota(this.getCoordX(), this.getCoordY(), Ladrillo.BlqWidth, Ladrillo.BlqHeight, this);
    }

}
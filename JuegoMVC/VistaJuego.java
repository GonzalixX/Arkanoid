package JuegoMVC;

import javax.swing.*;
import java.awt.image.BufferedImage;

public class VistaJuego extends JFrame {// implements MouseInputListener, KeyListener {
    private final JPanel panelJuego;
    private final JPanel panelInfo;
    private final JLabel puntuacion;
    private final JLabel nivel;
    private final JLabel vidas;
    private final JLabel tiempo;
    private final BufferedImage img = null;

    public VistaJuego() {
        panelJuego = new JPanel();
        panelInfo = new JPanel();
        puntuacion = new JLabel();
        nivel = new JLabel();
        vidas = new JLabel();
        tiempo = new JLabel();
    }
}

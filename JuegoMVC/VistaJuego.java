package JuegoMVC;

import javax.swing.*;
import javax.swing.event.MouseInputListener;
import java.awt.event.KeyListener;
import java.awt.image.BufferedImage;

public class VistaJuego extends JFrame{// implements MouseInputListener, KeyListener {
    private JPanel panelJuego;
    private JPanel panelInfo;
    private JLabel puntuacion;
    private JLabel nivel;
    private JLabel vidas;
    private JLabel tiempo;
    private BufferedImage img = null;

    public VistaJuego() {
        panelJuego = new JPanel();
        panelInfo = new JPanel();
        puntuacion = new JLabel();
        nivel = new JLabel();
        vidas = new JLabel();
        tiempo = new JLabel();
    }
}

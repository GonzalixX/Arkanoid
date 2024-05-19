package vistas;

import controladores.InicioSesion;

import javax.swing.*;
import java.awt.*;
import java.util.Observable;
import java.util.Observer;

import static assets.constantes.*;

public class VistaIniciarSesion extends JPanel implements Observer {

    private final InicioSesion controlador;
    private JLabel imagen, back;
    private final Font letra = new Font("Tahoma", Font.BOLD, 16);


    public VistaIniciarSesion(InicioSesion controlador) {

        setLayout(null);
        this.controlador = controlador;

        setSize(ANCHO, ALTO);
        setVisible(true);
        setImages();

    }

    @Override
    public void update(Observable o, Object arg) {
    }

    /**
     * Método que añade las imágenes a la vista
     */
    public void setImages() {
        imagen = new JLabel(new ImageIcon(getClass().getResource("../assets/imagenes/bloockcrusher_sinFondo.png")));
        imagen.setBounds(x_EMPIEZA_IMAGEN, y_EMPIEZA_IMAGEN, ANCHO_LOGO, ALTO_LOGO);
        back = new JLabel(new ImageIcon(getClass().getResource("../assets/imagenes/fondo_login2.jpg")));
        back.setBounds(0, 0, ANCHO, ALTO);
        back.add(imagen);
        add(back);
    }
    /**
     * Método que devuelve la fuente de la letra
     */
    public Font getLetra() {
        return letra;
    }
}

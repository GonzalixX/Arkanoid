package vistas;

import controladores.MenuBienvenida;
import modelos.ModeloAjustes;

import javax.swing.*;

import static assets.constantes.*;

public class VistaInicio extends JPanel {

    private final MenuBienvenida controlador;
    private JLabel imagen;

    public VistaInicio(MenuBienvenida controlador, ModeloAjustes modeloAjustes) {

        setLayout(null);
        this.controlador = controlador;

        setSize(ANCHO, ALTO);
        setVisible(true);

        setImages();

    }

    /**
     * Método que añade las imágenes a la vista
     */
    public void setImages() {
        imagen = new JLabel(new ImageIcon(getClass().getResource("../assets/imagenes/bloockcrusher_sinFondo.png")));
        imagen.setBounds(x_EMPIEZA_IMAGEN, y_EMPIEZA_IMAGEN, ANCHO_LOGO, ALTO_LOGO);
        add(imagen);
    }


}

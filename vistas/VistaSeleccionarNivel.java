
package vistas;

import controladores.SeleccionarNivel;
import modelos.ModeloAjustes;

import javax.swing.*;
import java.util.Observer;

import static assets.constantes.*;

public class VistaSeleccionarNivel extends JPanel implements Observer {

    private final SeleccionarNivel controlador;
    private final ModeloAjustes modeloAjustes;
    private JLabel imagen;

    public VistaSeleccionarNivel(SeleccionarNivel controlador, ModeloAjustes modeloAjustes) {
        setLayout(null);
        this.controlador = controlador;
        this.modeloAjustes = modeloAjustes;

        setImages();

        setSize(ANCHO, ALTO);
        setVisible(true);

    }

    /**
     * Método que añade las imágenes a la vista
     */
    public void setImages() {
        imagen = new JLabel(new ImageIcon(getClass().getResource("../assets/imagenes/bloockcrusher_sinFondo.png")));
        imagen.setBounds(x_EMPIEZA_IMAGEN, y_EMPIEZA_IMAGEN, ANCHO_LOGO, ALTO_LOGO);
        add(imagen);
    }

    @Override
    public void update(java.util.Observable o, Object arg) {

    }

}

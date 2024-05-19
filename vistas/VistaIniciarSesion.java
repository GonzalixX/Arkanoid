package vistas;

import controladores.InicioSesion;
import modelos.ModeloInicio;

import javax.swing.*;
import java.awt.*;
import java.util.Observable;
import java.util.Observer;

public class VistaIniciarSesion extends JPanel implements Observer {

    private JLabel texto, imagen, back;
    private ImageIcon icon;
    private final InicioSesion controlador;
    private final ModeloInicio modeloInicio;
    private final Font letra = new Font("Tahome", Font.BOLD, 32);
    private final int i = 0;

    public VistaIniciarSesion(InicioSesion controlador, ModeloInicio modeloInicio) {

        setLayout(null);
        this.controlador = controlador;
        this.modeloInicio = modeloInicio;


        setSize(410, 675);
        setVisible(true);
        setImages();

    }

    @Override
    public void update(Observable o, Object arg) {

    }


    public void setImages() {
        imagen = new JLabel(new ImageIcon(getClass().getResource("../assets/imagenes/bloockcrusher_sinFondo.png")));
        imagen.setBounds(0, 30, 400, 246);
        back = new JLabel(new ImageIcon(getClass().getResource("../assets/imagenes/fondo_login2.jpg")));
        back.setBounds(0, 0, 410, 675);
        back.add(imagen);
        add(back);
    }


}

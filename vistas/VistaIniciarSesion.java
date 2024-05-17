package vistas;

import controladores.InicioSesion;
import modelos.ModeloInicio;

import javax.swing.*;
import java.awt.*;
import java.util.Observable;
import java.util.Observer;

public class VistaIniciarSesion extends JPanel implements Observer {

    private JLabel texto, imagen;
    private InicioSesion controlador;
    private ModeloInicio modeloInicio;
    private JTextField introNombre;
    private Graphics g;
    private Font letra = new Font("Tahome", Font.BOLD, 32);
    private int i = 0;

    public VistaIniciarSesion(InicioSesion controlador, ModeloInicio modeloInicio) {

        setLayout(null);
        this.controlador = controlador;
        this.modeloInicio = modeloInicio;

        setSize(700, 700);
        setVisible(true);

        anadirImagen();
        //aniadirIntroNombre();
        aniadirEtiquetas();

    }

    @Override
    public void update(Observable o, Object arg) {

    }

    public void anadirImagen() {
        imagen = new JLabel(new ImageIcon(getClass().getResource("../Imagenes/bloockcrusher.png")));
        imagen.setBounds(171, 350, 357, 246);
        add(imagen);

    }

    public void aniadirEtiquetas() {
        texto = new JLabel(modeloInicio.getMensajeInicio());
        texto.setBounds(210, 100, 300, 50);
        texto.setFont(letra);
        add(texto);


    }
    /*
    public void aniadirIntroNombre() {
        JPanel nombrePanel = new JPanel();
        nombrePanel.add(new JLabel("Introduce nombre de ususario:"));
        introNombre = new JTextField(20);
        nombrePanel.add(introNombre);
        nombrePanel.setBounds(171, 180, 357, 246);
        add(nombrePanel);

    }*/
}

package vistas;

import controladores.MenuAjustes;
import modelos.ModeloAjustes;

import javax.swing.*;
import java.awt.*;


public class VistaOpciones extends JPanel {
    private MenuAjustes controlador = new MenuAjustes();
    private JLabel titulo, modoDaltonico, velocidadBola;
    private ModeloAjustes modeloAjustes;



    public VistaOpciones(MenuAjustes controlador, ModeloAjustes modeloAjustes) {

        setLayout(null);

        this.controlador = controlador;
        this.modeloAjustes = modeloAjustes;

        anadirEtiquetas();

        setSize(750, 700);
        setVisible(true);


    }


    public void anadirEtiquetas() {

        titulo = new JLabel("Opciones");
        titulo.setBounds(300, 50, 200, 100);
        titulo.setFont(new Font("Tahoma", Font.BOLD, 36));
        add(titulo);

        modoDaltonico = new JLabel("Modo Daltónico");
        modoDaltonico.setBounds(55, 250, 200, 100);
        modoDaltonico.setFont(new Font("Tahoma", Font.BOLD, 16));
        add(modoDaltonico);

        velocidadBola = new JLabel("Velocidad (30 - 100)");
        velocidadBola.setBounds(55, 400, 400, 100);
        velocidadBola.setFont(new Font("Tahoma", Font.BOLD, 16));
        add(velocidadBola);
    }

}
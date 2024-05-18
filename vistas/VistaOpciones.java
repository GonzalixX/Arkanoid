package vistas;

import controladores.MenuAjustes;
import modelos.ModeloAjustes;

import javax.swing.*;
import java.awt.*;


public class VistaOpciones extends JPanel {
    private MenuAjustes controlador = new MenuAjustes();
    private JLabel titulo, modoDaltonico, dificultad;
    private final ModeloAjustes modeloAjustes;



    public VistaOpciones(MenuAjustes controlador, ModeloAjustes modeloAjustes) {

        setLayout(null);

        this.controlador = controlador;
        this.modeloAjustes = modeloAjustes;

        anadirEtiquetas();

        setSize(410, 675);
        setVisible(true);


    }


    public void anadirEtiquetas() {

        titulo = new JLabel("Opciones");
        titulo.setBounds(80, 50, 200, 100);
        titulo.setFont(new Font("Tahoma", Font.BOLD, 36));
        titulo.setForeground(Color.white);
        add(titulo);

        modoDaltonico = new JLabel("Modo Daltónico");
        modoDaltonico.setBounds(55, 250, 200, 100);
        modoDaltonico.setFont(new Font("Tahoma", Font.BOLD, 16));
        titulo.setForeground(Color.white);
        add(modoDaltonico);

        dificultad = new JLabel("Dificultad");
        dificultad.setBounds(55, 400, 400, 100);
        dificultad.setFont(new Font("Tahoma", Font.BOLD, 16));
        titulo.setForeground(Color.white);
        add(dificultad);
    }
}

package vistas;

import controladores.MenuAjustes;
import modelos.ModeloAjustes;

import javax.swing.*;
import java.awt.*;


public class VistaOpciones extends JPanel {
    private final int x_EMPIEZA_CONTENIDO = 80;
    private final ModeloAjustes modeloAjustes;
    private final ImageIcon icon1 = new ImageIcon(getClass().getResource("../assets/imagenes/ajustes.png"));
    private final Image ajustesImg = icon1.getImage();
    private final ImageIcon ajustesIcon = new ImageIcon(ajustesImg.getScaledInstance(200, 200, 100));
    private MenuAjustes controlador = new MenuAjustes();
    private JLabel titulo, modoDaltonico, dificultad, imagen;


    public VistaOpciones(MenuAjustes controlador, ModeloAjustes modeloAjustes) {

        setLayout(null);

        this.controlador = controlador;
        this.modeloAjustes = modeloAjustes;
        setImages();
        anadirEtiquetas();

        setSize(410, 675);
        setVisible(true);


    }

    public void setImages() {
        imagen = new JLabel(ajustesIcon);
        imagen.setBounds(100, 30, 200, 200);
        // back = new JLabel(new ImageIcon(getClass().getResource("../Imagenes/fondo_login2.jpg")));
        // back.setBounds(0, 0, 410, 675);
        // back.add(imagen);
        //add(back);
        add(imagen);
    }

    public void anadirEtiquetas() {

        titulo = new JLabel("Opciones");
        titulo.setBounds(x_EMPIEZA_CONTENIDO, 210, 200, 100);
        titulo.setFont(new Font("Tahoma", Font.BOLD, 36));
        titulo.setForeground(Color.yellow);
        add(titulo);

        modoDaltonico = new JLabel("Modo Daltónico");
        modoDaltonico.setBounds(x_EMPIEZA_CONTENIDO, 250, 200, 100);
        modoDaltonico.setFont(new Font("Tahoma", Font.BOLD, 16));
        modoDaltonico.setForeground(Color.white);
        add(modoDaltonico);

        dificultad = new JLabel("Dificultad");
        dificultad.setBounds(x_EMPIEZA_CONTENIDO, 400, 400, 100);
        dificultad.setFont(new Font("Tahoma", Font.BOLD, 16));
        dificultad.setForeground(Color.white);
        add(dificultad);
    }
}

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package vistas;

import controladores.MenuBienvenida;
import modelos.ModeloAjustes;

import javax.swing.*;
import java.awt.*;


/**
 * @author Celia
 */
public class VistaInicio extends JPanel {
    ImageIcon img;
    private final Font letra = new Font("Tahome", Font.BOLD, 16);
    private final MenuBienvenida controlador;
    //private ModeloAjustes modeloAjustes = new ModeloAjustes(false, 1, false, false);
    private Graphics g;
    private boolean modo;
    private final int i = 0;
    private JLabel imagen, titulo, imagen2, texto, label, back;

    public VistaInicio(MenuBienvenida controlador, ModeloAjustes modeloAjustes) {

        setLayout(null);
        this.controlador = controlador;
        //this.modeloAjustes = modeloAjustes;

        setSize(410, 675);
        setVisible(true);

        //imagen2 = new JLabel(new ImageIcon(getClass().getResource("../Imagenes/pieza.png")));

        setImages();
        aniadirEtiquetas();


        //cambiarModo();

    }

    public void setImages() {
        imagen = new JLabel(new ImageIcon(getClass().getResource("../assets/imagenes/bloockcrusher_sinFondo.png")));
        imagen.setBounds(0, 30, 400, 246);
        // back = new JLabel(new ImageIcon(getClass().getResource("../Imagenes/fondo_login2.jpg")));
        // back.setBounds(0, 0, 410, 675);
        // back.add(imagen);
        //add(back);
        add(imagen);
    }



    /*
    public void cambiarModo() {
        if (modeloAjustes.getModo()) {
            setBackground(Color.white);
        } else {
            setBackground(Color.darkGray);
        }
    }

     */

    public void aniadirEtiquetas() {
        /*texto = new JLabel(modeloAjustes.getTexto()[20]);
        texto.setFont(modeloAjustes.getLetra());
        if (!modeloAjustes.getModo()) {
            texto.setForeground(Color.white);
        } else {
            texto.setForeground(Color.black);
        }
        texto.setBounds(450, 100, 250, 320);
        add(texto);*/

        //imagen2.setBounds(500, 400, 100, 246);
        //add(imagen2);
        /*
        Runnable r = new Runnable() {
            public void run() {
                mover();
            }
        };
        new Thread(r).start();*/

    }

    /*
    @Override
    public void update(Observable o, Object arg) {

        modo = modeloAjustes.getModo();
        cambiarModo();
    }

    public void mover() {
        int i = 0;
        while (i < 4) {
            this.imagen2.setIcon(new ImageIcon(getClass().getResource("../Imagenes/pieza.png")));
            try {
                // Wait for 0.5 second.
                Thread.sleep(500);
            } catch (InterruptedException ex) {
            }
            this.imagen2.setIcon(new ImageIcon(getClass().getResource("../Imagenes/pieza2.png")));
            try {
                // Wait for 0.5 second.
                Thread.sleep(500);
            } catch (InterruptedException ex) {
            }
            i++;
        }
        this.imagen2.setIcon(new ImageIcon(getClass().getResource("../Imagenes/pieza2.png")));

    }

     */


}

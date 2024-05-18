/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package vistas;

import controladores.SeleccionarNivel;
import modelos.ModeloAjustes;

import javax.swing.*;
import java.awt.*;
import java.util.Observer;

/**
 * @author Celia
 */
public class VistaSeleccionarNivel extends JPanel implements Observer {
    private JLabel imagen;
    // private final JLabel imagen2;
    private JLabel texto;
    private JLabel label;
    private final Font letra = new Font("Tahome", Font.BOLD, 16);
    private final SeleccionarNivel controlador;
    private final ModeloAjustes modeloAjustes;

    public VistaSeleccionarNivel(SeleccionarNivel controlador, ModeloAjustes modeloAjustes) {
        setLayout(null);
        this.controlador = controlador;
        this.modeloAjustes = modeloAjustes;

        // imagen2 = new JLabel(new ImageIcon(getClass().getResource("../Imagenes/pieza.png")));

        setImages();
        //aniadirEtiquetas();

        //cambiarModo();

        setSize(410, 675);
        setVisible(true);

    }

    public void setImages() {
        imagen = new JLabel(new ImageIcon(getClass().getResource("../Imagenes/bloockcrusher_sinFondo.png")));
        imagen.setBounds(0, 30, 400, 246);
        // back = new JLabel(new ImageIcon(getClass().getResource("../Imagenes/fondo_login2.jpg")));
        // back.setBounds(0, 0, 410, 675);
        // back.add(imagen);
        //add(back);
        add(imagen);
    }

//    public void aniadirEtiquetas() {
//        texto = new JLabel("OBJETOS DEL JUEGO");
//        /*
//        texto.setFont(modeloAjustes.getLetra());
//        if (!modeloAjustes.getModo()) {
//            texto.setForeground(Color.white);
//        } else {
//            texto.setForeground(Color.black);
//        }
//
//         */
//
//        texto.setBounds(450, 100, 250, 320);
//        add(texto);
//
//        imagen2.setBounds(500, 400, 100, 246);
//        add(imagen2);
//        Runnable r = new Runnable() {
//            public void run() {
//                mover();
//            }
//        };
//        new Thread(r).start();
//
//    }

    /*
    public void cambiarModo() {
        if (modeloAjustes.getModo()) {
            setBackground(Color.white);
        } else {
            setBackground(Color.darkGray);
        }
    }
     */

    @Override
    public void update(java.util.Observable o, Object arg) {

    }

//    public void mover() {
//        int i = 0;
//        while (i < 4) {
//            this.imagen2.setIcon(new ImageIcon(getClass().getResource("../Imagenes/pieza.png")));
//            try {
//                // Wait for 0.5 second.
//                Thread.sleep(500);
//            } catch (InterruptedException ex) {
//            }
//            this.imagen2.setIcon(new ImageIcon(getClass().getResource("../Imagenes/pieza2.png")));
//            try {
//                // Wait for 0.5 second.
//                Thread.sleep(500);
//            } catch (InterruptedException ex) {
//            }
//            i++;
//        }
//        this.imagen2.setIcon(new ImageIcon(getClass().getResource("../Imagenes/pieza2.png")));
//
//    }

}

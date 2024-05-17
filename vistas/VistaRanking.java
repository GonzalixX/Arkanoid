package vistas;

import arkanoid.Usuario;
import controladores.MenuJugar;
import controladores.Ranking;
import modelos.ModeloAjustes;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Observer;

/**
 * @author Celia
 */
public class VistaRanking extends JPanel implements Observer {

    private JLabel imagen, imagen2, texto;
    private Font letra = new Font("Tahome", Font.BOLD, 16);
    private Font letra2 = new Font("Tahome", Font.BOLD, 32);
    private Ranking controlador;
    private ModeloAjustes modeloAjustes;
    private ArrayList<Usuario> usuarios;



    public VistaRanking(Ranking controlador, ModeloAjustes modeloAjustes, ArrayList<Usuario> usuarios) {
        setLayout(null);
        this.controlador = controlador;
        this.modeloAjustes = modeloAjustes;
        this.usuarios = usuarios;

        imagen2 = new JLabel(new ImageIcon(getClass().getResource("../Imagenes/pieza.png")));


        anadirImagen();
        aniadirEtiquetas();

        cambiarModo();


        setSize(700, 740);
        setVisible(true);

    }

    public void anadirImagen() {
        imagen = new JLabel(new ImageIcon(getClass().getResource("../Imagenes/Arkanoid.png")));
        imagen.setBounds(171, 60, 357, 246);
        add(imagen);

    }

    public void aniadirEtiquetas() {

        JLabel tituloRanking = new JLabel("RANKING");
        tituloRanking.setFont(letra2);
        tituloRanking.setBounds(270,320,250,40);
        add(tituloRanking);

        ordenarPorPuntos(usuarios);

        // Tomar solo los primeros 10 usuarios (top 10)
        ArrayList<Usuario> top10 = new ArrayList<>(usuarios.subList(0, Math.min(usuarios.size(), 10)));

        // Iterar sobre los usuarios y crear un JLabel para cada uno
        int i =0;
        for (Usuario user : usuarios) {
            JLabel nombreLabel = new JLabel("Nombre: " + user.getNombre() + " Puntuación: " + user.getPuntuacion());
            //JLabel edadLabel = new JLabel("Edad: " + user.getPuntuacion());

            // Agregar los JLabels al JPanel
            nombreLabel.setBounds(250,(360 +(i*30)),250,30);
            add(nombreLabel);
            i++;
        }

        /*
        texto = new JLabel(modeloAjustes.getTexto()[22]);
        texto.setFont(modeloAjustes.getLetra());
        if (!modeloAjustes.getModo()) {
            texto.setForeground(Color.white);
        } else {
            texto.setForeground(Color.black);
        }

        texto.setBounds(250, 300, 250, 320);
        texto.setBackground(Color.red);
        add(texto);

        imagen2.setBounds(500, 430, 100, 246);
        add(imagen2);
        Runnable r = new Runnable() {
            public void run() {
                mover();
            }
        };
        new Thread(r).start();*/

    }

    public void cambiarModo() {
        if (modeloAjustes.getModo()) {
            setBackground(Color.white);
        } else {
            setBackground(Color.darkGray);
        }
    }

    @Override
    public void update(java.util.Observable o, Object arg) {

    }

    // Método para ordenar los usuarios por edad de mayor a menor
    private static void ordenarPorPuntos(ArrayList<Usuario> usuarios) {
        usuarios.sort(new Comparator<Usuario>() {
            @Override
            public int compare(Usuario usuario1, Usuario usuario2) {
                return Integer.compare(usuario2.getPuntuacion(), usuario1.getPuntuacion());
            }
        });
    }

    public void mover() {
        int i = 0;
        while (i < 6) {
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
}




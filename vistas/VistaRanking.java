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

public class VistaRanking extends JPanel implements Observer {
    private Font letra2 = new Font("Arial", Font.BOLD, 32);
    private Font letra = new Font("Arial", Font.BOLD, 16);

    private Ranking controlador;
    private ModeloAjustes modeloAjustes;
    private ArrayList<Usuario> usuarios;



    public VistaRanking(Ranking controlador, ModeloAjustes modeloAjustes, ArrayList<Usuario> usuarios) {
        setLayout(null);
        this.controlador = controlador;
        this.modeloAjustes = modeloAjustes;
        this.usuarios = usuarios;

        aniadirEtiquetas();

        Color DARK_BLUE = new Color(0, 0, 50);
        setBackground(DARK_BLUE);
        setSize(410, 675);
        setVisible(true);

    }

    public void aniadirEtiquetas() {

        JLabel tituloRanking = new JLabel("RANKING");
        tituloRanking.setFont(letra2);
        tituloRanking.setBounds(130,30,250,40);
        tituloRanking.setForeground(Color.yellow);
        add(tituloRanking);

        ordenarPorPuntos(usuarios);

        // Tomar solo los primeros 10 usuarios (top 10)
        ArrayList<Usuario> top10 = new ArrayList<>(usuarios.subList(0, Math.min(usuarios.size(), 10)));

        // Iterar sobre los usuarios y crear un JLabel para cada uno
        int i =0;
        for (Usuario user : top10) {
            JLabel nombreLabel = new JLabel((i+1) +". " +user.getNombre() + " : " + user.getPuntuacion() + " puntos");
            // Agregar los JLabels al JPanel
            nombreLabel.setBounds(100,(150 +(i*30)),250,30);
            nombreLabel.setFont(letra);
            nombreLabel.setForeground(Color.white);
            add(nombreLabel);
            i++;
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
}




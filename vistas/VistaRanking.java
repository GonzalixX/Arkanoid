package vistas;

import arkanoid.Usuario;
import controladores.Ranking;
import modelos.ModeloAjustes;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Observer;

public class VistaRanking extends JPanel implements Observer {
    private final Font letra2 = new Font("Arial", Font.BOLD, 32);
    private final Font letra = new Font("Arial", Font.BOLD, 16);

    private final Ranking controlador;
    private final ModeloAjustes modeloAjustes;
    private final ArrayList<Usuario> usuarios;
    private final int y_COMIENZA_CONTENIDO = 240;
    private final int x_COMIENZA_CONTENIDO = 80;
    private final ImageIcon icon1 = new ImageIcon(getClass().getResource("../assets/imagenes/trofeo.png"));
    private final Image trofeoImg = icon1.getImage();
    private final ImageIcon trofeoIcon = new ImageIcon(trofeoImg.getScaledInstance(200, 200, 100));
    private JLabel imagen;


    public VistaRanking(Ranking controlador, ModeloAjustes modeloAjustes, ArrayList<Usuario> usuarios) {
        setLayout(null);
        this.controlador = controlador;
        this.modeloAjustes = modeloAjustes;
        this.usuarios = usuarios;

        setImages();
        aniadirEtiquetas();

        Color DARK_BLUE = new Color(0, 0, 50);
        setBackground(DARK_BLUE);
        setSize(410, 675);
        setVisible(true);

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

    public void setImages() {
        imagen = new JLabel(trofeoIcon);
        imagen.setBounds(100, 30, 200, 200);
        // back = new JLabel(new ImageIcon(getClass().getResource("../Imagenes/fondo_login2.jpg")));
        // back.setBounds(0, 0, 410, 675);
        // back.add(imagen);
        //add(back);
        add(imagen);
    }

    public void aniadirEtiquetas() {

        JLabel tituloRanking = new JLabel("RANKING");
        tituloRanking.setFont(letra2);
        tituloRanking.setBounds(x_COMIENZA_CONTENIDO, y_COMIENZA_CONTENIDO, 250, 40);
        tituloRanking.setForeground(Color.yellow);
        add(tituloRanking);

        ordenarPorPuntos(usuarios);

        // Tomar solo los primeros 10 usuarios (top 10)
        ArrayList<Usuario> top10 = new ArrayList<>(usuarios.subList(0, Math.min(usuarios.size(), 10)));

        // Iterar sobre los usuarios y crear un JLabel para cada uno
        int i = 0;
        for (Usuario user : top10) {
            JLabel nombreLabel = new JLabel((i + 1) + ". " + user.getNombre() + " : " + user.getPuntuacion() + " puntos");
            // Agregar los JLabels al JPanel
            nombreLabel.setBounds(x_COMIENZA_CONTENIDO, (y_COMIENZA_CONTENIDO + 40 + (i * 30)), 250, 30);
            nombreLabel.setFont(letra);
            nombreLabel.setForeground(Color.white);
            add(nombreLabel);
            i++;
        }
    }

    @Override
    public void update(java.util.Observable o, Object arg) {

    }
}




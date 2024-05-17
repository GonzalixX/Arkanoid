package controladores;

import arkanoid.Juego;
import arkanoid.Usuario;
import modelos.ModeloAjustes;
import vistas.VistaMenuJugar;
import vistas.VistaRanking;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

/**
 * @author Celia
 */
public class Ranking extends JFrame implements ActionListener {
    private VistaRanking vista;
    private JButton jugar, juego1, juego2, atras2;
    private JMenuBar menu;
    private JMenu atras;
    private JMenuItem volver;
    private ModeloAjustes modeloAjustes;
    private ImageIcon icon13 = new ImageIcon(getClass().getResource("../Imagenes/atras.png"));
    private Image atrasImg = icon13.getImage();
    private ImageIcon atrasIcon = new ImageIcon(atrasImg.getScaledInstance(50, 50, 100));
    private Usuario usuario;
    private ArrayList<Usuario> usuarios;

    public Ranking(Usuario usuario, ArrayList<Usuario> usuarios) {
        this.usuario = usuario;
        this.usuarios = usuarios;
    }

    public void iniciarControlador(ModeloAjustes modeloAjustes) {

        setLayout(null);
        setTitle("Arkanoid");

        this.modeloAjustes = modeloAjustes;

        vista = new VistaRanking(this, modeloAjustes, usuarios);

        add(vista);

        setSize(vista.getSize());
        setResizable(false);
        setLocationRelativeTo(null);
        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == atras2) {
            MenuBienvenida bienvenida = new MenuBienvenida(usuario);
            bienvenida.iniciarControlador(modeloAjustes);
            this.dispose();
            setVisible(false);
        }

        if (e.getSource() == juego1) {
            Juego juego = new Juego(usuario, usuarios);
            juego.setModelo(modeloAjustes);
            Thread hiloJuego = new Thread(juego);
            hiloJuego.start();
        }

        if (e.getSource() == jugar) {
            try {
                SeleccionarNivel sn = new SeleccionarNivel(usuario, usuarios);
                sn.iniciarControlador(modeloAjustes);
                this.dispose();
                setVisible(false);

            } catch (Exception e1) {
                e1.printStackTrace();
            }
        }


        if (e.getSource() == volver) {
            MenuBienvenida bienvenida = new MenuBienvenida(usuario);
            bienvenida.iniciarControlador(modeloAjustes);
            this.dispose();
            setVisible(false);
        }
    }

}

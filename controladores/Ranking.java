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

public class Ranking extends JFrame implements ActionListener {
    private VistaRanking vista;
    private JButton atras;
    private JMenuBar menu;
    private JMenu atras2;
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

        inicializarBoton();
        add(vista);


        setSize(vista.getSize());
        setResizable(false);
        setLocationRelativeTo(null);
        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == atras) {
            MenuBienvenida bienvenida = new MenuBienvenida(usuario);
            bienvenida.iniciarControlador(modeloAjustes);
            this.dispose();
            setVisible(false);
        }

        if (e.getSource() == volver) {
            MenuBienvenida bienvenida = new MenuBienvenida(usuario);
            bienvenida.iniciarControlador(modeloAjustes);
            this.dispose();
            setVisible(false);
        }
    }

    public void inicializarBoton(){
        atras = new JButton("VOLVER");
        atras.setBounds(115, 600, 170, 30);
        //opciones.setFont(modeloAjustes.getLetra());
        atras.setForeground(Color.white);
        atras.setBackground(Color.red);
        atras.addActionListener(this);
        atras.setBorder(BorderFactory.createLineBorder(Color.white));
        atras.setCursor(new Cursor(Cursor.HAND_CURSOR));
        vista.add(atras);
    }

}

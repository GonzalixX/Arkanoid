package controladores;

import bloockbreaker.Usuario;
import modelos.ModeloAjustes;
import vistas.VistaRanking;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import static assets.constantes.*;

public class Ranking extends JFrame implements ActionListener {

    private final Usuario usuario;
    private final ArrayList<Usuario> usuarios;
    private VistaRanking vista;
    private JButton atras;
    private ModeloAjustes modeloAjustes;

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
    }

    public void inicializarBoton() {
        atras = new JButton("MENÚ PRINCIPAL");
        atras.setBounds(x_BOTON_SALIR, y_BOTON_SALIR, ANCHO_BOTON_SALIR, ALTO_BOTON_GRANDE);
        atras.setForeground(WHITE);
        atras.setBackground(RED);
        atras.addActionListener(this);
        atras.setBorder(BorderFactory.createLineBorder(WHITE));
        atras.setCursor(new Cursor(Cursor.HAND_CURSOR));
        vista.add(atras);
    }

}

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controladores;

import arkanoid.Juego;
import arkanoid.Usuario;
import modelos.ModeloAjustes;
import vistas.VistaSeleccionarNivel;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

/**
 * @author Celia
 */
public class SeleccionarNivel extends JFrame implements ActionListener {

    private static final int x_COMIENZA_PRIMERA_COLUMNA = 80;
    private static final int x_COMIENZA_SEGUNDA_COLUMNA = 175;
    private static final int x_COMIENZA_TERCERA_COLUMNA = 270;

    private static final int y_COMIENZA_PRIMERA_FILA = 300;
    private static final int y_COMIENZA_SEGUNDA_FILA = 400;
    private static final int y_COMIENZA_TERCERA_FILA = 500;

    private static final int NUMERO_NIVELES = 9;

    private VistaSeleccionarNivel vista;
    private boolean controlSonido;
    private final ImageIcon icon = new ImageIcon(getClass().getResource("../Imagenes/candado.png"));
    private JMenuBar menu;
    private JMenu atras;
    private final Image lockImg = icon.getImage();
    private final ImageIcon lockIcon = new ImageIcon(lockImg.getScaledInstance(20, 20, 100));
    private final ImageIcon icon13 = new ImageIcon(getClass().getResource("../Imagenes/atras.png"));
    private final Image atrasImg = icon13.getImage();
    private final ImageIcon atrasIcon = new ImageIcon(atrasImg.getScaledInstance(50, 50, 100));
    private final Usuario usuario;
    private final ArrayList<Usuario> usuarios;
    private JButton n1, n2, n3, n4, n5, n6, n7, n8, n9, volver;
    private JPanel contenedor;
    // private JMenuItem volver;
    private ModeloAjustes modeloAjustes;

    public SeleccionarNivel(Usuario usuario, ArrayList<Usuario> usuarios) {
        this.usuario = usuario;
        this.usuarios = usuarios;
    }

    public void iniciarControlador(ModeloAjustes modeloAjustes) {

        setLayout(null);
        setTitle("Bloockcrusher");

        this.modeloAjustes = modeloAjustes;
        //controlSonido = modeloAjustes.getHaymusica();
        vista = new VistaSeleccionarNivel(this, modeloAjustes);

        iniciarBotones();
        loadLevels();
        add(vista);

        setSize(vista.getSize());
        setResizable(false);
        setLocationRelativeTo(null);
        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

    }

    public void iniciarBotones() {
        contenedor = new JPanel();
        contenedor.setLayout(null);
        contenedor.setBounds(0, 0, 410, 675);
        // contenedor.setOpaque(false);
        contenedor.setBackground(Color.black);
        contenedor.setVisible(true);

        volver = new JButton("VOLVER");
        volver.setBounds(115, 600, 170, 30);
        //opciones.setFont(modeloAjustes.getLetra());
        volver.setForeground(Color.white);
        volver.setBackground(Color.red);
        volver.addActionListener(this);
        volver.setBorder(BorderFactory.createLineBorder(Color.white));
        volver.setCursor(new Cursor(Cursor.HAND_CURSOR));
        contenedor.add(volver);

        n1 = new JButton("1");
        n1.setBounds(x_COMIENZA_PRIMERA_COLUMNA, y_COMIENZA_PRIMERA_FILA, 50, 50);
        //n1.setFont(modeloAjustes.getLetra());
        n1.setForeground(Color.white);
        n1.setBackground(Color.decode("#04398f"));
        n1.addActionListener(this);
        n1.setBorder(BorderFactory.createLineBorder(Color.black));
        n1.setCursor(new Cursor(Cursor.HAND_CURSOR));
        vista.add(n1);

        if (usuario.niveles[1]) {
            n2 = new JButton("2");
        } else {
            n2 = new JButton(lockIcon);
        }
        n2.setEnabled(usuario.niveles[1]);
        n2.setBounds(x_COMIENZA_SEGUNDA_COLUMNA, y_COMIENZA_PRIMERA_FILA, 50, 50);
        //n2.setFont(modeloAjustes.getLetra());
        n2.setForeground(Color.white);
        n2.setBackground(Color.decode("#04398f"));
        n2.addActionListener(this);
        n2.setBorder(BorderFactory.createLineBorder(Color.black));
        n2.setCursor(new Cursor(Cursor.HAND_CURSOR));
        vista.add(n2);

        if (usuario.niveles[2]) {
            n3 = new JButton("3");
        } else {
            n3 = new JButton(lockIcon);
        }
        n3.setEnabled(usuario.niveles[2]);
        n3.setBounds(x_COMIENZA_TERCERA_COLUMNA, y_COMIENZA_PRIMERA_FILA, 50, 50);
        //n3.setFont(modeloAjustes.getLetra());
        n3.setForeground(Color.white);
        n3.setBackground(Color.decode("#04398f"));
        n3.addActionListener(this);
        n3.setBorder(BorderFactory.createLineBorder(Color.black));
        n3.setCursor(new Cursor(Cursor.HAND_CURSOR));
        vista.add(n3);

        if (usuario.niveles[3]) {
            n4 = new JButton("4");
        } else {
            n4 = new JButton(lockIcon);
        }
        n4.setEnabled(usuario.niveles[3]);
        n4.setBounds(x_COMIENZA_PRIMERA_COLUMNA, y_COMIENZA_SEGUNDA_FILA, 50, 50);
        //n4.setFont(modeloAjustes.getLetra());
        n4.setForeground(Color.white);
        n4.setBackground(Color.decode("#04398f"));
        n4.addActionListener(this);
        n4.setBorder(BorderFactory.createLineBorder(Color.black));
        n4.setCursor(new Cursor(Cursor.HAND_CURSOR));
        vista.add(n4);

        if (usuario.niveles[4]) {
            n5 = new JButton("5");
        } else {
            n5 = new JButton(lockIcon);
        }
        n5.setEnabled(usuario.niveles[4]);
        n5.setBounds(x_COMIENZA_SEGUNDA_COLUMNA, y_COMIENZA_SEGUNDA_FILA, 50, 50);
        //n5.setFont(modeloAjustes.getLetra());
        n5.setForeground(Color.white);
        n5.setBackground(Color.decode("#04398f"));
        n5.addActionListener(this);
        n5.setBorder(BorderFactory.createLineBorder(Color.black));
        n5.setCursor(new Cursor(Cursor.HAND_CURSOR));
        vista.add(n5);

        if (usuario.niveles[5]) {
            n6 = new JButton("6");
        } else {
            n6 = new JButton(lockIcon);
        }
        n6.setEnabled(usuario.niveles[5]);
        n6.setBounds(x_COMIENZA_TERCERA_COLUMNA, y_COMIENZA_SEGUNDA_FILA, 50, 50);
        //n6.setFont(modeloAjustes.getLetra());
        n6.setForeground(Color.white);
        n6.setBackground(Color.decode("#04398f"));
        n6.addActionListener(this);
        n6.setBorder(BorderFactory.createLineBorder(Color.black));
        n6.setCursor(new Cursor(Cursor.HAND_CURSOR));
        vista.add(n6);

        if (usuario.niveles[6]) {
            n7 = new JButton("7");
        } else {
            n7 = new JButton(lockIcon);
        }
        n7.setEnabled(usuario.niveles[6]);
        n7.setBounds(x_COMIENZA_PRIMERA_COLUMNA, y_COMIENZA_TERCERA_FILA, 50, 50);
        //n7.setFont(modeloAjustes.getLetra());
        n7.setForeground(Color.white);
        n7.setBackground(Color.decode("#04398f"));
        n7.addActionListener(this);
        n7.setBorder(BorderFactory.createLineBorder(Color.black));
        n7.setCursor(new Cursor(Cursor.HAND_CURSOR));
        vista.add(n7);

        if (usuario.niveles[7]) {
            n8 = new JButton("8");
        } else {
            n8 = new JButton(lockIcon);
        }
        n8.setEnabled(usuario.niveles[7]);
        n8.setBounds(x_COMIENZA_SEGUNDA_COLUMNA, y_COMIENZA_TERCERA_FILA, 50, 50);
        //n8.setFont(modeloAjustes.getLetra());
        n8.setForeground(Color.white);
        n8.setBackground(Color.decode("#04398f"));
        n8.addActionListener(this);
        n8.setBorder(BorderFactory.createLineBorder(Color.black));
        n8.setCursor(new Cursor(Cursor.HAND_CURSOR));
        vista.add(n8);

        if (usuario.niveles[8]) {
            n9 = new JButton("9");
        } else {
            n9 = new JButton(lockIcon);
        }
        n9.setEnabled(usuario.niveles[8]);
        n9.setBounds(x_COMIENZA_TERCERA_COLUMNA, y_COMIENZA_TERCERA_FILA, 50, 50);
        //n9.setFont(modeloAjustes.getLetra());
        n9.setForeground(Color.white);
        n9.setBackground(Color.decode("#04398f"));
        n9.addActionListener(this);
        n9.setBorder(BorderFactory.createLineBorder(Color.black));
        n9.setCursor(new Cursor(Cursor.HAND_CURSOR));
        vista.add(n9);

        vista.add(contenedor);

    }

    public void loadLevels() {
        for (int i = 0; i < 9; i++) {
            int x;
            int y;
            x = calculaColumna(i);
            y = calculaFila(i);
            System.out.println(x);
            System.out.println(y);
            boolean enabled = this.usuario.niveles[i];
            if (enabled) {
                JButton button = new JButton(String.valueOf(i + 1));
                button.setBounds(x, y, 50, 50);
                button.setForeground(Color.white);
                button.setBackground(Color.decode("#04398f"));
                button.addActionListener(this);
                button.setBorder(BorderFactory.createLineBorder(Color.black));
                button.setCursor(new Cursor(Cursor.HAND_CURSOR));
                vista.add(button);
            } else {
                JButton button = new JButton(lockIcon);
                button.setBounds(x, y, 50, 50);
                button.setForeground(Color.white);
                button.setBackground(Color.decode("#04398f"));
                button.addActionListener(this);
                button.setBorder(BorderFactory.createLineBorder(Color.black));
                button.setCursor(new Cursor(Cursor.HAND_CURSOR));
                vista.add(button);
            }
        }


    }

    public int calculaColumna(int i) {
        if (i % NUMERO_NIVELES == 0) return x_COMIENZA_PRIMERA_COLUMNA;
        else if (i % NUMERO_NIVELES == 1) return x_COMIENZA_SEGUNDA_COLUMNA;
        else return x_COMIENZA_TERCERA_COLUMNA;
    }

    public int calculaFila(int i) {
        if (i % NUMERO_NIVELES == 0) return y_COMIENZA_PRIMERA_FILA;
        else if (i % NUMERO_NIVELES == 1) return y_COMIENZA_SEGUNDA_FILA;
        else return y_COMIENZA_TERCERA_FILA;
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == volver) {
            MenuJugar tutorial = new MenuJugar(usuario, usuarios);
            tutorial.iniciarControlador(modeloAjustes);
            this.dispose();
            setVisible(false);
        }


        if (e.getSource() == n1) {
            Juego juego = new Juego(usuario, usuarios);
            juego.setModelo(modeloAjustes);
            juego.setLevel(1);
            Thread hiloJuego = new Thread(juego);
            hiloJuego.start();
        }


        if (e.getSource() == n2) {
            Juego juego = new Juego(usuario, usuarios);
            juego.setModelo(modeloAjustes);
            juego.setLevel(2);
            Thread hiloJuego = new Thread(juego);
            hiloJuego.start();
        }

        if (e.getSource() == n3) {
            Juego juego = new Juego(usuario,usuarios);
            juego.setModelo(modeloAjustes);
            juego.setLevel(3);
            Thread hiloJuego = new Thread(juego);
            hiloJuego.start();
        }


        if (e.getSource() == n4) {
            Juego juego = new Juego(usuario,usuarios);
            juego.setModelo(modeloAjustes);
            juego.setLevel(4);
            Thread hiloJuego = new Thread(juego);
            hiloJuego.start();
        }

        if (e.getSource() == n5) {
            Juego juego = new Juego(usuario,usuarios);
            juego.setModelo(modeloAjustes);
            juego.setLevel(5);
            Thread hiloJuego = new Thread(juego);
            hiloJuego.start();
        }

        if (e.getSource() == n6) {
            Juego juego = new Juego(usuario,usuarios);
            juego.setModelo(modeloAjustes);
            juego.setLevel(6);
            Thread hiloJuego = new Thread(juego);
            hiloJuego.start();
        }

        if (e.getSource() == n7) {
            Juego juego = new Juego(usuario,usuarios);
            juego.setModelo(modeloAjustes);
            juego.setLevel(7);
            Thread hiloJuego = new Thread(juego);
            hiloJuego.start();
        }

        if (e.getSource() == n8) {
            Juego juego = new Juego(usuario,usuarios);
            juego.setModelo(modeloAjustes);
            juego.setLevel(8);
            Thread hiloJuego = new Thread(juego);
            hiloJuego.start();
        }

        if (e.getSource() == n9) {
            Juego juego = new Juego(usuario,usuarios);
            juego.setModelo(modeloAjustes);
            juego.setLevel(9);
            Thread hiloJuego = new Thread(juego);
            hiloJuego.start();
        }


        if (e.getSource() == volver) {
            MenuJugar jugar = new MenuJugar(usuario, usuarios);
            jugar.iniciarControlador(modeloAjustes);
            this.dispose();
            setVisible(false);
        }

    }}





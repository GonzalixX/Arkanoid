/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controladores;

import bloockbreaker.Juego;
import bloockbreaker.Usuario;
import modelos.ModeloAjustes;
import vistas.VistaSeleccionarNivel;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import static assets.constantes.*;

public class SeleccionarNivel extends JFrame implements ActionListener {

    private static final int x_COMIENZA_PRIMERA_COLUMNA = 80;
    private static final int x_COMIENZA_SEGUNDA_COLUMNA = 175;
    private static final int x_COMIENZA_TERCERA_COLUMNA = 270;

    private static final int y_COMIENZA_PRIMERA_FILA = 300;
    private static final int y_COMIENZA_SEGUNDA_FILA = 400;
    private static final int y_COMIENZA_TERCERA_FILA = 500;

    private final MenuBienvenida menuBienvenida;

    private final ImageIcon icon = new ImageIcon(getClass().getResource("../assets/imagenes/candado.png"));
    private final Image lockImg = icon.getImage();
    private final ImageIcon lockIcon = new ImageIcon(lockImg.getScaledInstance(20, 20, 100));
    private final ImageIcon icon13 = new ImageIcon(getClass().getResource("../assets/imagenes/atras.png"));
    private final Image atrasImg = icon13.getImage();
    private final ImageIcon atrasIcon = new ImageIcon(atrasImg.getScaledInstance(50, 50, 100));

    private final Usuario usuario;
    private final ArrayList<Usuario> usuarios;
    private VistaSeleccionarNivel vista;
    private JButton n1, n2, n3, n4, n5, n6, n7, n8, n9, volver;
    private JPanel contenedor;

    private ModeloAjustes modeloAjustes;

    public SeleccionarNivel(Usuario usuario, ArrayList<Usuario> usuarios, MenuBienvenida menuBienvenida) {
        this.usuario = usuario;
        this.usuarios = usuarios;
        this.menuBienvenida = menuBienvenida;

    }

    public SeleccionarNivel(Usuario usuario, ArrayList<Usuario> usuarios) {
        this.usuario = usuario;
        this.usuarios = usuarios;
        this.menuBienvenida = new MenuBienvenida(usuario);

    }

    public void iniciarControlador(ModeloAjustes modeloAjustes) {

        setLayout(null);
        setTitle(TITULO);

        this.modeloAjustes = modeloAjustes;
        vista = new VistaSeleccionarNivel(this, modeloAjustes);

        iniciarBotones();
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
        contenedor.setBounds(0, 0, ANCHO, ALTO);
        contenedor.setBackground(DARK_BLUE);
        contenedor.setVisible(true);

        volver = new JButton("VOLVER");
        volver.setBounds(x_BOTON_SALIR, y_BOTON_SALIR, ANCHO_BOTON_SALIR, ALTO_BOTON_GRANDE);
        volver.setForeground(WHITE);
        volver.setBackground(RED);
        volver.addActionListener(this);
        volver.setBorder(BorderFactory.createLineBorder(WHITE));
        volver.setCursor(new Cursor(Cursor.HAND_CURSOR));
        contenedor.add(volver);

        n1 = new JButton("1");
        n1.setBounds(x_COMIENZA_PRIMERA_COLUMNA, y_COMIENZA_PRIMERA_FILA, SIZE_BOTON_NIVEL, SIZE_BOTON_NIVEL);
        n1.setFont(new Font("Arial", Font.BOLD, 20));
        n1.setForeground(WHITE);
        n1.setBackground(BLUE_SETTINGS);
        n1.addActionListener(this);
        n1.setBorder(BorderFactory.createLineBorder(BLACK));
        n1.setCursor(new Cursor(Cursor.HAND_CURSOR));
        vista.add(n1);

        if (usuario.niveles[1]) {
            n2 = new JButton("2");
        } else {
            n2 = new JButton(lockIcon);
        }
        n2.setEnabled(usuario.niveles[1]);
        n2.setBounds(x_COMIENZA_SEGUNDA_COLUMNA, y_COMIENZA_PRIMERA_FILA, SIZE_BOTON_NIVEL, SIZE_BOTON_NIVEL);
        n2.setFont(new Font("Arial", Font.BOLD, 20));
        n2.setForeground(WHITE);
        n2.setBackground(BLUE_SETTINGS);
        n2.addActionListener(this);
        n2.setBorder(BorderFactory.createLineBorder(BLACK));
        n2.setCursor(new Cursor(Cursor.HAND_CURSOR));
        vista.add(n2);

        if (usuario.niveles[2]) {
            n3 = new JButton("3");
        } else {
            n3 = new JButton(lockIcon);
        }
        n3.setEnabled(usuario.niveles[2]);
        n3.setBounds(x_COMIENZA_TERCERA_COLUMNA, y_COMIENZA_PRIMERA_FILA, SIZE_BOTON_NIVEL, SIZE_BOTON_NIVEL);
        n3.setFont(new Font("Arial", Font.BOLD, 20));
        n3.setForeground(WHITE);
        n3.setBackground(BLUE_SETTINGS);
        n3.addActionListener(this);
        n3.setBorder(BorderFactory.createLineBorder(BLACK));
        n3.setCursor(new Cursor(Cursor.HAND_CURSOR));
        vista.add(n3);

        if (usuario.niveles[3]) {
            n4 = new JButton("4");
        } else {
            n4 = new JButton(lockIcon);
        }
        n4.setEnabled(usuario.niveles[3]);
        n4.setBounds(x_COMIENZA_PRIMERA_COLUMNA, y_COMIENZA_SEGUNDA_FILA, SIZE_BOTON_NIVEL, SIZE_BOTON_NIVEL);
        n4.setFont(new Font("Arial", Font.BOLD, 20));
        n4.setForeground(WHITE);
        n4.setBackground(BLUE_SETTINGS);
        n4.addActionListener(this);
        n4.setBorder(BorderFactory.createLineBorder(BLACK));
        n4.setCursor(new Cursor(Cursor.HAND_CURSOR));
        vista.add(n4);

        if (usuario.niveles[4]) {
            n5 = new JButton("5");
        } else {
            n5 = new JButton(lockIcon);
        }
        n5.setEnabled(usuario.niveles[4]);
        n5.setBounds(x_COMIENZA_SEGUNDA_COLUMNA, y_COMIENZA_SEGUNDA_FILA, SIZE_BOTON_NIVEL, SIZE_BOTON_NIVEL);
        n5.setFont(new Font("Arial", Font.BOLD, 20));
        n5.setForeground(WHITE);
        n5.setBackground(BLUE_SETTINGS);
        n5.addActionListener(this);
        n5.setBorder(BorderFactory.createLineBorder(BLACK));
        n5.setCursor(new Cursor(Cursor.HAND_CURSOR));
        vista.add(n5);

        if (usuario.niveles[5]) {
            n6 = new JButton("6");
        } else {
            n6 = new JButton(lockIcon);
        }
        n6.setEnabled(usuario.niveles[5]);
        n6.setBounds(x_COMIENZA_TERCERA_COLUMNA, y_COMIENZA_SEGUNDA_FILA, SIZE_BOTON_NIVEL, SIZE_BOTON_NIVEL);
        n6.setFont(new Font("Arial", Font.BOLD, 20));
        n6.setForeground(WHITE);
        n6.setBackground(BLUE_SETTINGS);
        n6.addActionListener(this);
        n6.setBorder(BorderFactory.createLineBorder(BLACK));
        n6.setCursor(new Cursor(Cursor.HAND_CURSOR));
        vista.add(n6);

        if (usuario.niveles[6]) {
            n7 = new JButton("7");
        } else {
            n7 = new JButton(lockIcon);
        }
        n7.setEnabled(usuario.niveles[6]);
        n7.setBounds(x_COMIENZA_PRIMERA_COLUMNA, y_COMIENZA_TERCERA_FILA, SIZE_BOTON_NIVEL, SIZE_BOTON_NIVEL);
        n7.setFont(new Font("Arial", Font.BOLD, 20));
        n7.setForeground(WHITE);
        n7.setBackground(BLUE_SETTINGS);
        n7.addActionListener(this);
        n7.setBorder(BorderFactory.createLineBorder(BLACK));
        n7.setCursor(new Cursor(Cursor.HAND_CURSOR));
        vista.add(n7);

        if (usuario.niveles[7]) {
            n8 = new JButton("8");
        } else {
            n8 = new JButton(lockIcon);
        }
        n8.setEnabled(usuario.niveles[7]);
        n8.setBounds(x_COMIENZA_SEGUNDA_COLUMNA, y_COMIENZA_TERCERA_FILA, SIZE_BOTON_NIVEL, SIZE_BOTON_NIVEL);
        n8.setFont(new Font("Arial", Font.BOLD, 20));
        n8.setForeground(WHITE);
        n8.setBackground(BLUE_SETTINGS);
        n8.addActionListener(this);
        n8.setBorder(BorderFactory.createLineBorder(BLACK));
        n8.setCursor(new Cursor(Cursor.HAND_CURSOR));
        vista.add(n8);

        if (usuario.niveles[8]) {
            n9 = new JButton("9");
        } else {
            n9 = new JButton(lockIcon);
        }
        n9.setEnabled(usuario.niveles[8]);
        n9.setBounds(x_COMIENZA_TERCERA_COLUMNA, y_COMIENZA_TERCERA_FILA, SIZE_BOTON_NIVEL, SIZE_BOTON_NIVEL);
        n9.setFont(new Font("Arial", Font.BOLD, 20));
        n9.setForeground(WHITE);
        n9.setBackground(BLUE_SETTINGS);
        n9.addActionListener(this);
        n9.setBorder(BorderFactory.createLineBorder(BLACK));
        n9.setCursor(new Cursor(Cursor.HAND_CURSOR));
        vista.add(n9);

        vista.add(contenedor);

    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == volver) {
            menuBienvenida.setVisible(true);
            //this.dispose();
            setVisible(false);
        }


        if (e.getSource() == n1) {
            Juego juego = new Juego(usuario, usuarios, this);
            juego.setModelo(modeloAjustes);
            juego.setLevel(1);
            Thread hiloJuego = new Thread(juego);
            hiloJuego.start();
            this.setVisible(false);
        }


        if (e.getSource() == n2) {
            Juego juego = new Juego(usuario, usuarios, this);
            juego.setModelo(modeloAjustes);
            juego.setLevel(2);
            Thread hiloJuego = new Thread(juego);
            hiloJuego.start();
        }

        if (e.getSource() == n3) {
            Juego juego = new Juego(usuario, usuarios,this);
            juego.setModelo(modeloAjustes);
            juego.setLevel(3);
            Thread hiloJuego = new Thread(juego);
            hiloJuego.start();
        }


        if (e.getSource() == n4) {
            Juego juego = new Juego(usuario, usuarios,this);
            juego.setModelo(modeloAjustes);
            juego.setLevel(4);
            Thread hiloJuego = new Thread(juego);
            hiloJuego.start();
        }

        if (e.getSource() == n5) {
            Juego juego = new Juego(usuario, usuarios,this);
            juego.setModelo(modeloAjustes);
            juego.setLevel(5);
            Thread hiloJuego = new Thread(juego);
            hiloJuego.start();
        }

        if (e.getSource() == n6) {
            Juego juego = new Juego(usuario, usuarios,this);
            juego.setModelo(modeloAjustes);
            juego.setLevel(6);
            Thread hiloJuego = new Thread(juego);
            hiloJuego.start();
        }

        if (e.getSource() == n7) {
            Juego juego = new Juego(usuario, usuarios,this);
            juego.setModelo(modeloAjustes);
            juego.setLevel(7);
            Thread hiloJuego = new Thread(juego);
            hiloJuego.start();
        }

        if (e.getSource() == n8) {
            Juego juego = new Juego(usuario, usuarios,this);
            juego.setModelo(modeloAjustes);
            juego.setLevel(8);
            Thread hiloJuego = new Thread(juego);
            hiloJuego.start();
        }

        if (e.getSource() == n9) {
            Juego juego = new Juego(usuario, usuarios,this);
            juego.setModelo(modeloAjustes);
            juego.setLevel(9);
            Thread hiloJuego = new Thread(juego);
            hiloJuego.start();
        }
    }
}





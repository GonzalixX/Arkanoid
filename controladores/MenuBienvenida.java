/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controladores;

import arkanoid.Usuario;
import modelos.ModeloAjustes;
import modelos.ModeloInicio;
import modelos.ModeloRanking;
import vistas.VistaInicio;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;
import java.util.ArrayList;

/**
 * @author Celia
 */
public class MenuBienvenida extends JFrame implements ActionListener {

    private final String nombre = "/Sonidos/mInicio.aiff";
    private VistaInicio vista;
    private ModeloAjustes modeloAjustes;
    private ModeloRanking modeloRanking;
    JLabel welcome, uName;
    private final ModeloInicio modeloInicio;
    private Usuario usuario;
    private ArrayList<Usuario> usuarios = new ArrayList<>();
    private final String archivo = "Usuarios.dat";
    private JButton jugar, tutorial, opciones, ranking, salir, cambiarUsuario;
    // crear los iconos para los botones
    private final ImageIcon icon1 = new ImageIcon(getClass().getResource("../Imagenes/trofeo.png"));
    private final Image trofeoImg = icon1.getImage();
    private final ImageIcon trofeoIcon = new ImageIcon(trofeoImg.getScaledInstance(20, 20, 100));

    private final ImageIcon icon2 = new ImageIcon(getClass().getResource("../Imagenes/ajustes.png"));
    private final Image ajustesImg = icon2.getImage();
    private final ImageIcon ajustesIcon = new ImageIcon(ajustesImg.getScaledInstance(20, 20, 100));

    private final ImageIcon icon3 = new ImageIcon(getClass().getResource("../Imagenes/powerOff.png"));
    private final Image poweroffImg = icon3.getImage();
    private final ImageIcon poweroffIcon = new ImageIcon(poweroffImg.getScaledInstance(20, 20, 100));


    public MenuBienvenida(Usuario usuario) {
        this.usuario = usuario;
        usuarios.add(usuario);
        this.modeloInicio = new ModeloInicio();
    }

    public void iniciarControlador(ModeloAjustes modeloAjustes) {

        setLayout(null);
        setTitle("Bloockcrusher");

        if (archivoNoEstaVacio(archivo)) {
            usuarios = deserializarUsuarios(archivo);
        }

        //serializarUsuarios(usuarios, archivo);

        this.modeloAjustes = modeloAjustes;

        vista = new VistaInicio(this, modeloAjustes);

        loadWelcomeMessage();
        iniciarBotones();

        add(vista);
        //modeloAjustes.addObserver(vista);


        setSize(vista.getSize());
        setResizable(false);
        setLocationRelativeTo(null);
        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

    }

    public void loadWelcomeMessage() {
        welcome = new JLabel("Bienvenido,");
        uName = new JLabel(usuario.getNombre());
        welcome.setBounds(90, 280, 240, 60);
        uName.setBounds(90, 310, 240, 60);
        welcome.setFont(new Font("Arial", Font.BOLD, 30));
        uName.setFont(new Font("Arial", Font.BOLD, 30));
        welcome.setForeground(Color.black);
        uName.setForeground(Color.black);
        vista.add(welcome);
        vista.add(uName);
    }

    public void iniciarBotones() {

        jugar = new JButton("JUGAR");
        jugar.setBounds(90, 400, 240, 120);
        //jugar.setFont(modeloAjustes.getLetra());
        jugar.setForeground(Color.black);
        jugar.setBackground(Color.decode("#87F0FF"));
        jugar.addActionListener(this);
        jugar.setBorder(BorderFactory.createLineBorder(Color.black));
        jugar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        vista.add(jugar);

        ranking = new JButton(trofeoIcon);
        ranking.setBounds(90, 600, 30, 30);
        //ranking.setFont(modeloAjustes.getLetra());

        ranking.addActionListener(this);
        ranking.setBorder(BorderFactory.createLineBorder(Color.black));
        ranking.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // quitar fondo y borde
        ranking.setBorder(BorderFactory.createEmptyBorder());
        ranking.setContentAreaFilled(false);
        vista.add(ranking);

        opciones = new JButton(ajustesIcon);
        opciones.setBounds(300, 600, 30, 30);
        //opciones.setFont(modeloAjustes.getLetra());
        opciones.addActionListener(this);
        opciones.setBorder(BorderFactory.createLineBorder(Color.black));
        opciones.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // quitar fondo y borde
        opciones.setBorder(BorderFactory.createEmptyBorder());
        opciones.setContentAreaFilled(false);
        vista.add(opciones);

        salir = new JButton("SALIR");
        salir.setBounds(125, 600, 170, 30);
        //opciones.setFont(modeloAjustes.getLetra());
        salir.setForeground(Color.white);
        salir.setBackground(Color.red);
        salir.addActionListener(this);
        salir.setBorder(BorderFactory.createLineBorder(Color.black));
        salir.setCursor(new Cursor(Cursor.HAND_CURSOR));
        vista.add(salir);

        cambiarUsuario = new JButton("CAMBIAR USUARIO");
        cambiarUsuario.setBounds(90, 565, 240, 30);
        //opciones.setFont(modeloAjustes.getLetra());
        cambiarUsuario.setForeground(Color.white);
        cambiarUsuario.setBackground(Color.orange);
        cambiarUsuario.addActionListener(this);
        cambiarUsuario.setBorder(BorderFactory.createLineBorder(Color.black));
        cambiarUsuario.setCursor(new Cursor(Cursor.HAND_CURSOR));
        vista.add(cambiarUsuario);
    }


    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == jugar) {

            //Usuario Manuel = new Usuario("Manuel");
            //Manuel.niveles= new boolean[]{true, true, false, false, false, false, false, false, false};

            //usuarios.add(Manuel);
            //serializarUsuarios(usuarios,archivo);
            buscarUsuario();
            MenuJugar menuJugar = new MenuJugar(usuario, usuarios);
            menuJugar.iniciarControlador(modeloAjustes);
            this.dispose();
            setVisible(false);
        }

        if (e.getSource() == opciones) {

            MenuAjustes opciones = new MenuAjustes();
            opciones.iniciarControlador(modeloAjustes, usuario);

            this.dispose();
            setVisible(false);
        }
        if (e.getSource() == tutorial) {
            /*
            MenuTutorial tutorial = new MenuTutorial();
            tutorial.iniciarControlador(modeloAjustes);
            this.dispose();
            setVisible(false);
            */
        }
        if (e.getSource() == ranking) {

            Ranking ranking1 = new Ranking(usuario, usuarios);
            ranking1.iniciarControlador(modeloAjustes);
            this.dispose();
            setVisible(false);
        }

        if (e.getSource() == salir) {
            System.exit(0);
        }

        if (e.getSource() == cambiarUsuario) {
            InicioSesion inicioSesion = new InicioSesion();
            inicioSesion.iniciarControlador(modeloInicio);
            this.dispose();
            setVisible(false);
        }


    }

    private void buscarUsuario(){

        boolean usuarioEncontrado = false;
        for (Usuario user : usuarios) {
            if (user.getNombre().equals(usuario.getNombre())) {
                usuario = user;
                usuarioEncontrado = true;
                break;
            }
        }
        if(!usuarioEncontrado){usuarios.add(usuario);}
    }

    private static void serializarUsuarios(ArrayList<Usuario> usuarios, String archivo) {
        try {
            if (!archivoNoEstaVacio(archivo)) {
                File file = new File(archivo);
                file.createNewFile();
            }
            FileOutputStream fos = new FileOutputStream(archivo);
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(usuarios);
            oos.close();
            fos.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Método para deserializar un archivo a un ArrayList de Usuarios
    private static ArrayList<Usuario> deserializarUsuarios(String archivo) {
        ArrayList<Usuario> usuarios = null;
        try {
            FileInputStream fis = new FileInputStream(archivo);
            ObjectInputStream ois = new ObjectInputStream(fis);
            usuarios = (ArrayList<Usuario>) ois.readObject();
            ois.close();
            fis.close();
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        return usuarios;
    }
    // Método para verificar si un archivo existe y no está vacío
    private static boolean archivoNoEstaVacio(String archivo) {
        File file = new File(archivo);
        return file.exists() && file.length() > 0;
    }

}



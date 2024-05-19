/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controladores;

import arkanoid.Usuario;
import modelos.ModeloAjustes;
import modelos.ModeloInicio;
import vistas.VistaInicio;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;
import java.util.ArrayList;

import static assets.constantes.*;

public class MenuBienvenida extends JFrame implements ActionListener {

    private final ModeloInicio modeloInicio;
    private final String archivo = "Usuarios.dat";

    private final ImageIcon icon1 = new ImageIcon(getClass().getResource("../assets/imagenes/trofeo.png"));
    private final Image trofeoImg = icon1.getImage();
    private final ImageIcon trofeoIcon = new ImageIcon(trofeoImg.getScaledInstance(20, 20, 100));
    private final ImageIcon icon2 = new ImageIcon(getClass().getResource("../assets/imagenes/ajustes.png"));
    private final Image ajustesImg = icon2.getImage();
    private final ImageIcon ajustesIcon = new ImageIcon(ajustesImg.getScaledInstance(20, 20, 100));
    JLabel welcome, uName;

    private VistaInicio vista;
    private ModeloAjustes modeloAjustes;
    private Usuario usuario;
    private ArrayList<Usuario> usuarios = new ArrayList<>();
    private JButton jugar, opciones, ranking, salir, cambiarUsuario;
    private JPanel contenedor;

    public MenuBienvenida(Usuario usuario) {
        this.usuario = usuario;
        usuarios.add(usuario);
        this.modeloInicio = new ModeloInicio();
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

    public void iniciarControlador(ModeloAjustes modeloAjustes) {

        setLayout(null);
        setTitle("Bloockcrusher");

        if (archivoNoEstaVacio(archivo)) {
            usuarios = deserializarUsuarios(archivo);
        }

        //serializarUsuarios(usuarios, archivo);

        this.modeloAjustes = modeloAjustes;

        vista = new VistaInicio(this, modeloAjustes);


        add(vista);
        //modeloAjustes.addObserver(vista);

        loadWelcomeMessage();
        iniciarBotones();


        setSize(vista.getSize());
        setResizable(false);
        setLocationRelativeTo(null);
        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

    }

    public void loadWelcomeMessage() {
        welcome = new JLabel("Bienvenido,");
        uName = new JLabel(usuario.getNombre());
        welcome.setBounds(x_EMPIEZA_CONTENIDO, 280, ANCHO_BOTON_GRANDE, ALTO_BOTON_GRANDE * 2);
        uName.setBounds(x_EMPIEZA_CONTENIDO, 310, ANCHO_BOTON_GRANDE, ALTO_BOTON_GRANDE * 2);
        welcome.setFont(new Font("Arial", Font.BOLD, 30));
        welcome.setForeground(Color.white);
        uName.setForeground(Color.yellow);
        uName.setFont(new Font("Arial", Font.BOLD, 30));
        vista.add(welcome);
        vista.add(uName);
    }

    public void iniciarBotones() {

        contenedor = new JPanel();
        contenedor.setLayout(null);
        contenedor.setBounds(0, 0, ANCHO, ALTO);
        contenedor.setBackground(DARK_BLUE);
        contenedor.setVisible(true);

        jugar = new JButton("JUGAR");
        jugar.setBounds(x_EMPIEZA_CONTENIDO, 400, ANCHO_BOTON_GRANDE, ALTO_BOTON_GRANDE * 4);
        jugar.setForeground(BLACK);
        jugar.setBackground(GREEN);
        jugar.setFont(new Font("Arial", Font.BOLD, 30));
        jugar.addActionListener(this);
        jugar.setBorder(BorderFactory.createLineBorder(WHITE));
        jugar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        contenedor.add(jugar);

        ranking = new JButton(trofeoIcon);
        ranking.setBounds(x_EMPIEZA_CONTENIDO, 600, ANCHO_ICONO_PEQUENO, ALTO_ICONO_PEQUENO);
        ranking.setBackground(PINK);
        ranking.addActionListener(this);
        ranking.setBorder(BorderFactory.createLineBorder(WHITE));
        ranking.setCursor(new Cursor(Cursor.HAND_CURSOR));
        contenedor.add(ranking);

        opciones = new JButton(ajustesIcon);
        opciones.setBounds(290, 600, ANCHO_ICONO_PEQUENO, ALTO_ICONO_PEQUENO);
        opciones.setBackground(PINK);
        opciones.addActionListener(this);
        opciones.setBorder(BorderFactory.createLineBorder(WHITE));
        opciones.setCursor(new Cursor(Cursor.HAND_CURSOR));
        contenedor.add(opciones);

        salir = new JButton("SALIR");
        salir.setBounds(x_BOTON_SALIR, y_BOTON_SALIR, ANCHO_BOTON_SALIR, ALTO_BOTON_GRANDE);
        salir.setForeground(WHITE);
        salir.setBackground(RED);
        salir.addActionListener(this);
        salir.setBorder(BorderFactory.createLineBorder(WHITE));
        salir.setCursor(new Cursor(Cursor.HAND_CURSOR));
        contenedor.add(salir);

        cambiarUsuario = new JButton("CAMBIAR USUARIO");
        cambiarUsuario.setBounds(x_EMPIEZA_CONTENIDO, 565, ANCHO_BOTON_GRANDE, ALTO_BOTON_GRANDE);
        cambiarUsuario.setForeground(BLACK);
        cambiarUsuario.setBackground(BLUE);
        cambiarUsuario.setFont(new Font("Arial", Font.BOLD, 14));
        cambiarUsuario.addActionListener(this);
        cambiarUsuario.setBorder(BorderFactory.createLineBorder(WHITE));
        cambiarUsuario.setCursor(new Cursor(Cursor.HAND_CURSOR));
        contenedor.add(cambiarUsuario);

        vista.add(contenedor);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == jugar) {
            buscarUsuario();
            MenuJugar menuJugar = new MenuJugar(usuario, usuarios, this);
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

    /**
     * Método para buscar un usuario en la lista de usuarios
     */
    private void buscarUsuario() {

        boolean usuarioEncontrado = false;
        for (Usuario user : usuarios) {
            if (user.getNombre().equals(usuario.getNombre())) {
                usuario = user;
                usuarioEncontrado = true;
                break;
            }
        }
        if (!usuarioEncontrado) {
            usuarios.add(usuario);
        }
    }

}



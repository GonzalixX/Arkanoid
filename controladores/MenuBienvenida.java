/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controladores;

import arkanoid.Usuario;
import modelos.ModeloAjustes;
import modelos.ModeloRanking;
import vistas.VistaInicio;

import javax.sound.sampled.Clip;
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

    private String nombre = "/Sonidos/mInicio.aiff";
    private VistaInicio vista;
    private ModeloAjustes modeloAjustes;
    private ModeloRanking modeloRanking;
    private JButton jugar, tutorial, opciones, ranking;
    private Usuario usuario;
    private ArrayList<Usuario> usuarios = new ArrayList<>();
    private String archivo = "Usuarios.dat";


    public MenuBienvenida(Usuario usuario) {
        this.usuario = usuario;
        usuarios.add(usuario);
    }

    public void iniciarControlador(ModeloAjustes modeloAjustes) {

        setLayout(null);
        setTitle("Bloockcrusher");

        if (!archivoNoEstaVacio(archivo)) {
            usuarios = deserializarUsuarios(archivo);
        }

        serializarUsuarios(usuarios, archivo);

        this.modeloAjustes = modeloAjustes;



        vista = new VistaInicio(this, modeloAjustes);

        iniciarBotones();

        add(vista);
        //modeloAjustes.addObserver(vista);


        setSize(vista.getSize());
        setResizable(false);
        setLocationRelativeTo(null);
        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

    }

    public void iniciarBotones() {

        jugar = new JButton("JUGAR");
        jugar.setBounds(230, 300, 240, 60);
        //jugar.setFont(modeloAjustes.getLetra());
        jugar.setForeground(Color.white);
        jugar.setBackground(Color.decode("#04398f"));
        jugar.addActionListener(this);
        jugar.setBorder(BorderFactory.createLineBorder(Color.black));
        jugar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        vista.add(jugar);

        /*
        tutorial = new JButton(modeloAjustes.getTexto()[1]);
        tutorial.setBounds(230, 400, 240, 60);
        tutorial.setFont(modeloAjustes.getLetra());
        tutorial.setForeground(Color.white);
        tutorial.setBackground(Color.decode("#04398f"));
        tutorial.addActionListener(this);
        tutorial.setBorder(BorderFactory.createLineBorder(Color.black));
        tutorial.setCursor(new Cursor(Cursor.HAND_CURSOR));
        vista.add(tutorial);
        */

        ranking = new JButton("RANKING");
        ranking.setBounds(230, 400, 240, 60);
        //ranking.setFont(modeloAjustes.getLetra());
        ranking.setForeground(Color.white);
        ranking.setBackground(Color.decode("#04398f"));
        ranking.addActionListener(this);
        ranking.setBorder(BorderFactory.createLineBorder(Color.black));
        ranking.setCursor(new Cursor(Cursor.HAND_CURSOR));
        vista.add(ranking);

        opciones = new JButton("OPCIONES");
        opciones.setBounds(230, 500, 240, 60);
        //opciones.setFont(modeloAjustes.getLetra());
        opciones.setForeground(Color.white);
        opciones.setBackground(Color.decode("#04398f"));
        opciones.addActionListener(this);
        opciones.setBorder(BorderFactory.createLineBorder(Color.black));
        opciones.setCursor(new Cursor(Cursor.HAND_CURSOR));
        vista.add(opciones);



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
            opciones.iniciarControlador(modeloAjustes);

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



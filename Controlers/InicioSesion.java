package Controlers;

import Vistas.VistaIniciarSesion;
import modelos.ModeloAjustes;
import modelos.ModeloInicio;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class InicioSesion extends JFrame implements ActionListener {

    private JButton iniciar;
    private VistaIniciarSesion vista;
    private ModeloInicio modeloInicio;



    public InicioSesion(){}


    public void iniciarControlador(ModeloInicio modeloInicio){

        setLayout(null);
        setTitle("Arkanoid");

        this.modeloInicio = modeloInicio;

        //modeloAjustes.playmusica(nombre);



        vista = new VistaIniciarSesion(this, modeloInicio);


        iniciarBoton();

        add(vista);
        modeloInicio.addObserver(vista);


        setSize(vista.getSize());
        setResizable(false);
        setLocationRelativeTo(null);
        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

    }
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == iniciar) {
            MenuBienvenida controlador = new MenuBienvenida();
            controlador.iniciarControlador(new ModeloAjustes(true, 1, false, false));
            this.dispose();
            setVisible(false);
        }
    }
    public void iniciarBoton(){
        iniciar = new JButton(modeloInicio.getTexto());
        iniciar.setBounds(230, 250, 240, 60);
        iniciar.setFont(modeloInicio.getLetra());
        iniciar.setForeground(Color.white);
        iniciar.setBackground(Color.decode("#04398f"));
        iniciar.addActionListener(this);
        iniciar.setBorder(BorderFactory.createLineBorder(Color.black));
        iniciar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        vista.add(iniciar);
    }
}

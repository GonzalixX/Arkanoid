package controladores;

import arkanoid.Usuario;
import modelos.ModeloAjustes;
import modelos.ModeloInicio;
import vistas.VistaIniciarSesion;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class InicioSesion extends JFrame implements ActionListener {

    private JButton iniciar;
    private JTextField introNombre;
    private VistaIniciarSesion vista;
    private ModeloInicio modeloInicio;
    private Usuario usuario;

    public InicioSesion() {
    }


    public void iniciarControlador(ModeloInicio modeloInicio) {

        setLayout(null);
        setTitle("Bloockcrusher");

        this.modeloInicio = modeloInicio;

        //modeloAjustes.playmusica(nombre);


        vista = new VistaIniciarSesion(this, modeloInicio);

        aniadirIntroNombre();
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
            String nombre = introNombre.getText();
            usuario = new Usuario(nombre);
            MenuBienvenida controlador = new MenuBienvenida(usuario);
            controlador.iniciarControlador(new ModeloAjustes(true, 1, false, false));
            this.dispose();
            setVisible(false);
        }
    }

    public void iniciarBoton() {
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

    public void aniadirIntroNombre() {
        JPanel nombrePanel = new JPanel();
        nombrePanel.add(new JLabel("Introduce nombre de ususario:"));
        introNombre = new JTextField(20);
        nombrePanel.add(introNombre);
        nombrePanel.setBounds(171, 180, 357, 246);
        add(nombrePanel);

    }
}

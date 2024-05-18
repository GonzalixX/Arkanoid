package controladores;

import arkanoid.Usuario;
import modelos.ModeloAjustes;
import vistas.VistaOpciones;

import javax.swing.*;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MenuAjustes extends JFrame implements ActionListener, ChangeListener {
    private Usuario usuario;
    private VistaOpciones vista;
    private JButton atras, NoDaltonico, Protanopia, Deuteranopia, Tritanopia;
    private JSlider sliderDificultad;
    private ModeloAjustes modeloAjustes;
    private final ImageIcon atrasIcon = new ImageIcon(new ImageIcon(getClass().getResource("../Imagenes/atras.png")).getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH));

    private JPanel contenedor;
    public void iniciarControlador(ModeloAjustes modeloAjustes, Usuario u) {

        setLayout(null);
        setTitle("Bloockcrusher");
        this.usuario = u;

        this.modeloAjustes = modeloAjustes;

        vista = new VistaOpciones(this, modeloAjustes);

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
        contenedor.setBounds(0, 0, 410, 675);
        // contenedor.setOpaque(false);
        contenedor.setBackground(Color.black);
        contenedor.setVisible(true);

        atras = new JButton("VOLVER");
        atras.setBounds(115, 600, 170, 30);
        //opciones.setFont(modeloAjustes.getLetra());
        atras.setForeground(Color.white);
        atras.setBackground(Color.red);
        atras.addActionListener(this);
        atras.setBorder(BorderFactory.createLineBorder(Color.white));
        atras.setCursor(new Cursor(Cursor.HAND_CURSOR));
        contenedor.add(atras);

        NoDaltonico = new JButton("No");
        NoDaltonico.setBounds(100, 335, 120, 30);
        NoDaltonico.setFont(new Font("Tahome", Font.BOLD, 12));
        NoDaltonico.setForeground(Color.white);
        NoDaltonico.setBackground(Color.decode("#04398f"));
        NoDaltonico.addActionListener(this);
        NoDaltonico.setCursor(new Cursor(Cursor.HAND_CURSOR));
        vista.add(NoDaltonico);

        Protanopia = new JButton("Protanopia");
        Protanopia.setBounds(240, 335, 120, 30);
        Protanopia.setFont(new Font("Tahome", Font.BOLD, 12));
        Protanopia.setForeground(Color.white);
        Protanopia.setBackground(Color.decode("#04398f"));
        Protanopia.addActionListener(this);
        Protanopia.setCursor(new Cursor(Cursor.HAND_CURSOR));
        vista.add(Protanopia);

        Deuteranopia = new JButton("Deuteranopia");
        Deuteranopia.setBounds(380, 335, 120, 30);
        Deuteranopia.setFont(new Font("Tahome", Font.BOLD, 12));
        Deuteranopia.setForeground(Color.white);
        Deuteranopia.setBackground(Color.decode("#04398f"));
        Deuteranopia.addActionListener(this);
        Deuteranopia.setCursor(new Cursor(Cursor.HAND_CURSOR));
        vista.add(Deuteranopia);

        Tritanopia = new JButton("Tritanopia");
        Tritanopia.setBounds(520, 335, 120, 30);
        Tritanopia.setFont(new Font("Tahome", Font.BOLD, 12));
        Tritanopia.setForeground(Color.white);
        Tritanopia.setBackground(Color.decode("#04398f"));
        Tritanopia.addActionListener(this);
        Tritanopia.setCursor(new Cursor(Cursor.HAND_CURSOR));
        vista.add(Tritanopia);

        sliderDificultad = new JSlider(JSlider.HORIZONTAL, 1, 5, modeloAjustes.getDificultad());
        sliderDificultad.setMajorTickSpacing(1);
        sliderDificultad.setPaintTicks(true);
        sliderDificultad.setSnapToTicks(true);
        sliderDificultad.setBounds(55, 475, 600, 50);
        sliderDificultad.addChangeListener(this);
        vista.add(sliderDificultad);

        vista.add(contenedor);

        switch (modeloAjustes.getModoDaltonico()) {
            case "No":
                botonGrandeNo();
                break;
            case "Protanopia":
                botonGrandeProtanopia();
                break;
            case "Deuteranopia":
                botonGrandeDeuteranopia();
                break;
            case "Tritanopia":
                botonGrandeTritanopia();
                break;
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == atras) {
            MenuBienvenida bienvenida = new MenuBienvenida(usuario);
            bienvenida.iniciarControlador(modeloAjustes);
            this.dispose();
            setVisible(false);
        }

        if (e.getSource() == NoDaltonico) {
            modeloAjustes.setModoDaltonico("No");
            botonGrandeNo();
        }

        if (e.getSource() == Protanopia) {
            modeloAjustes.setModoDaltonico("Protanopia");
            botonGrandeProtanopia();
        }

        if (e.getSource() == Deuteranopia) {
            modeloAjustes.setModoDaltonico("Deuteranopia");
            botonGrandeDeuteranopia();
        }

        if (e.getSource() == Tritanopia) {
            modeloAjustes.setModoDaltonico("Tritanopia");
            botonGrandeTritanopia();
        }
    }

    public void botonGrandeNo () {
        NoDaltonico.setFont(new Font("Tahome", Font.BOLD, 16));
        NoDaltonico.setBounds(90, 325, 140, 50);
        Protanopia.setFont(new Font("Tahome", Font.BOLD, 12));
        Protanopia.setBounds(240, 335, 120, 30);
        Deuteranopia.setFont(new Font("Tahome", Font.BOLD, 12));
        Deuteranopia.setBounds(380, 335, 120, 30);
        Tritanopia.setFont(new Font("Tahome", Font.BOLD, 12));
        Tritanopia.setBounds(520, 335, 120, 30);

    }

    public void botonGrandeProtanopia () {
        Protanopia.setFont(new Font("Tahome", Font.BOLD, 16));
        Protanopia.setBounds(230, 325, 140, 50);
        NoDaltonico.setFont(new Font("Tahome", Font.BOLD, 12));
        NoDaltonico.setBounds(100, 335, 120, 30);
        Deuteranopia.setFont(new Font("Tahome", Font.BOLD, 12));
        Deuteranopia.setBounds(380, 335, 120, 30);
        Tritanopia.setFont(new Font("Tahome", Font.BOLD, 12));
        Tritanopia.setBounds(520, 335, 120, 30);

    }

    public void botonGrandeDeuteranopia () {
        Deuteranopia.setFont(new Font("Tahome", Font.BOLD, 16));
        Deuteranopia.setBounds(370, 325, 140, 50);
        NoDaltonico.setFont(new Font("Tahome", Font.BOLD, 12));
        NoDaltonico.setBounds(100, 335, 120, 30);
        Protanopia.setFont(new Font("Tahome", Font.BOLD, 12));
        Protanopia.setBounds(240, 335, 120, 30);
        Tritanopia.setFont(new Font("Tahome", Font.BOLD, 12));
        Tritanopia.setBounds(520, 335, 120, 30);

    }

    public void botonGrandeTritanopia () {
        Tritanopia.setFont(new Font("Tahome", Font.BOLD, 16));
        Tritanopia.setBounds(510, 325, 140, 50);
        NoDaltonico.setFont(new Font("Tahome", Font.BOLD, 12));
        NoDaltonico.setBounds(100, 335, 120, 30);
        Protanopia.setFont(new Font("Tahome", Font.BOLD, 12));
        Protanopia.setBounds(240, 335, 120, 30);
        Deuteranopia.setFont(new Font("Tahome", Font.BOLD, 12));
        Deuteranopia.setBounds(380, 335, 120, 30);

    }

    @Override
    public void stateChanged(ChangeEvent e) {
        modeloAjustes.setDificultad(sliderDificultad.getValue());
    }
}
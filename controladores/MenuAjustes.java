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
    private JSlider sliderVelocidad;
    private ModeloAjustes modeloAjustes;


    private final ImageIcon icon13 = new ImageIcon(getClass().getResource("../Imagenes/atras.png"));


    private final Image atrasImg = icon13.getImage();


    private final ImageIcon atrasIcon = new ImageIcon(atrasImg.getScaledInstance(50, 50, 100));

    private String musica;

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

        atras = new JButton(atrasIcon);
        atras.setBounds(40, 60, atrasIcon.getIconWidth(), atrasIcon.getIconHeight());
        atras.setCursor(new Cursor(Cursor.HAND_CURSOR));
        atras.setBorder(BorderFactory.createEmptyBorder());
        atras.setContentAreaFilled(false);
        atras.addActionListener(this);
        vista.add(atras);

        NoDaltonico = new JButton("No");
        NoDaltonico.setBounds(90, 325, 140, 50);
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

        sliderVelocidad = new JSlider(JSlider.HORIZONTAL, 30, 100, 50);
        sliderVelocidad.setBounds(55, 475, 650, 50);
        vista.add(sliderVelocidad);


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
            NoDaltonico.setBounds(90, 325, 140, 50);
            Protanopia.setBounds(240, 335, 120, 30);
            Deuteranopia.setBounds(380, 335, 120, 30);
            Tritanopia.setBounds(520, 335, 120, 30);
        }

        if (e.getSource() == Protanopia) {
            modeloAjustes.setModoDaltonico("Protanopia");
            Protanopia.setBounds(230, 325, 140, 50);
            NoDaltonico.setBounds(100, 335, 120, 30);
            Deuteranopia.setBounds(380, 335, 120, 30);
            Tritanopia.setBounds(520, 335, 120, 30);
        }

        if (e.getSource() == Deuteranopia) {
            modeloAjustes.setModoDaltonico("Deuteranopia");
            Deuteranopia.setBounds(370, 325, 140, 50);
            NoDaltonico.setBounds(100, 335, 120, 30);
            Protanopia.setBounds(240, 335, 120, 30);
            Tritanopia.setBounds(520, 335, 120, 30);
        }

        if (e.getSource() == Tritanopia) {
            modeloAjustes.setModoDaltonico("Tritanopia");
            Tritanopia.setBounds(510, 325, 140, 50);
            NoDaltonico.setBounds(100, 335, 120, 30);
            Protanopia.setBounds(240, 335, 120, 30);
            Deuteranopia.setBounds(380, 335, 120, 30);
        }
    }

    @Override
    public void stateChanged(ChangeEvent e) {
        modeloAjustes.setVelocidad(sliderVelocidad.getValue());
    }
}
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

    private final Color DARK_BLUE = new Color(0, 0, 50);
    private final int x_EMPIEZA_CONTENIDO = 80;
    private final int x_EMPIEZA_SEGUNDA_COLUMNA = 210;
    private final int longitud_BOTON = 110;
    private Usuario usuario;
    private VistaOpciones vista;
    private final ImageIcon icon1 = new ImageIcon(getClass().getResource("../Imagenes/save.png"));
    private JSlider sliderDificultad;
    private ModeloAjustes modeloAjustes;
    //private final ImageIcon atrasIcon = new ImageIcon(new ImageIcon(getClass().getResource("../Imagenes/atras.png")).getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH));
    private final Image saveImg = icon1.getImage();
    private final ImageIcon saveIcon = new ImageIcon(saveImg.getScaledInstance(20, 20, 100));
    private JButton atras, NoDaltonico, Protanopia, Deuteranopia, Tritanopia, guardar;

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
        contenedor.setBackground(DARK_BLUE);

        atras = new JButton("MENÚ PRINCIPAL");
        atras.setBounds(115, 600, 170, 30);
        //opciones.setFont(modeloAjustes.getLetra());
        atras.setForeground(Color.white);
        atras.setBackground(Color.red);
        atras.addActionListener(this);
        atras.setBorder(BorderFactory.createLineBorder(Color.white));
        atras.setCursor(new Cursor(Cursor.HAND_CURSOR));
        contenedor.add(atras);

        NoDaltonico = new JButton("No");
        NoDaltonico.setBounds(x_EMPIEZA_CONTENIDO, 315, longitud_BOTON, 30);
        NoDaltonico.setFont(new Font("Tahome", Font.BOLD, 12));
        NoDaltonico.setForeground(Color.white);
        NoDaltonico.setBackground(Color.decode("#04398f"));
        NoDaltonico.addActionListener(this);
        NoDaltonico.setCursor(new Cursor(Cursor.HAND_CURSOR));
        vista.add(NoDaltonico);

        Protanopia = new JButton("Protanopia");
        Protanopia.setBounds(x_EMPIEZA_SEGUNDA_COLUMNA, 315, longitud_BOTON, 30);
        Protanopia.setFont(new Font("Tahome", Font.BOLD, 12));
        Protanopia.setForeground(Color.white);
        Protanopia.setBackground(Color.decode("#04398f"));
        Protanopia.addActionListener(this);
        Protanopia.setCursor(new Cursor(Cursor.HAND_CURSOR));
        vista.add(Protanopia);

        Deuteranopia = new JButton("Deuteranopia");
        Deuteranopia.setBounds(x_EMPIEZA_CONTENIDO, 350, longitud_BOTON, 30);
        Deuteranopia.setFont(new Font("Tahome", Font.BOLD, 12));
        Deuteranopia.setForeground(Color.white);
        Deuteranopia.setBackground(Color.decode("#04398f"));
        Deuteranopia.addActionListener(this);
        Deuteranopia.setCursor(new Cursor(Cursor.HAND_CURSOR));
        vista.add(Deuteranopia);

        Tritanopia = new JButton("Tritanopia");
        Tritanopia.setBounds(x_EMPIEZA_SEGUNDA_COLUMNA, 350, longitud_BOTON, 30);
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
        sliderDificultad.setBounds(x_EMPIEZA_CONTENIDO, 475, 240, 50);
        sliderDificultad.addChangeListener(this);
        vista.add(sliderDificultad);

        guardar = new JButton(saveIcon);
        guardar.setBounds(290, 600, 30, 30);
        guardar.setBackground(Color.decode("#F85BA1"));
        guardar.addActionListener(this);
        guardar.setBorder(BorderFactory.createLineBorder(Color.white));
        guardar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        contenedor.add(guardar);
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
        // habria que cambiar los ajustes de colores...
        if (e.getSource() == guardar) {
            JOptionPane.showMessageDialog(null, "Ajustes guardados correctamente", "Ajustes", JOptionPane.INFORMATION_MESSAGE);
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
        NoDaltonico.setBorder(BorderFactory.createLineBorder(Color.white, 2));
        Protanopia.setBorder(BorderFactory.createLineBorder(DARK_BLUE));
        Deuteranopia.setBorder(BorderFactory.createLineBorder(DARK_BLUE));
        Tritanopia.setBorder(BorderFactory.createLineBorder(DARK_BLUE));

    }

    public void botonGrandeProtanopia () {
        NoDaltonico.setBorder(BorderFactory.createLineBorder(DARK_BLUE));
        Protanopia.setBorder(BorderFactory.createLineBorder(Color.white, 2));
        Deuteranopia.setBorder(BorderFactory.createLineBorder(DARK_BLUE));
        Tritanopia.setBorder(BorderFactory.createLineBorder(DARK_BLUE));

    }

    public void botonGrandeDeuteranopia () {
        NoDaltonico.setBorder(BorderFactory.createLineBorder(DARK_BLUE));
        Deuteranopia.setBorder(BorderFactory.createLineBorder(Color.white, 2));
        Protanopia.setBorder(BorderFactory.createLineBorder(DARK_BLUE));
        Tritanopia.setBorder(BorderFactory.createLineBorder(DARK_BLUE));

    }

    public void botonGrandeTritanopia () {
        NoDaltonico.setBorder(BorderFactory.createLineBorder(DARK_BLUE));
        Tritanopia.setBorder(BorderFactory.createLineBorder(Color.white, 2));
        Deuteranopia.setBorder(BorderFactory.createLineBorder(DARK_BLUE));
        Protanopia.setBorder(BorderFactory.createLineBorder(DARK_BLUE));

    }

    @Override
    public void stateChanged(ChangeEvent e) {
        modeloAjustes.setDificultad(sliderDificultad.getValue());
    }


}
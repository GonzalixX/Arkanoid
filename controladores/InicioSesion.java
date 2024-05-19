package controladores;

import arkanoid.Usuario;
import modelos.ModeloAjustes;
import modelos.ModeloInicio;
import vistas.VistaIniciarSesion;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import static assets.constantes.*;

public class InicioSesion extends JFrame implements ActionListener {

    private final ImageIcon icon13 = new ImageIcon(getClass().getResource("../assets/imagenes/arrow_enter.png"));
    private final Image enterImg = icon13.getImage();
    private final ImageIcon enterIcon = new ImageIcon(enterImg.getScaledInstance(20, 20, 100));
    private JButton iniciar, salir;
    private JTextField introNombre;
    private VistaIniciarSesion vista;
    private ModeloInicio modeloInicio;
    private Usuario usuario;

    public void iniciarControlador(ModeloInicio modeloInicio) {

        setLayout(null);
        setTitle("Bloockcrusher");

        this.modeloInicio = modeloInicio;

        vista = new VistaIniciarSesion(this, modeloInicio);
        usuario = null;
        addLoginPanel();
        addButton();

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
            if (!cheUserName(nombre)) {
                JOptionPane.showMessageDialog(null, "El nombre de usuario no puede estar vacío", "Error", JOptionPane.ERROR_MESSAGE);
            } else {
                usuario = new Usuario(nombre);
                MenuBienvenida controlador = new MenuBienvenida(usuario);
                controlador.iniciarControlador(new ModeloAjustes("No", 3));
                this.dispose();
                setVisible(false);
            }

        }
        if (e.getSource() == salir) {
            System.exit(0);
        }
    }


    public void addButton() {

        salir = new JButton("Salir");
        salir.setBounds(x_EMPIEZA_CONTENIDO, 600, ANCHO_BOTON_GRANDE, ALTO_BOTON_GRANDE);
        salir.setFont(modeloInicio.getLetra());
        salir.setForeground(Color.white);
        salir.setBackground(Color.red);
        salir.addActionListener(this);
        salir.setBorder(BorderFactory.createLineBorder(Color.black));
        salir.setCursor(new Cursor(Cursor.HAND_CURSOR));
        vista.add(salir);
    }

    public void addLoginPanel() {

        // texto de inicio de sesión
        JLabel texto = new JLabel("Nombre de usuario");
        texto.setBounds(x_EMPIEZA_CONTENIDO, 270, ANCHO_BOTON_GRANDE, ALTO_BOTON_GRANDE);
        texto.setFont(modeloInicio.getLetra());
        texto.setForeground(Color.white);
        // boton de inciar sesion
        iniciar = new JButton(enterIcon);
        iniciar.setBounds(171, 300, 10, 10);
        iniciar.setFont(modeloInicio.getLetra());
        iniciar.setForeground(Color.white);
        //iniciar.setBackground(Color.decode("#04398f"));
        iniciar.addActionListener(this);
        iniciar.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // quitar fondo y borde
        iniciar.setBorder(BorderFactory.createEmptyBorder());
        iniciar.setContentAreaFilled(false);
        //iniciar.setOpaque(false);

        JPanel nombrePanel = new JPanel(new FlowLayout());
        // nombrePanel.add(new JLabel("Usuario: "));
        introNombre = new JTextField(20);
        nombrePanel.add(texto);
        nombrePanel.add(introNombre, BorderLayout.CENTER);
        nombrePanel.add(iniciar);
        // fondo del panel
        // nombrePanel.setOpaque(false);
        nombrePanel.setBackground(new Color(0, 0, 0, 80));
        nombrePanel.setBounds(45, 300, 300, 70);
        nombrePanel.setBorder(BorderFactory.createLineBorder(Color.white));
        add(nombrePanel);

    }

    public boolean cheUserName(String nombre) {
        nombre = nombre.replaceAll("\\s+", "");
        return !nombre.isEmpty();
    }
}

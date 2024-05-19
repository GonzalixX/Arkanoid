package controladores;

import bloockbreaker.Usuario;
import modelos.ModeloAjustes;
import vistas.VistaMenuJugar;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import static assets.constantes.*;

public class MenuJugar extends JFrame implements ActionListener {
    private static final int x_COMIENZA_COMPONENTE = 80;
    private final MenuBienvenida bienvenida; //Para que no se creen nuevas instancias
    private final Usuario usuario;
    private final ArrayList<Usuario> usuarios;

    private final ImageIcon icon1 = new ImageIcon(getClass().getResource("../assets/imagenes/trofeo.png"));
    private final Image trofeoImg = icon1.getImage();
    private final ImageIcon trofeoIcon = new ImageIcon(trofeoImg.getScaledInstance(20, 20, 100));
    private final ImageIcon icon2 = new ImageIcon(getClass().getResource("../assets/imagenes/ajustes.png"));
    private final Image ajustesImg = icon2.getImage();
    private final ImageIcon ajustesIcon = new ImageIcon(ajustesImg.getScaledInstance(20, 20, 100));

    private final Font letra = new Font("Arial", Font.BOLD, 20);
    private VistaMenuJugar vista;

    private ModeloAjustes modeloAjustes;
    private JButton jugar, ranking, opciones, volver, infinito;
    private JPanel contenedor;
    private JLabel welcome, uName;

    public MenuJugar(Usuario usuario, ArrayList<Usuario> usuarios, MenuBienvenida bienvenida) {
        this.usuario = usuario;
        this.usuarios = usuarios;
        this.bienvenida = new MenuBienvenida(usuario);
    }

    public void iniciarControlador(ModeloAjustes modeloAjustes) {

        setLayout(null);
        setTitle(TITULO);

        this.modeloAjustes = modeloAjustes;

        vista = new VistaMenuJugar(this, modeloAjustes);

        loadWelcomeMessage();
        iniciarBotones();

        add(vista);

        setSize(vista.getSize());
        setResizable(false);
        setLocationRelativeTo(null);
        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    public void loadWelcomeMessage() {
        welcome = new JLabel("Elige un");
        uName = new JLabel("modo de juego:");
        welcome.setBounds(x_COMIENZA_COMPONENTE, 280, ANCHO_BOTON_GRANDE, ALTO_BOTON_GRANDE * 2);
        uName.setBounds(x_COMIENZA_COMPONENTE, 310, ANCHO_BOTON_GRANDE, ALTO_BOTON_GRANDE * 2);
        welcome.setFont(new Font("Arial", Font.BOLD, 30));
        welcome.setForeground(WHITE);
        uName.setForeground(YELLOW);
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

        jugar = new JButton("JUEGO NORMAL");
        jugar.setBounds(x_COMIENZA_COMPONENTE, 400, ANCHO_BOTON_GRANDE, ALTO_BOTON_GRANDE * 4);
        jugar.setForeground(BLACK);
        jugar.setBackground(GREEN);
        jugar.setFont(letra);
        jugar.addActionListener(this);
        jugar.setBorder(BorderFactory.createLineBorder(WHITE));
        jugar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        contenedor.add(jugar);

        infinito = new JButton("INFINITY");
        infinito.setBounds(x_COMIENZA_COMPONENTE, 530, ANCHO_BOTON_GRANDE, ALTO_BOTON_GRANDE * 2);
        infinito.setEnabled(false);
        infinito.setForeground(BLACK);
        infinito.setBackground(ORANGE);
        infinito.setFont(letra);
        infinito.addActionListener(this);
        infinito.setBorder(BorderFactory.createLineBorder(WHITE));
        infinito.setCursor(new Cursor(Cursor.HAND_CURSOR));
        contenedor.add(infinito);

        ranking = new JButton(trofeoIcon);
        ranking.setBounds(x_COMIENZA_COMPONENTE, 600, ANCHO_ICONO_PEQUENO, ALTO_ICONO_PEQUENO);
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

        volver = new JButton("VOLVER");
        volver.setBounds(x_BOTON_SALIR, y_BOTON_SALIR, ANCHO_BOTON_SALIR, ALTO_BOTON_GRANDE);
        volver.setForeground(WHITE);
        volver.setBackground(RED);
        volver.addActionListener(this);
        volver.setBorder(BorderFactory.createLineBorder(WHITE));
        volver.setCursor(new Cursor(Cursor.HAND_CURSOR));
        contenedor.add(volver);

        vista.add(contenedor);

    }


    @Override
    public void actionPerformed(ActionEvent e) {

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

        if (e.getSource() == jugar) {
            try {
                SeleccionarNivel sn = new SeleccionarNivel(usuario, usuarios, this);
                sn.iniciarControlador(modeloAjustes);
                //this.dispose();
                setVisible(false);

            } catch (Exception e1) {
                e1.printStackTrace();
            }
        }


        if (e.getSource() == volver) {
            bienvenida.iniciarControlador(modeloAjustes);
            this.dispose();
            setVisible(false);
        }
    }

}

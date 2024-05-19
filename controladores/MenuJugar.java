package controladores;

import arkanoid.Usuario;
import modelos.ModeloAjustes;
import vistas.VistaMenuJugar;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class MenuJugar extends JFrame implements ActionListener {
    private VistaMenuJugar vista;
    private final MenuBienvenida bienvenida; //Para que no se creen nuevas instancias
    private static final int x_COMIENZA_COMPONENTE = 80;
    private JMenuBar menu;
    private JMenu atras;
    private ModeloAjustes modeloAjustes;

    private final Usuario usuario;
    private final ArrayList<Usuario> usuarios;

    private final ImageIcon icon1 = new ImageIcon(getClass().getResource("../assets/imagenes/trofeo.png"));
    private final Image trofeoImg = icon1.getImage();
    private final ImageIcon trofeoIcon = new ImageIcon(trofeoImg.getScaledInstance(20, 20, 100));

    private final ImageIcon icon2 = new ImageIcon(getClass().getResource("../assets/imagenes/ajustes.png"));
    private final Image ajustesImg = icon2.getImage();
    private final ImageIcon ajustesIcon = new ImageIcon(ajustesImg.getScaledInstance(20, 20, 100));

//    private final ImageIcon icon3 = new ImageIcon(getClass().getResource("../Imagenes/infinity.png"));
//    private final Image infinityImg = icon3.getImage();
//    private final ImageIcon infinityIcon = new ImageIcon(infinityImg.getScaledInstance(80, 20, 100));

    private JButton jugar, juego1, juego2, atras2, ranking, opciones, volver, infinito;
    private JMenuItem salir;
    private JPanel contenedor;
    private JLabel welcome, uName;
    private final Font letra = new Font("Arial", Font.BOLD, 20);

    public MenuJugar(Usuario usuario, ArrayList<Usuario> usuarios, MenuBienvenida bienvenida){
        this.usuario = usuario;
        this.usuarios = usuarios;
        this.bienvenida = new MenuBienvenida(usuario); // Create MenuBienvenida instance here

    }

    public void iniciarControlador(ModeloAjustes modeloAjustes) {

        setLayout(null);
        setTitle("Bloockcrusher");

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
        welcome.setBounds(x_COMIENZA_COMPONENTE, 280, 240, 60);
        uName.setBounds(x_COMIENZA_COMPONENTE, 310, 240, 60);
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
        contenedor.setBounds(0, 0, 410, 675);
        Color DARK_BLUE = new Color(0, 0, 50);

        // contenedor.setOpaque(false);
        contenedor.setBackground(DARK_BLUE);
        contenedor.setVisible(true);

        jugar = new JButton("JUEGO NORMAL");
        jugar.setBounds(x_COMIENZA_COMPONENTE, 400, 240, 120);
        //jugar.setFont(modeloAjustes.getLetra());
        jugar.setForeground(Color.black);
        jugar.setBackground(Color.decode("#22FD2D"));
        jugar.setFont(letra);
        jugar.addActionListener(this);
        jugar.setBorder(BorderFactory.createLineBorder(Color.white));
        jugar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        contenedor.add(jugar);

        infinito = new JButton("INFINITY");
        infinito.setBounds(x_COMIENZA_COMPONENTE, 530, 240, 60);
        infinito.setEnabled(false);
        //jugar.setFont(modeloAjustes.getLetra());
        infinito.setForeground(Color.black);
        infinito.setBackground(Color.decode("#FE9900"));
        infinito.setFont(letra);
        infinito.addActionListener(this);
        infinito.setBorder(BorderFactory.createLineBorder(Color.white));
        infinito.setCursor(new Cursor(Cursor.HAND_CURSOR));
        contenedor.add(infinito);

        ranking = new JButton(trofeoIcon);
        ranking.setBounds(x_COMIENZA_COMPONENTE, 600, 30, 30);
        ranking.setBackground(Color.decode("#F85BA1"));
        ranking.addActionListener(this);
        ranking.setBorder(BorderFactory.createLineBorder(Color.white));
        ranking.setCursor(new Cursor(Cursor.HAND_CURSOR));
        contenedor.add(ranking);

        opciones = new JButton(ajustesIcon);
        opciones.setBounds(290, 600, 30, 30);
        //opciones.setFont(modeloAjustes.getLetra());
        opciones.setBackground(Color.decode("#F85BA1"));
        opciones.addActionListener(this);
        opciones.setBorder(BorderFactory.createLineBorder(Color.white));
        opciones.setCursor(new Cursor(Cursor.HAND_CURSOR));
        contenedor.add(opciones);

        volver = new JButton("VOLVER");
        volver.setBounds(115, 600, 170, 30);
        //opciones.setFont(modeloAjustes.getLetra());
        volver.setForeground(Color.white);
        volver.setBackground(Color.red);
        volver.addActionListener(this);
        volver.setBorder(BorderFactory.createLineBorder(Color.white));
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

package bloockbreaker;

import controladores.MenuBienvenida;
import controladores.SeleccionarNivel;
import modelos.ModeloAjustes;
import premios.*;

import javax.imageio.ImageIO;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.swing.*;
import javax.swing.event.MouseInputListener;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.io.*;
import java.sql.Time;
import java.util.ArrayList;
import java.util.Random;
import java.util.Timer;
import java.util.TimerTask;
import java.util.*;

import static assets.constantes.*;

public class Juego extends JPanel implements MouseInputListener, KeyListener, Runnable {

    /**
     * El número de imágenes por segundo. Puede aumentarse
     * o disminuirse para acelerar o ralentizar, respectivamente,
     * la velocidad del juego.
     */
    public static final int FPS = 60;
    private static final long serialVersionUID = 1L;
    /**
     * El tiempo que debe esperarse tras cada cambio de posición
     * de la bola
     */
    public static int WAIT_TIME = 1000 / FPS;

    //--------------- Atributos ---------------
    public static int puntuacion = 0;
    /**
     * ArrayList contenedor de las pelotas
     */
    private final ArrayList<Pelota> pelotas = new ArrayList<Pelota>();
    private final ArrayList<Premio> premios = new ArrayList<Premio>();
    private final ArrayList<Object> pauseX = new ArrayList<Object>();
    private final ArrayList<Object> pauseY = new ArrayList<Object>();
    private final ArrayList<Time> timeLevels = new ArrayList<Time>();
    private final Usuario usuario;
    private final String archivo = "Usuarios.dat";
    /**
     * Anchura de la zona interior de la ventana en la que se mueve la pelota
     */
    public int panelW;
    /**
     * Altura de la zona interior de la ventana en la que se mueve la pelota
     */
    public int panelH;
    public Raqueta raqueta;
    public boolean victoria = false;
    public int level = 1;

    public int numLevels = 9;
    public Image image = null;
    private ArrayList<Ladrillo> ladrillos = null;
    private long startTime = 0;
    private long finalTime = 0;
    private int vidas = 3;
    private int timeNextLevel = 0;
    private Image fondoVidas = null;

    // variables para manejar el teclado
    private Random random;
    private Random randomPremios;
    private boolean leftKeyPressed = false;
    private boolean rightKeyPressed = false;
    private JFrame frame;
    private boolean isGamePaused = false;
    private ModeloAjustes modeloAjustes;
    private ArrayList<Usuario> usuarios;
    private Clip clipMusica;

    private SeleccionarNivel seleccionarNivel;;

    private Timer timer;
    /**
     * Constructor de la clase Juego
     *
     * @param usuario  el usuario que está jugando
     * @param usuarios la lista de usuarios
     */
    public Juego(Usuario usuario, ArrayList<Usuario> usuarios, SeleccionarNivel seleccionarNivel) {
        this.usuario = usuario;
        this.usuarios = usuarios;
    this.seleccionarNivel = seleccionarNivel;
    }

    /**
     * Método para guardar la información del usuario en el ficjero
     */
    private static void serializarUsuarios(ArrayList<Usuario> usuarios, String archivo) {
        try {
            FileOutputStream fos = new FileOutputStream(archivo);
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(usuarios);
            oos.close();
            fos.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Método para ocultar la flecha del ratón
     */
    private static void hideMouse(JFrame frame) {
        BufferedImage emptyImg = new BufferedImage(1, 1, BufferedImage.TYPE_INT_ARGB);
        emptyImg.setRGB(0, 0, 0xFFFFFF);
        Cursor myCursor = Toolkit.getDefaultToolkit().
                createCustomCursor(emptyImg, new Point(0, 0), "invisible");
        frame.setCursor(myCursor);
    }

    /**
     * Método para cargar los ladrillos del nivel
     */
    public void setImage(String img) {
        this.image = new ImageIcon(this.getClass().getResource(img)).getImage();
    }

    /**
     * Creamos nueva función setImage que tenga como parámetro un objeto de tipo Image para facilitar los reescalados
     */
    public void setImage(Image img) {
        this.image = img;
    }

    public void setLevel(int level) {
        this.level = level;
        //this.numLevels = level;
    }

    public void setModelo(modelos.ModeloAjustes modeloAjustes) {
        this.modeloAjustes = modeloAjustes;
    }

    /**
     * Método donde inicializan el frame y variables del juego y se llama a playGame()
     */
    @Override
    public void run() {
        BufferedImage img = null;
        frame = new JFrame(TITULO);
        Pelota pelota = new Pelota(0, 0, ANCHO, ALTO, modeloAjustes);
        try {
            InputStream imgStream = getClass().getResourceAsStream("/assets/imagenes/corazon.png");
            img = ImageIO.read(imgStream);
        } catch (IOException e) {
        }
        if (img != null) {
            Image dimg = img.getScaledInstance(Pelota.ANCHO_PELOTA, Pelota.ALTO_PELOTA, Image.SCALE_SMOOTH);
            this.fondoVidas = dimg;
        }
        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                detenerMusica(); // Call the method that stops the music
                e.getWindow().dispose();
            }
        });

        // Crear una instancia de este panel de juego
        Juego panel = this;

        // Configurar la ventana del juego
        configurarVentana();

        // Inicializar la raqueta y los listeners
        inicializarComponentes(panel);

        // Hacer visible la ventana del juego
        frame.setVisible(true);

        // Comenzar el juego
        try {
            playGame();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
    *  Función donde se carga y ejecuta el juego
    */
    public int playGame() throws IOException {
        cargarImagenNivel();
        reproducirMusicaNivel();
        this.generarBloques();

        long nextTime = System.currentTimeMillis();
        int fpsOverflow = 0;
        int contador = 0;
        paint(this.getGraphics());

        while (true) {
            if (!isGamePaused) {
                manejarEntrada();

                long currTime = System.currentTimeMillis();
                if (currTime < nextTime)
                    try {
                        Thread.sleep(nextTime - currTime);
                    } catch (Exception e) {
                    }
                else fpsOverflow++;
                nextTime = currTime + WAIT_TIME;


                actualizarPelotas();
                actualizarPremios();

                repaint();

                if (esFinDelNivel()) {
                    System.out.println("Fin del nivel");
                    guardarTiempoNivel();
                    prepararSiguienteNivel();
                    detenerMusica();
                    break;
                }
            } else {
                if (!manejarPausa()) break;
            }
        }



        return 0;
    }

    /**
     *  Configuración de la ventana
     */
    private void configurarVentana() {
        // Ocultar el ratón dentro de la ventana
        hideMouse(frame);

        // Configurar propiedades de la ventana
        frame.setResizable(false);
        //frame.setSize(ANCHO, ALTO);
        frame.setBounds(0,0,ANCHO,ALTO);
        Dimension screenResolution = Toolkit.getDefaultToolkit().getScreenSize();
        frame.setLocation((screenResolution.width - ANCHO)/2, 0);

        // Configurar el comportamiento al cerrar la ventana
        frame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                e.getWindow().dispose();
            }
        });

        // Agregar el panel de juego a la ventana
        frame.add(this);
    }

    private void inicializarComponentes(Juego panel) {
        // Inicializar la raqueta
        panel.raqueta = new Raqueta(ANCHO / 2 - Raqueta.RACKET_W / 2, 0, ANCHO, ALTO);

        // Agregar listeners de ratón y teclado
        panel.addMouseMotionListener(panel);
        panel.addMouseListener(panel);
        frame.addKeyListener(panel);
    }

    @SuppressWarnings("deprecation")
    public void paint(Graphics gr) {
        prepararPanel();
        if (this.vidas < 0 && !victoria) {
            try {
                mostrarGameOver(gr);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        } else {
            actualizarComponentes(gr);
        }
    }

    private void prepararPanel() {
        Dimension d = getSize();
        panelW = d.width;
        panelH = d.height;

        if (this.raqueta == null) {
            raqueta = new Raqueta(ANCHO / 2 - Raqueta.RACKET_W / 2, 0, ANCHO, ALTO);
        }
    }

    private void mostrarGameOver(Graphics gr) throws InterruptedException {
        gr.setColor(BLACK);
        gr.fillRect(0, 0, panelW, panelH);
        this.setImage("/assets/imagenes/Game-over-Transparent.Image.png");
        this.setBounds(0,0, ANCHO, ALTO);
        //gr.drawImage(image, (panelW - image.getWidth(null)) / 2, 20, null);
        gr.drawImage(image, 0,0, ANCHO, ALTO, null);

        Font alerta = new Font("Sans Serif", Font.BOLD, 30);
        gr.setFont(alerta);
        gr.setColor(RED);
        String mensaje = "GAME OVER...";
        actualizarMejorPuntuacion();
        int alturaTexto = 20 + image.getHeight(null) + 20;
        dibujarTextoCentrado(gr, mensaje, alturaTexto);
        mostrarPuntuacion(gr, alturaTexto);

        timer = new Timer();
        timer.schedule(new TimerTask() {
            @Override
            public void run() {
                frame.dispose();
                seleccionarNivel.setVisible(true);
            }
        }, 2000);


    }

    private void actualizarMejorPuntuacion() {
        if (usuario.mejorPuntuacion < puntuacion) {
            usuario.mejorPuntuacion = puntuacion;
        }
        actualizarUsuario();
        serializarUsuarios(usuarios, archivo);
    }

    private void mostrarPuntuacion(Graphics gr, int alturaInicial) throws InterruptedException {
        Font alerta = new Font("Sans Serif", Font.BOLD, 20);
        gr.setFont(alerta);
        gr.setColor(WHITE);
        String mensaje = "Su puntuacion fue de " + puntuacion + " pts";
        alturaInicial = panelH - 100;
        dibujarTextoCentrado(gr, mensaje, alturaInicial);
        mensaje = "vuelva a intentarlo";
        alturaInicial += gr.getFontMetrics().getHeight();
        dibujarTextoCentrado(gr, mensaje, alturaInicial);
        mensaje = "quizas a la proxima campeon";
        alturaInicial += gr.getFontMetrics().getHeight();
        alerta = new Font("Sans Serif", Font.BOLD, 10);
        gr.setFont(alerta);
        dibujarTextoCentrado(gr, mensaje, alturaInicial);

    }

    private void actualizarComponentes(Graphics gr) {
        raqueta.setCoordY(panelH - Raqueta.RACKET_H * 5);
        inicializarPelotas();

        gr.setColor(WHITE);
        gr.fillRect(0, 0, panelW, panelH);
        gr.drawImage(image, 0, 0, null);

        pintarPelotas(gr);
        raqueta.paint(gr);
        pintarLadrillos(gr);
        pintarPremios(gr);
        pintarFondoYTextos(gr);

        if (this.ladrillos != null && this.ladrillos.size() - Ladrillo.Immortales <= 0) {
            mostrarNivelCompleto(gr);
        }
    }

    private void inicializarPelotas() {
        if (pelotas.isEmpty()) {
            pelotas.add(new Pelota(raqueta.getCoordX() + Raqueta.RACKET_W / 2 - Pelota.ANCHO_PELOTA / 2, raqueta.getCoordY() - Raqueta.RACKET_H, ANCHO, ALTO, modeloAjustes));
        }
    }

    private void pintarPelotas(Graphics gr) {
        for (Pelota pel : pelotas) {
            pel.paint(gr);
        }
    }

    private void pintarLadrillos(Graphics gr) {
        if (this.ladrillos != null) {
            for (Ladrillo ladrillo : this.ladrillos) {
                ladrillo.paint(gr);
            }
        }
    }

    private void pintarPremios(Graphics gr) {
        if (this.premios != null) {
            for (Premio premio : this.premios) {
                premio.pinta(gr);
            }
        }
    }

    private void pintarFondoYTextos(Graphics gr) {
        gr.setColor(BLACK);
        gr.fillRect(0, raqueta.getCoordY() + Raqueta.RACKET_H, panelW, raqueta.getCoordY() + Raqueta.RACKET_H);
        gr.fillRect(0, 0, panelW, 60 - Ladrillo.BlqWidth);

        for (int x = 0; x < vidas; x++) {
            gr.drawImage(fondoVidas, 10 + (x * (Pelota.ANCHO_PELOTA + 2)), 15 - (Pelota.ALTO_PELOTA / 2), null);
        }

        gr.setColor(WHITE);
        Font contador = new Font("Sans Serif", Font.BOLD, 13);
        gr.setFont(contador);
        gr.drawString("Score: " + puntuacion, (panelW - (gr.getFontMetrics().stringWidth("Score: " + puntuacion)) - 10), (ALTO - panelH - 10) - (gr.getFontMetrics().getHeight() / 2));
        gr.drawString("Nivel: " + level, 10, (panelH - 10));

        if (this.ladrillos != null && this.startTime > 0) {
            long playTime = this.ladrillos.size() - Ladrillo.Immortales > 0 ? System.currentTimeMillis() - this.startTime : this.finalTime == 0 ? this.finalTime = System.currentTimeMillis() - this.startTime : this.finalTime;
            Time crono = new Time(playTime);
            String tiempo = crono.getMinutes() + ":" + crono.getSeconds();
            gr.drawString(tiempo, (panelW - (gr.getFontMetrics().stringWidth(tiempo)) - 10), (panelH - 10));
        }
    }

    private void mostrarNivelCompleto(Graphics gr) {
        Font alerta = new Font("Sans Serif", Font.BOLD, 30);
        gr.setFont(alerta);
        gr.setColor(RED);
        if (this.level < this.numLevels) {
            String mensaje = "Completado!";
            dibujarTextoCentrado(gr, mensaje, 100);
            int nextLevelY = 110 + gr.getFontMetrics().getHeight();
            mensaje = "Próximo nivel";
            dibujarTextoCentrado(gr, mensaje, nextLevelY);
            nextLevelY += 10 + gr.getFontMetrics().getHeight();
            mensaje = "" + timeNextLevel;
            dibujarTextoCentrado(gr, mensaje, nextLevelY);
        } else {
            mostrarVictoria(gr);
        }
    }

    private void mostrarVictoria(Graphics gr) {
        if (usuario.mejorPuntuacion < puntuacion) {
            usuario.mejorPuntuacion = puntuacion;
        }
        usuario.niveles[level] = true;
        actualizarUsuario();
        serializarUsuarios(usuarios, archivo);
        this.setImage("../assets/imagenes/imagen_victoria.jpeg");
        this.setBounds(0,0, ANCHO, ALTO);
        //gr.drawImage(image, (panelW - image.getWidth(null)) / 2, 20, null);
        gr.drawImage(image, 0,0, ANCHO, ALTO, null);


        gr.setColor(WHITE);
        Font alerta = new Font("Sans Serif", Font.BOLD, 30);
        gr.setFont(alerta);
        int alturaTexto = 20 + image.getHeight(null) + 20;
        String mensaje = "YOU WIN!!";
        dibujarTextoCentrado(gr, mensaje, alturaTexto);

    }

    private void dibujarTextoCentrado(Graphics gr, String texto, int y) {
        gr.drawString(texto, this.getWidth() / 2 - gr.getFontMetrics().stringWidth(texto) / 2, y);
    }

    /**
     *  Método donde se carga e inicia la musica de fondo
     */
    public void reproducirMusica(String nombreArchivo) {
        try {
            // Cargar el archivo de audio desde la carpeta de assets.sonidos
            File archivoMusica = new File("assets/sonidos/" + nombreArchivo);
            AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(archivoMusica);
            clipMusica = AudioSystem.getClip();
            clipMusica.open(audioInputStream);

            // Reproducir la música de fondo en bucle
            clipMusica.loop(Clip.LOOP_CONTINUOUSLY);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     *  Método para detener la reproducción de música
     */
    public void detenerMusica() {
        if (clipMusica != null && clipMusica.isRunning()) {
            clipMusica.stop();
            clipMusica.close(); // Cerrar el clip para liberar recursos
        }
    }

    /**
     *  Método para cargar la imagen de fondo del nivel
     */
    private void cargarImagenNivel() throws IOException {
        BufferedImage img = null;
        try {
            InputStream imgStream = getClass().getResourceAsStream("../assets/imagenes/nivel" + this.level + ".png");
            img = ImageIO.read(imgStream);
        } catch (IOException e) {
            // Manejo de excepciones
        }
        if (img != null) {
            BufferedImage filteredImg = FiltroModoDaltonico.aplicarModoDaltonico(img, modeloAjustes.getModoDaltonico());
            Image dimg = filteredImg.getScaledInstance(ANCHO, ALTO, Image.SCALE_SMOOTH);
            setImage(dimg);
        }
    }

    private void reproducirMusicaNivel() {
        String nombreMusica = "MusicaNivel" + this.level + ".wav";
        reproducirMusica(nombreMusica);
    }

    /**
     *  Método que maneja la entrada del usuario
     */
    private void manejarEntrada() {
        int i = 0;
        if (leftKeyPressed) {
            raqueta.moverIzda();
            for (Pelota pel : pelotas) {
                if (pel.getMovX() == 0 && pel.getMovY() == 0) {
                    pel.setCoordX(raqueta.getCoordX() + Raqueta.RACKET_W / 2 - Pelota.ANCHO_PELOTA / 2 + Pelota.ANCHO_PELOTA * Math.pow(-1, i) * ((i + 1) / 2));
                }
                i++;
            }
        }
        if (rightKeyPressed) {
            raqueta.moverDcha();
            for (Pelota pel : pelotas) {
                if (pel.getMovX() == 0 && pel.getMovY() == 0) {
                    pel.setCoordX(raqueta.getCoordX() + Raqueta.RACKET_W / 2 - Pelota.ANCHO_PELOTA / 2 + Pelota.ANCHO_PELOTA * Math.pow(-1, i) * ((i + 1) / 2));
                }
                i++;
            }
        }
    }

    /**
     *  Método que actualiza la ubicación de las pelotas
     */
    private void actualizarPelotas() {
        for (int i = 0; i < pelotas.size(); i++) {
            Pelota pel = pelotas.get(i);
            try {
                pel.move(panelW, panelH);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            manejarColisionesPelotaRaqueta(pel);
            manejarColisionesPelotaLadrillos(pel, i);
        }
    }

    private void manejarColisionesPelotaRaqueta(Pelota pel) {
        if (pel.isDown()) {
            if (pel.getCoordY() > (raqueta.getCoordY() + Raqueta.RACKET_H)) {
                pelotas.remove(pel);
                if (pelotas.isEmpty()) {
                    this.vidas--;
                }
            } else if (colisionPelotaRaqueta(pel)) {
                pel.setDown(false);
                pel.rebota(raqueta.getCoordX(), raqueta.getCoordY(), Raqueta.RACKET_W, Raqueta.RACKET_H, null);
            }
        }
    }

    private boolean colisionPelotaRaqueta(Pelota pel) {
        return (pel.getCoordX() + Pelota.ANCHO_PELOTA >= raqueta.getCoordX()) &&
                (pel.getCoordX() <= raqueta.getCoordX() + Raqueta.RACKET_W) &&
                (pel.getCoordY() + Pelota.ALTO_PELOTA >= raqueta.getCoordY()) &&
                (pel.getCoordY() < raqueta.getCoordY() + Raqueta.RACKET_H);
    }

    private void manejarColisionesPelotaLadrillos(Pelota pel, int indicePelota) {
        for (int i = 0; i < ladrillos.size(); i++) {
            Ladrillo ladrillo = ladrillos.get(i);
            try {
                if (ladrillo.destruido(pel)) {
                    generarPremio(ladrillo);
                    if (ladrillo.getLifes() == 0) {
                        ladrillos.remove(i);
                    }
                    break;
                }
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    /**
     *  Método que maneja la generación de los potenciadores
     */
    private void generarPremio(Ladrillo ladrillo) {
        int coordX = ladrillo.getCoordX() + Ladrillo.BlqWidth / 2;
        int coordY = ladrillo.getCoordY();
        switch (ladrillo.getPremio()) {
            case 1:
                premios.add(new Expansor(coordX - Expansor.getAncho() / 2, coordY));
                break;
            case 2:
                premios.add(new MasPelotas(coordX - MasPelotas.getAncho() / 2, coordY));
                break;
            case 3:
                premios.add(new Reductor(coordX - Reductor.getAncho() / 2, coordY));
                break;
            case 4:
                premios.add(new Acelerador(coordX - Acelerador.getAncho() / 2, coordY));
                break;
            case 5:
                premios.add(new Freno(coordX - Freno.getAncho() / 2, coordY));
                break;
            default:
                break;
        }
    }

    /**
     *  Método que actualiza la ubicación de los arkanoid.premios y maneja su recepción
     */
    private void actualizarPremios() {
        for (int i = 0; i < premios.size(); i++) {
            Premio premio = premios.get(i);
            premio.move();
            if (premio.recibido(raqueta)) {
                aplicarPremio(premio);
                premios.remove(i);
            } else if (premio.getPosY() + premio.getWidth() >= raqueta.getCoordY() + Raqueta.RACKET_H) {
                premios.remove(i);
            }
        }
    }

    /**
     *  Método que se encarga de aplciar el potenciddor recibido
     */
    private void aplicarPremio(Premio premio) {
        if (premio instanceof Expansor) {
            raqueta.ampliar();
        } else if (premio instanceof MasPelotas) {
            pelotas.add(new Pelota(raqueta.getCoordX() + Raqueta.RACKET_W / 2 - Pelota.ANCHO_PELOTA / 2 + Pelota.ANCHO_PELOTA, raqueta.getCoordY() - Raqueta.RACKET_H, ANCHO, ALTO, modeloAjustes));
            pelotas.add(new Pelota(raqueta.getCoordX() + Raqueta.RACKET_W / 2 - Pelota.ANCHO_PELOTA / 2, raqueta.getCoordY() - Raqueta.RACKET_H, ANCHO, ALTO, modeloAjustes));
            pelotas.add(new Pelota(raqueta.getCoordX() + Raqueta.RACKET_W / 2 - Pelota.ANCHO_PELOTA / 2 - Pelota.ANCHO_PELOTA, raqueta.getCoordY() - Raqueta.RACKET_H, ANCHO, ALTO, modeloAjustes));
        } else if (premio instanceof Reductor) {
            raqueta.reducir();
        } else if (premio instanceof Acelerador) {
            pelotas.forEach(Pelota::acelera);
        } else if (premio instanceof Freno) {
            pelotas.forEach(Pelota::frena);
        }
    }

    private boolean esFinDelNivel() {
        return ladrillos.size() - Ladrillo.Immortales == 0 || this.vidas < 0;
    }

    private void guardarTiempoNivel() {
        timeLevels.add(new Time(System.currentTimeMillis() - this.startTime));
        this.startTime = 0;
    }

    /**
     *  Método que se encarga de la función de pausa
     */
    private boolean manejarPausa() {
        isGamePaused = true;
        int choice = JOptionPane.showOptionDialog(this,
                "Juego pausado. ¿Deseas continuar jugando?",
                "Pausa",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                new Object[]{"Continuar", "Salir"},
                "Continuar");

        if (choice == JOptionPane.YES_OPTION) {
            isGamePaused = false;
            restaurarMovimientoPelotas();
            return true;
        } else {
            seleccionarNivel.setVisible(true);
            frame.dispose();
            return false;
        }
    }

    /**
     *  Método que restaura el movimiento después de una pausa
     */
    private void restaurarMovimientoPelotas() {
        for (int i = 0; i < pelotas.size(); i++) {
            Pelota pel = pelotas.get(i);
            if (pel.getMovX() == 0 && pel.getMovY() == 0) {
                pelotas.remove(i);
            }
        }
    }

    private void prepararSiguienteNivel() {
        premios.clear();
        Raqueta.RACKET_W = 50;
        raqueta = new Raqueta(ANCHO / 2 - Raqueta.RACKET_W / 2, 0, ANCHO, ALTO);
        System.out.println("Nivel " + this.level + " completado");
        System.out.println(this.numLevels);
        System.out.println(this.vidas);
        if (this.level < this.numLevels && this.vidas >= 0) {
            esperarSiguienteNivel();
            inicializarNuevoNivel();
            System.out.println("Siguiente nivel");

        } else if (this.level == this.numLevels) {
            repaint();
        }
    }

    private void esperarSiguienteNivel() {
        for (int y = 0; y < 5; y++) {
            timeNextLevel = 5 - y;
            repaint();
            try {
                Thread.sleep(1000);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private void inicializarNuevoNivel() {
        this.pelotas.clear();
        this.pelotas.add(new Pelota(raqueta.getCoordX() + Raqueta.RACKET_W / 2 - Pelota.ANCHO_PELOTA / 2, raqueta.getCoordY() - Raqueta.RACKET_H, ANCHO, ALTO, modeloAjustes));
        this.level += 1;
        this.ladrillos = null;
        try {
            this.playGame();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     *  Función que obtiene la dificultad a partir del modelo de ajustes
     */
    public double getVelocidadPorDificultad() {
        double velocidad;
        switch (this.modeloAjustes.getDificultad()) {
            case 1:
                velocidad = 1.5;
                break;
            case 2:
                velocidad = 2.0;
                break;
            case 3:
                velocidad = 2.5;
                break;
            case 4:
                velocidad = 3.0;
                break;
            case 5:
                velocidad = 3.5;
                break;
            default:
                velocidad = 2.0;
                break;
        }
        return velocidad;
    }

    /**
     *  Movimientos del ratón
     */

    @Override
    public void mouseDragged(MouseEvent evt) {
    }

    @Override
    public void mouseMoved(MouseEvent evt) {
        raqueta.setCoordX(evt.getX() - Raqueta.RACKET_W / 2);

        if (raqueta.getCoordX() < 0) raqueta.setCoordX(0);
        if (raqueta.getCoordX() + Raqueta.RACKET_W >= panelW) raqueta.setCoordX(panelW - Raqueta.RACKET_W);
        int cont = 0;
        for (Pelota pel : pelotas) {
            if (pel.getMovX() == 0 && pel.getMovY() == 0) {
                pel.setCoordX(evt.getX() - Pelota.ANCHO_PELOTA / 2 + Pelota.ANCHO_PELOTA * Math.pow(-1, cont) * ((cont + 1) / 2));
                if (raqueta.getCoordX() <= 0)
                    pel.setCoordX(Raqueta.RACKET_W / 2 - Pelota.ANCHO_PELOTA / 2 + Pelota.ANCHO_PELOTA * Math.pow(-1, cont) * ((cont + 1) / 2));
                if (raqueta.getCoordX() + Raqueta.RACKET_W >= panelW)
                    pel.setCoordX(panelW - Raqueta.RACKET_W / 2 - Pelota.ANCHO_PELOTA / 2 + Pelota.ANCHO_PELOTA * Math.pow(-1, cont) * ((cont + 1) / 2));
            } else if (pel.isDown()) {
                if (pel.getCoordY() > (raqueta.getCoordY() + Raqueta.RACKET_H)) {
                    pelotas.remove(cont);
                    if (pelotas.isEmpty()) {
                        this.vidas--;
                    }
                    if (vidas >= 0 && pelotas.isEmpty()) {
                        pelotas.add(new Pelota(raqueta.getCoordX() + Raqueta.RACKET_W / 2 - Pelota.ANCHO_PELOTA / 2, raqueta.getCoordY() - Raqueta.RACKET_H, ANCHO, ALTO, modeloAjustes));
                    }
                    break;
                }
                if (((pel.getCoordX() + Pelota.ANCHO_PELOTA) >= raqueta.getCoordX()) && (pel.getCoordX() <= raqueta.getCoordX() + Raqueta.RACKET_W) && ((pel.getCoordY() + Pelota.ALTO_PELOTA) >= raqueta.getCoordY()) && (pel.getCoordY() < (raqueta.getCoordY() + Raqueta.RACKET_H))) {
                    pel.setDown(false);
                    pel.rebota(raqueta.getCoordX(), raqueta.getCoordY(), Raqueta.RACKET_W, Raqueta.RACKET_H, null);


                }
            }
            cont++;
        }
    }

    @Override
    public void mouseClicked(MouseEvent arg0) {
        for (Pelota pel : pelotas) {
            if (pel.getMovX() == 0 && pel.getMovY() == 0) {
                pel.setMovX(random.nextDouble() - 0.5);
                pel.setMovY(-getVelocidadPorDificultad());
                break;
            }
        }

        if (this.startTime == 0) {
            this.startTime = System.currentTimeMillis();
        }
    }

    @Override
    public void mouseEntered(MouseEvent arg0) {
        if (!pauseX.isEmpty()) {
            int cont = 0;
            for (@SuppressWarnings("unused") Object pausX : pauseX) {
                pelotas.get(cont).setMovX(Float.parseFloat(pauseX.get(cont).toString()));
                pelotas.get(cont).setMovY(Float.parseFloat(pauseY.get(cont).toString()));
                cont++;
            }
        }
    }

    @Override
    public void mouseExited(MouseEvent arg0) {
        pauseX.removeAll(pauseX);
        pauseY.removeAll(pauseY);
        for (Pelota pelota : pelotas) {
            pauseX.add(pelota.getMovX());
            pauseY.add(pelota.getMovY());
            pelota.setMovX(0);
            pelota.setMovY(0);
        }
    }

    @Override
    public void mousePressed(MouseEvent arg0) {
    }

    @Override
    public void mouseReleased(MouseEvent arg0) {
    }

    /**
     *  Método para actualizar el usuario, lo borra y vuelve a añadirlo con los cambios
     */
    private void actualizarUsuario() {

        for (Usuario user : usuarios) {
            if (user.getNombre().equals(usuario.getNombre())) {
                usuarios.remove(user);
                usuarios.add(usuario);
                break;
            }
        }

    }
    // Función para mostrar el cursor
       /* public void showMouse() {
            Cursor defaultCursor = Cursor.getDefaultCursor();
            Toolkit toolkit = Toolkit.getDefaultToolkit();
            toolkit.getSystemEventQueue().getMostRecentEventTime();  // Solución de tiempo de ejecución para actualizar el cursor
            toolkit.getSystemEventQueue().postEvent(new CursorEvent(defaultCursor, toolkit.getSystemEventQueue().getMostRecentEventTime(), 0, 0, 0, null, 0));
        }*/

    /**
     *  Métodos del manejo de eventos de teclas
     */

    @Override
    public void keyReleased(KeyEvent e) {
        // Cuando se suelten las teclas de direccion derecha e izda
        if (e.getKeyCode() == KeyEvent.VK_LEFT) {
            leftKeyPressed = false;
        }
        if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
            rightKeyPressed = false;
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }

    // Movimiento raqueta con el teclado
    @Override
    public void keyPressed(KeyEvent e) {
        if (raqueta.getCoordX() < 0)
            raqueta.setCoordX(0);
        if (raqueta.getCoordX() + Raqueta.RACKET_W >= panelW)
            raqueta.setCoordX(panelW - Raqueta.RACKET_W);

        if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
            rightKeyPressed = true;
        }

        if (e.getKeyCode() == KeyEvent.VK_LEFT) {
            leftKeyPressed = true;
        }
        int keyCode = e.getKeyCode();
        if (keyCode == KeyEvent.VK_ESCAPE) {
            pauseX.removeAll(pauseX);
            pauseY.removeAll(pauseY);
            isGamePaused = true;
        }

        if (e.getKeyCode() == KeyEvent.VK_SPACE) { //para que la pelota se suelte con la tecla espacio

            for (Pelota pel : pelotas) {
                if (pel.getMovX() == 0 && pel.getMovY() == 0) {
                    pel.setMovX(random.nextDouble() - 0.5);
                    pel.setMovY(-getVelocidadPorDificultad());
                    break;
                }
            }

            if (this.startTime == 0) {
                this.startTime = System.currentTimeMillis();
            }
        }
    }


    /**
     *  Generación de los bloques en función del nivel en el que te encuentras
     *  También se generan los potenciadores
     */
    private void generarBloques() {
        int[][] constBloques = null;
        switch (level) {
            case 1:
                constBloques = nivel1;
                break;
            case 2:
                constBloques = nivel2;
                break;
            case 3:
                constBloques = nivel3;
                break;
            case 4:
                constBloques = nivel4;
                break;
            case 5:
                constBloques = nivel5;
                break;
            case 6:
                constBloques = nivel6;
                break;
            case 7:
                constBloques = nivel7;
                break;
            case 8:
                constBloques = nivel8;
                break;
            case 9:
                constBloques = nivel9;
                break;
            default:
                break;
        }
        if (constBloques != null) {
            this.ladrillos = new ArrayList<Ladrillo>();
            Ladrillo.Immortales = 0;
            Ladrillo ladrillo = new Ladrillo(0, Ladrillo.posYinicial, 1, ANCHO, ALTO, modeloAjustes); //Inicializamos un ladrillo para que se calcule BlqHeight y BlqWidth
            for (int x = 0; x < constBloques.length; x++) {
                for (int y = 0; y < constBloques[x].length; y++) {
                    if (constBloques[x][y] != 0) {
                        this.ladrillos.add(new Ladrillo((Ladrillo.BlqWidth * y), (Ladrillo.BlqHeight * x) + Ladrillo.posYinicial, constBloques[x][y], ANCHO, ALTO, modeloAjustes));
                    }
                    if (constBloques[x][y] < 0) {
                        Ladrillo.Immortales++;
                    }
                }
            }
            random = new Random();
            randomPremios = new Random();
            int number = 0;
            int premio = 0;
            for (int x = 0; x < ladrillos.size() / 3; x++) {
                number = Math.abs(random.nextInt() % ladrillos.size());
                Ladrillo ladrilloPremiado = ladrillos.get(number);
                if (ladrilloPremiado.getLifes() > 0) {
                    premio = Math.abs(randomPremios.nextInt() % 5) + 1;
                    ladrilloPremiado.setPremio(premio);
                }
            }
        }
    }
}
package arkanoid;

import modelos.ModeloAjustes;
import premios.*;

import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.event.MouseInputListener;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.io.*;
import java.sql.Time;
import java.util.ArrayList;
import java.util.Random;
import javax.sound.sampled.*;
import java.awt.event.WindowEvent;


public class Juego extends JPanel implements MouseInputListener, KeyListener, Runnable {


    private static final long serialVersionUID = 1L;

    //--------------- Valores constantes ---------------

    /**
     * La anchura de la ventana principal
     */
    public static final int FRAME_W = 410; //el valor inicial es 277, un buen valor 410

    /**
     * La altura de la ventana principal
     */
    public static final int FRAME_H = 675; //el valor inicial es 450, un buen valor 675

    /**
     * El número de imágenes por segundo. Puede aumentarse
     * o disminuirse para acelerar o ralentizar, respectivamente,
     * la velocidad del juego.
     */
    public static final int FPS = 60;

    /**
     * El tiempo que debe esperarse tras cada cambio de posición
     * de la bola
     */
    public static int WAIT_TIME = 1000 / FPS;

    //--------------- Atributos ---------------

    /**
     * Anchura de la zona interior de la ventana en la que se mueve la pelota
     */
    public int panelW;

    /**
     * Altura de la zona interior de la ventana en la que se mueve la pelota
     */
    public int panelH;

    /**
     * ArrayList contenedor de las pelotas
     */
    private ArrayList<Pelota> pelotas = new ArrayList<Pelota>();

    private ArrayList<Premio> premios = new ArrayList<Premio>();

    public Raqueta raqueta;

    public boolean victoria = false;

    private ArrayList<Object> pauseX = new ArrayList<Object>();

    private ArrayList<Object> pauseY = new ArrayList<Object>();

    private ArrayList<Ladrillo> ladrillos = null;

    private ArrayList<Time> timeLevels = new ArrayList<Time>();


    private long startTime = 0;

    private long finalTime = 0;

    public int level = 1;

    public int numLevels = 9;

    private int vidas = 3;

    private int timeNextLevel = 0;

    public static int puntuacion = 0;

    public Image image = null;

    private Image fondoVidas = null;

    private Random random;

    private Random randomPremios;

    // variables para manejar el teclado

    private boolean leftKeyPressed = false;

    private boolean rightKeyPressed = false;

    private JFrame frame;

    private boolean isGamePaused = false;
    private ModeloAjustes modeloAjustes;
    private Usuario usuario;
    private ArrayList<Usuario> usuarios = new ArrayList<>();
    private String archivo = "Usuarios.dat";
    public Juego(Usuario usuario, ArrayList<Usuario> usuarios){
        this.usuario = usuario;
        this.usuarios = usuarios;

    }


    @Override
    public void run() {
        BufferedImage img = null;
        frame = new JFrame("Bloockcrusher");
        Pelota pelota = new Pelota(0, 0, FRAME_W, FRAME_H);
        try {
            InputStream imgStream = getClass().getResourceAsStream("/imagenes/corazon.png");
            img = ImageIO.read(imgStream);
        } catch (IOException e) {
        }
        if (img != null) {
            Image dimg = img.getScaledInstance(Pelota.BW, Pelota.BH, Image.SCALE_SMOOTH);
            this.fondoVidas = dimg;
        }
        iniciarJuego();
    }

    public void setImage(String img) {
        this.image = new ImageIcon(this.getClass().getResource(img)).getImage();
    }

    //Creamos nueva función setImage que tenga como parámetro un objeto de tipo Image para facilitar los reescalados
    public void setImage(Image img) {
        this.image = img;
    }

    public void setLevel(int level) {
        this.level = level;
        this.numLevels = level;
    }

    public void setModelo(modelos.ModeloAjustes modeloAjustes) {
        this.modeloAjustes = modeloAjustes;
    }



    public void iniciarJuego() {
        // Crear una instancia de este panel de juego
        Juego panel = this;

        // Crear archivos necesarios para el juego
        try {
            panel.crearFicheros();
        } catch (IOException e) {
            e.printStackTrace();
        }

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

    private void configurarVentana() {
        // Ocultar el ratón dentro de la ventana
        hideMouse(frame);

        // Configurar propiedades de la ventana
        frame.setResizable(false);
        frame.setSize(FRAME_W, FRAME_H);
        Dimension screenResolution = Toolkit.getDefaultToolkit().getScreenSize();
        frame.setLocation((screenResolution.width - FRAME_W) / 2, (screenResolution.height - FRAME_H) / 2);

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
        panel.raqueta = new Raqueta(FRAME_W / 2 - Raqueta.RACKET_W / 2, 0, FRAME_W, FRAME_H);

        // Agregar listeners de ratón y teclado
        panel.addMouseMotionListener(panel);
        panel.addMouseListener(panel);
        frame.addKeyListener(panel);
    }





    public void crearFicheros() throws IOException {
        String[] directorios = {"sonidos"};
        String[][] archivos = {
                {"weak_ball.mp3", "click.mp3", "fondo1.mp3", "fondo2.mp3", "fondo3.mp3", "fondo4.mp3", "fondo5.mp3", "fondo5.mp3", "fondo6.mp3", "fondo7.mp3", "fondo8.mp3", "fondo9.mp3"}
        };

        for (int i = 0; i < directorios.length; i++) {
            crearDirectorioConArchivos(directorios[i], archivos[i]);
        }
    }

    private void crearDirectorioConArchivos(String directorio, String[] archivos) throws IOException {
        File dir = new File("\\UDP\\Arkanoid\\" + directorio);
        dir.mkdirs();
        dir.setWritable(true);

        for (String archivo : archivos) {
            crearArchivo(dir, archivo);
        }
    }

    private void crearArchivo(File directorio, String nombreArchivo) throws IOException {
        File archivoDestino = new File(directorio, nombreArchivo);
        try (InputStream is = this.getClass().getResourceAsStream("/" + directorio.getName() + "/" + nombreArchivo);
             FileOutputStream fos = new FileOutputStream(archivoDestino)) {

            if (is == null) {
                throw new IOException("Recurso no encontrado: " + nombreArchivo);
            }

            byte[] buffer = new byte[512 * 1024];
            int bytesRead;
            while ((bytesRead = is.read(buffer)) != -1) {
                fos.write(buffer, 0, bytesRead);
            }
        }
    }







    @SuppressWarnings("deprecation")
    public void paint(Graphics gr) {
        prepararPanel();
        if (this.vidas < 0 && !victoria) {
            mostrarGameOver(gr);
        } else {
            actualizarComponentes(gr);
        }
    }

    private void prepararPanel() {
        Dimension d = getSize();
        panelW = d.width;
        panelH = d.height;

        if (this.raqueta == null) {
            raqueta = new Raqueta(FRAME_W / 2 - Raqueta.RACKET_W / 2, 0, FRAME_W, FRAME_H);
        }
    }

    private void mostrarGameOver(Graphics gr) {
        gr.setColor(Color.black);
        gr.fillRect(0, 0, panelW, panelH);
        this.setImage("/imagenes/Game-over-Transparent-Image.png");
        gr.drawImage(image, (panelW - image.getWidth(null)) / 2, 20, null);

        Font alerta = new Font("Sans Serif", Font.BOLD, 30);
        gr.setFont(alerta);
        gr.setColor(Color.red);
        String mensaje = "GAME OVER...";
        actualizarMejorPuntuacion();
        int alturaTexto = 20 + image.getHeight(null) + 20;
        dibujarTextoCentrado(gr, mensaje, alturaTexto);

        mostrarPuntuacion(gr, alturaTexto);
    }

    private void actualizarMejorPuntuacion() {
        if (usuario.mejorPuntuacion < puntuacion) {
            usuario.mejorPuntuacion = puntuacion;
        }
        actualizarUsuario();
        serializarUsuarios(usuarios, archivo);
    }

    private void mostrarPuntuacion(Graphics gr, int alturaInicial) {
        Font alerta = new Font("Sans Serif", Font.BOLD, 20);
        gr.setFont(alerta);
        gr.setColor(Color.white);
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

        gr.setColor(Color.white);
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
            pelotas.add(new Pelota(raqueta.getCoordX() + Raqueta.RACKET_W / 2 - Pelota.BW / 2, raqueta.getCoordY() - Raqueta.RACKET_H, FRAME_W, FRAME_H));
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
        gr.setColor(Color.black);
        gr.fillRect(0, raqueta.getCoordY() + Raqueta.RACKET_H, panelW, raqueta.getCoordY() + Raqueta.RACKET_H);
        gr.fillRect(0, 0, panelW, 60 - Ladrillo.BlqWidth);

        for (int x = 0; x < vidas; x++) {
            gr.drawImage(fondoVidas, 10 + (x * (Pelota.BW + 2)), 15 - (Pelota.BH / 2), null);
        }

        gr.setColor(Color.white);
        Font contador = new Font("Sans Serif", Font.BOLD, 13);
        gr.setFont(contador);
        gr.drawString("Score: " + puntuacion, (panelW - (gr.getFontMetrics().stringWidth("Score: " + puntuacion)) - 10), (FRAME_H - panelH - 10) - (gr.getFontMetrics().getHeight() / 2));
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
        gr.setColor(Color.RED);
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
        this.setImage("/imagenes/imagen_victoria.jpeg");
        gr.drawImage(image, (panelW - image.getWidth(null)) / 2, 0, null);

        gr.setColor(Color.white);
        Font alerta = new Font("Sans Serif", Font.BOLD, 30);
        gr.setFont(alerta);
        int alturaTexto = 20 + image.getHeight(null) + 20;
        String mensaje = "YOU WIN!!";
        dibujarTextoCentrado(gr, mensaje, alturaTexto);
    }

    private void dibujarTextoCentrado(Graphics gr, String texto, int y) {
        gr.drawString(texto, this.getWidth() / 2 - gr.getFontMetrics().stringWidth(texto) / 2, y);
    }






    private Clip clipMusica;

    // Método para reproducir música
    public void reproducirMusica(String nombreArchivo) {
        try {
            // Cargar el archivo de audio desde la carpeta "sonidos"
            File archivoMusica = new File("sonidos/" + nombreArchivo);
            AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(archivoMusica);
            clipMusica = AudioSystem.getClip();
            clipMusica.open(audioInputStream);

            // Reproducir la música de fondo en bucle
            clipMusica.loop(Clip.LOOP_CONTINUOUSLY);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Método para detener la reproducción de música
    public void detenerMusica() {
        if (clipMusica != null && clipMusica.isRunning()) {
            clipMusica.stop();
            clipMusica.close(); // Cerrar el clip para liberar recursos
        }
    }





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
                    guardarTiempoNivel();
                    break;
                }
            } else {
                if (!manejarPausa()) return 0;
            }
        }

        prepararSiguienteNivel();
        detenerMusica();

        return 0;
    }

    private void cargarImagenNivel() throws IOException {
        BufferedImage img = null;
        try {
            InputStream imgStream = getClass().getResourceAsStream("../imagenes/nivel" + this.level + ".png");
            img = ImageIO.read(imgStream);
        } catch (IOException e) {
            // Manejo de excepciones
        }
        if (img != null) {
            Image dimg = img.getScaledInstance(FRAME_W, FRAME_H, Image.SCALE_SMOOTH);
            setImage(dimg);
        }
    }

    private void reproducirMusicaNivel() {
        String nombreMusica = "MusicaNivel" + this.level + ".wav";
        reproducirMusica(nombreMusica);
    }

    private void manejarEntrada() {
        if (leftKeyPressed) {
            raqueta.moverIzda();
            for (Pelota pel : pelotas) {
                if (pel.getMovX() == 0 && pel.getMovY() == 0) {
                    pel.setCoordX(raqueta.getCoordX() + Raqueta.RACKET_W / 2 - Pelota.BW / 2);
                }
            }
        }
        if (rightKeyPressed) {
            raqueta.moverDcha();
            for (Pelota pel : pelotas) {
                if (pel.getMovX() == 0 && pel.getMovY() == 0) {
                    pel.setCoordX(raqueta.getCoordX() + Raqueta.RACKET_W / 2 - Pelota.BW / 2);
                }
            }
        }
    }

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
        return (pel.getCoordX() + Pelota.BW >= raqueta.getCoordX()) &&
                (pel.getCoordX() <= raqueta.getCoordX() + Raqueta.RACKET_W) &&
                (pel.getCoordY() + Pelota.BH >= raqueta.getCoordY()) &&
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

    private void generarPremio(Ladrillo ladrillo) {
        int coordX = ladrillo.getCoordX() + Ladrillo.BlqWidth / 2;
        int coordY = ladrillo.getCoordY();
        switch (ladrillo.getPremio()) {
            case 1: premios.add(new Expansor(coordX - Expansor.PW / 2, coordY)); break;
            case 2: premios.add(new MasPelotas(coordX - MasPelotas.BW / 2, coordY)); break;
            case 3: premios.add(new Reductor(coordX - Reductor.PW / 2, coordY)); break;
            case 4: premios.add(new Acelerador(coordX - Acelerador.PW / 2, coordY)); break;
            case 5: premios.add(new Freno(coordX - Freno.PW / 2, coordY)); break;
            default: break;
        }
    }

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

    private void aplicarPremio(Premio premio) {
        if (premio instanceof Expansor) {
            raqueta.ampliar();
        } else if (premio instanceof MasPelotas) {
            pelotas.add(new Pelota(raqueta.getCoordX() + Raqueta.RACKET_W / 2 - Pelota.BW / 2, raqueta.getCoordY() - Raqueta.RACKET_H, FRAME_W, FRAME_H));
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
            frame.dispose();
            return false;
        }
    }

    private void restaurarMovimientoPelotas() {
        for (int i = 0; i < pelotas.size(); i++) {
            pelotas.get(i).setMovX(Float.parseFloat(pauseX.get(i).toString()));
            pelotas.get(i).setMovY(Float.parseFloat(pauseY.get(i).toString()));
        }
    }

    private void prepararSiguienteNivel() {
        premios.clear();
        Raqueta.RACKET_W = 50;
        raqueta = new Raqueta(FRAME_W / 2 - Raqueta.RACKET_W / 2, 0, FRAME_W, FRAME_H);

        if (this.level < this.numLevels && this.vidas >= 0) {
            esperarSiguienteNivel();
            inicializarNuevoNivel();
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
                // Manejo de excepciones
            }
        }
    }

    private void inicializarNuevoNivel() {
        this.pelotas.clear();
        this.pelotas.add(new Pelota(raqueta.getCoordX() + Raqueta.RACKET_W / 2 - Pelota.BW / 2, raqueta.getCoordY() - Raqueta.RACKET_H, FRAME_W, FRAME_H));
        this.level += 1;
        this.ladrillos = null;
        try {
            this.playGame();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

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
                pel.setCoordX(evt.getX() - Pelota.BW / 2);
                if (raqueta.getCoordX() <= 0) pel.setCoordX(Raqueta.RACKET_W / 2 - Pelota.BW / 2);
                if (raqueta.getCoordX() + Raqueta.RACKET_W >= panelW)
                    pel.setCoordX(panelW - Raqueta.RACKET_W / 2 - Pelota.BW / 2);
            } else if (pel.isDown()) {
                if (pel.getCoordY() > (raqueta.getCoordY() + Raqueta.RACKET_H)) {
                    pelotas.remove(cont);
                    if (pelotas.isEmpty()) {
                        this.vidas--;
                    }
                    if (vidas >= 0 && pelotas.isEmpty()) {
                        pelotas.add(new Pelota(raqueta.getCoordX() + Raqueta.RACKET_W / 2 - Pelota.BW / 2, raqueta.getCoordY() - Raqueta.RACKET_H, FRAME_W, FRAME_H));
                    }
                    break;
                }
                if (((pel.getCoordX() + Pelota.BW) >= raqueta.getCoordX()) && (pel.getCoordX() <= raqueta.getCoordX() + Raqueta.RACKET_W) && ((pel.getCoordY() + Pelota.BH) >= raqueta.getCoordY()) && (pel.getCoordY() < (raqueta.getCoordY() + Raqueta.RACKET_H))) {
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
                pel.setMovX(0.0);
                pel.setMovY(-getVelocidadPorDificultad());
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

    private void actualizarUsuario(){

        for (Usuario user : usuarios) {
            if (user.getNombre().equals(usuario.getNombre())) {
                usuarios.remove(user);
                usuarios.add(usuario);
                break;
            }
        }

    }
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

    private static void hideMouse(JFrame frame) {
        BufferedImage emptyImg = new BufferedImage(1, 1, BufferedImage.TYPE_INT_ARGB);
        emptyImg.setRGB(0, 0, 0xFFFFFF);
        Cursor myCursor = Toolkit.getDefaultToolkit().
                createCustomCursor(emptyImg, new Point(0, 0), "invisible");
        frame.setCursor(myCursor);
    }
    // Función para mostrar el cursor
       /* public void showMouse() {
            Cursor defaultCursor = Cursor.getDefaultCursor();
            Toolkit toolkit = Toolkit.getDefaultToolkit();
            toolkit.getSystemEventQueue().getMostRecentEventTime();  // Solución de tiempo de ejecución para actualizar el cursor
            toolkit.getSystemEventQueue().postEvent(new CursorEvent(defaultCursor, toolkit.getSystemEventQueue().getMostRecentEventTime(), 0, 0, 0, null, 0));
        }*/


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
        if (raqueta.getCoordX() < 0) raqueta.setCoordX(0);
        if (raqueta.getCoordX() + Raqueta.RACKET_W >= panelW)
            raqueta.setCoordX(panelW - Raqueta.RACKET_W);

        if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
            rightKeyPressed = true;
        }

        if (e.getKeyCode() == KeyEvent.VK_LEFT) {
            leftKeyPressed = true;
        }
        ;
        int keyCode = e.getKeyCode();
        if (keyCode == KeyEvent.VK_ESCAPE) {
            pauseX.removeAll(pauseX);
            pauseY.removeAll(pauseY);
            isGamePaused = true;
        }

        if (e.getKeyCode() == KeyEvent.VK_SPACE) { //para que la pelota se suelte con la tecla espacio

            for (Pelota pel : pelotas) {
                if (pel.getMovX() == 0 && pel.getMovY() == 0) {
                    pel.setMovX(0.0);
                    pel.setMovY(-getVelocidadPorDificultad());
                }

            }

            if (this.startTime == 0) {
                this.startTime = System.currentTimeMillis();
            }
        }
    }


    private void generarBloques() {
        int constBloques[][] = null;
        switch (level) {
            case 1:
                constBloques = new int[][]{
                        /*{0,0,0,0,0,0,0,0,0},
                        {0,0,0,0,0,0,0,0,0},
                        {0,0,0,0,0,0,0,0,0},
        {0,0,0,0,0,0,1,0,0}
                        */
                        {0, 1, 1, 1, 1, 1, 1, 1, 0},
                        {0, 1, 1, 1, 1, 1, 1, 1, 0},
                        {0, 0, 0, 0, 0, 0, 0, 0, 0},
                        {0, 1, 1, 1, 1, 1, 1, 1, 0},
                        {0, 1, 1, 1, 1, 1, 1, 1, 0}

                };
                break;
            case 2:
                constBloques = new int[][]{
                        {0, 1, 1, 1, 0, 1, 1, 1, 0},
                        {0, 0, 0, 0, 0, 0, 0, 0, 0},
                        {0, 0, 2, 0, 0, 0, 2, 0, 0},
                        {0, 0, 0, 0, 0, 0, 0, 0, 0},
                        {0, 0, 0, 0, 2, 0, 0, 0, 0},
                        {0, 0, 1, 0, 0, 0, 1, 0, 0},
                        {0, 0, 1, 1, 1, 1, 1, 0, 0},
                        {0, 0, 0, 0, 0, 0, 0, 0, 0}
                };
                break;
            case 3:
                constBloques = new int[][]{
                        {3, 0, 3, 0, 3, 0, 3, 0, 3},
                        {3, 0, 3, 0, 3, 0, 3, 0, 3},
                        {3, 0, 3, 0, 3, 0, 3, 0, 3},
                        {3, 0, 3, 0, 3, 0, 3, 0, 3},
                        {3, 0, 3, 0, 3, 0, 3, 0, 3},
                        {3, 0, 3, 0, 3, 0, 3, 0, 3},
                        {3, 0, 3, 0, 3, 0, 3, 0, 3},
                        {3, 0, 3, 0, 3, 0, 3, 0, 3},
                        {3, 0, 3, 0, 3, 0, 3, 0, 3}
                };
                break;
            case 4:
                constBloques = new int[][]{
                        {0, 0, 0, 2, 2, 2, 0, 0, 0},
                        {0, 2, 2, 2, 4, 2, 2, 2, 0},
                        {2, 2, 2, 2, 2, 2, 2, 2, 2},
                        {0, 0, 0, 0, 0, 0, 0, 0, 0},
                        {0, 0, 0, 0, 0, 0, 0, 0, 0},
                        {0, 0, 0, 0, 0, 0, 0, 0, 0},
                        {-1, -1, -1, 3, 3, 3, -1, -1, -1},
                        {0, 0, 0, 1, 1, 1, 0, 0, 0},
                        {0, 0, 0, 1, 1, 1, 0, 0, 0},
                        {0, 0, 0, 1, 1, 1, 0, 0, 0}
                };
                break;
            case 5:
                constBloques = new int[][]{
                        {0, 0, 0, 0, 0, 0, 0, 0, 0},
                        {0, 0, 0, 5, 5, 5, 0, 0, 0},
                        {0, 0, 5, 0, 0, 0, 5, 0, 0},
                        {0, 0, 5, 0, 4, 0, 5, 0, 0},
                        {0, 0, 5, 0, 0, 0, 5, 0, 0},
                        {0, 0, 0, 5, 5, 5, 0, 0, 0},
                        {0, 0, 0, 0, 0, 0, 0, 0, 0},
                        {0, 0, 0, 0, 0, 0, 0, 0, 0},
                        {1, 2, 3, 4, 5, 4, 3, 2, 1},
                        {2, 2, 2, 2, 2, 2, 2, 2, 2},
                        {2, 2, 2, 2, 2, 2, 2, 2, 2}
                };
                break;
            case 6:
                constBloques = new int[][]{
                        {4, 0, 0, 0, -1, 0, 0, 0, 4},
                        {0, 5, 0, 0, -1, 0, 0, 5, 0},
                        {0, 0, 4, 0, -1, 0, 4, 0, 0},
                        {0, 0, 0, 3, -1, 3, 0, 0, 0},
                        {0, 0, 4, 0, -1, 0, 4, 0, 0},
                        {0, 5, 0, 0, -1, 0, 0, 5, 0},
                        {6, 0, 0, 0, -1, 0, 0, 0, 6},
                        {0, 5, 0, 0, -1, 0, 0, 5, 0},
                        {0, 0, 4, 0, -1, 0, 4, 0, 0},
                        {0, 0, 0, 3, -1, 3, 0, 0, 0},
                        {0, 0, 4, 0, -1, 0, 4, 0, 0},
                        {0, 5, 0, 0, -1, 0, 0, 5, 0},
                        {6, 0, 0, 0, -1, 0, 0, 0, 6}
                };
                break;
            case 7:
                constBloques = new int[][]{
                        {2, 0, 0, 0, 3, 0, 0, 0, 2},
                        {0, 2, 0, 0, 3, 0, 0, 2, 0},
                        {0, 0, 2, 0, 3, 0, 2, 0, 0},
                        {0, 0, 0, 2, 3, 2, 0, 0, 0},
                        {5, 5, 5, 5, 7, 5, 5, 5, 5},
                        {0, 0, 0, 2, 3, 2, 0, 0, 0},
                        {0, 0, 2, 0, 3, 0, 2, 0, 0},
                        {0, 2, 0, 0, 3, 0, 0, 2, 0},
                        {2, 0, 0, 0, 3, 0, 0, 0, 2}
                };
                break;
            case 8:
                constBloques = new int[][]{
                        {0, 0, 0, 0, 3, 0, 0, 0, 0},
                        {0, 0, 0, 3, 4, 3, 0, 0, 0},
                        {0, 0, 3, 4, 6, 4, 3, 0, 0},
                        {0, 3, 4, 6, 8, 6, 4, 3, 0},
                        {0, 0, 3, 4, 6, 4, 3, 0, 0},
                        {-1, 0, 0, 3, 4, 3, 0, 0, -1},
                        {-1, -1, 0, 0, 3, 0, 0, -1, -1},
                        {-1, 0, 0, 3, 4, 3, 0, 0, -1},
                        {0, 0, 3, 4, 6, 4, 3, 0, 0},
                        {0, 3, 4, 6, 8, 6, 4, 3, 0},
                        {0, 0, 3, 4, 6, 4, 3, 0, 0},
                        {0, 0, 0, 3, 4, 3, 0, 0, 0},
                        {0, 0, 0, 0, 3, 0, 0, 0, 0}
                };
                break;
            case 9:
                constBloques = new int[][]{
                        {0, 0, 8, 7, 8, 7, 8, 7, 8},
                        {0, 0, 7, 8, 7, 8, 7, 8, 7},
                        {0, -1, -1, -1, -1, -1, -1, -1, 0},
                        {0, 0, 0, 0, 0, 0, 0, 0, 0},
                        {-1, -1, -1, -1, -1, -1, -1, -1, 2},
                        {2, 2, 2, 2, 2, 2, 2, 2, 2}
                };
                break;
            default:
                break;
        }
        if (constBloques != null) {
            this.ladrillos = new ArrayList<Ladrillo>();
            Ladrillo.Immortales = 0;
            Ladrillo ladrillo = new Ladrillo(0, Ladrillo.posYinicial, 1, FRAME_W, FRAME_H, modeloAjustes); //Inicializamos un ladrillo para que se calcule BlqHeight y BlqWidth
            for (int x = 0; x < constBloques.length; x++) {
                for (int y = 0; y < constBloques[x].length; y++) {
                    if (constBloques[x][y] != 0) {
                        this.ladrillos.add(new Ladrillo((Ladrillo.BlqWidth * y), (Ladrillo.BlqHeight * x) + Ladrillo.posYinicial, constBloques[x][y], FRAME_W, FRAME_H, modeloAjustes));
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
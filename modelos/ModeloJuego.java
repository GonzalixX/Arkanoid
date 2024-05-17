package modelos;

import arkanoid.Usuario;
import premios.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Random;

public class ModeloJuego {
    public static final int ancho = 410;
    public static final int alto = 675;
    public static final int FPS = 50;
    public static final int WAIT_TIME = 1000 / FPS;

    private ArrayList<Pelota> pelotas;
    private ArrayList<Premio> premios;
    private Raqueta raqueta;
    private ArrayList<Ladrillo> ladrillos;
    private boolean victory;
    private long startTime;
    private long finalTime;
    private int level;
    private int numLevels;
    private int lifes;
    private static int puntuacion;
    private Usuario usuario;
    private ArrayList<Usuario> usuarios;
    private Random random;
    private Random randomPremios;

    public ModeloJuego(Usuario usuario, ArrayList<Usuario> usuarios) {
        this.usuario = usuario;
        this.usuarios = usuarios;
        this.pelotas = new ArrayList<>();
        this.premios = new ArrayList<>();
        this.ladrillos = new ArrayList<>();
        this.random = new Random();
        this.randomPremios = new Random();
        this.level = 1;
        this.numLevels = 9;
        this.lifes = 3;
        initializeGame();
    }

    // Initialization methods
    private void initializeGame() {
        raqueta = new Raqueta(ancho / 2 - Raqueta.RACKET_W / 2, alto - Raqueta.RACKET_H * 5, ancho, alto);
        addNewPelota();
    }

    private void resetLevel() {
        pelotas.clear();
        premios.clear();
        ladrillos.clear();
        raqueta.setCoordX(ancho / 2 - Raqueta.RACKET_W / 2);
        addNewPelota();
    }

    private void addNewPelota() {
        pelotas.add(new Pelota(raqueta.getCoordX() + Raqueta.RACKET_W / 2 - Pelota.BW / 2, raqueta.getCoordY() - Raqueta.RACKET_H, ancho, alto));
    }

    // Game state update methods
    public void updateGameState() {
        movePelotas();
        checkCollisions();
        movePremios();
        checkVictory();
    }

    private void movePelotas() {
        for (Pelota pelota : pelotas) {
            try{ pelota.move(ancho, alto);}
            catch(Exception e){
                e.printStackTrace();            }
        }
    }

    private void checkCollisions() {
        for (Pelota pelota : pelotas) {
            checkRaquetaCollision(pelota);
            checkLadrilloCollision(pelota);
        }
    }

    private void checkRaquetaCollision(Pelota pelota) {
        if (pelota.getBounds().intersects(raqueta.getBounds())) {
            pelota.handleRaquetaCollision(raqueta);
        }
    }

    private void checkLadrilloCollision(Pelota pelota) {
        for (Ladrillo ladrillo : ladrillos) {
            if (pelota.getBounds().intersects(ladrillo.getBounds())) {
                pelota.handleLadrilloCollision(ladrillo);
                ladrillos.remove(ladrillo);
                puntuacion += ladrillo.getPuntos();
                break;
            }
        }
    }

    private void movePremios() {
        for (Premio premio : premios) {
            premio.mover();
            if (premio.getBounds().intersects(raqueta.getBounds())) {
                premio.activarEfecto(this);
                premios.remove(premio);
                break;
            }
        }
    }

    private void checkVictory() {
        if (ladrillos.isEmpty()) {
            level++;
            if (level > numLevels) {
                victory = true;
            } else {
                resetLevel();
            }
        }
    }

    // User interaction methods
    public void moveRaquetaLeft() {
        raqueta.moverIzda();
    }

    public void moveRaquetaRight() {
        raqueta.moverDcha();
    }

    public void startPelotaMovement() {
        for (Pelota pelota : pelotas) {
            if (pelota.getMovX() == 0 && pelota.getMovY() == 0) {
                pelota.setMovX(0.0);
                pelota.setMovY(-3.0);
            }
        }
        if (startTime == 0) {
            startTime = System.currentTimeMillis();
        }
    }

    // Getters and setters for various fields
    public int getLifes() {
        return lifes;
    }

    public void setLifes(int lifes) {
        this.lifes = lifes;
    }

    public boolean isVictory() {
        return victory;
    }

    public void setVictory(boolean victory) {
        this.victory = victory;
    }

    public static int getPuntuacion() {
        return puntuacion;
    }

    public static void setPuntuacion(int puntuacion) {
        GameModel.puntuacion = puntuacion;
    }

    public Raqueta getRaqueta() {
        return raqueta;
    }

    public void setRaqueta(Raqueta raqueta) {
        this.raqueta = raqueta;
    }

    public ArrayList<Pelota> getPelotas() {
        return pelotas;
    }

    public void setPelotas(ArrayList<Pelota> pelotas) {
        this.pelotas = pelotas;
    }

    public ArrayList<Ladrillo> getLadrillos() {
        return ladrillos;
    }

    public void setLadrillos(ArrayList<Ladrillo> ladrillos) {
        this.ladrillos = ladrillos;
    }

    public ArrayList<Premio> getPremios() {
        return premios;
    }

    public void setPremios(ArrayList<Premio> premios) {
        this.premios = premios;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public int getNumLevels() {
        return numLevels;
    }

    public void setNumLevels(int numLevels) {
        this.numLevels = numLevels;
    }

    public long getStartTime() {
        return startTime;
    }

    public void setStartTime(long startTime) {
        this.startTime = startTime;
    }

    public long getFinalTime() {
        return finalTime;
    }

    public void setFinalTime(long finalTime) {
        this.finalTime = finalTime;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public ArrayList<Usuario> getUsuarios() {
        return usuarios;
    }

    public void setUsuarios(ArrayList<Usuario> usuarios) {
        this.usuarios = usuarios;
    }
}


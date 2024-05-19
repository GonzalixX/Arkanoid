package JuegoMVC;

import JuegoMVC.ModeloJuego;
import JuegoMVC.VistaJuego;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class ControladorJuego implements KeyListener {
    private ModeloJuego model;
    private VistaJuego view;

    public ControladorJuego(ModeloJuego model, VistaJuego view) {
        this.model = model;
        this.view = view;
        this.view.addKeyListener(this);
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int keyCode = e.getKeyCode();
        switch (keyCode) {
            case KeyEvent.VK_LEFT:
                model.moveRaquetaLeft();
                break;
            case KeyEvent.VK_RIGHT:
                model.moveRaquetaRight();
                break;
            case KeyEvent.VK_SPACE:
                //model.launchBall();
                break;
            case KeyEvent.VK_ESCAPE:
                //model.togglePause();
                break;
            // Handle other key events if needed
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
    }

    @Override
    public void keyTyped(KeyEvent e) {
        // This method can be used to handle key typed events
        // Not implemented in this example
    }
}


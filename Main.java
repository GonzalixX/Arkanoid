import controladores.InicioSesion;

import javax.swing.*;


public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                InicioSesion controlador = new InicioSesion();
                controlador.iniciarControlador();
            }
        });
    }
}
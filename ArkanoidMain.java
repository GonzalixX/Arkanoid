import Controlers.InicioSesion;
import modelos.ModeloInicio;

import javax.swing.*;


public class ArkanoidMain {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {

                InicioSesion controlador = new InicioSesion();
                controlador.iniciarControlador(new ModeloInicio());
            }
        });
    }
}
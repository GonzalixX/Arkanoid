import Controlers.MenuBienvenida;
import modelos.ModeloAjustes;

import javax.swing.*;


public class ArkanoidMain {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                MenuBienvenida controlador = new MenuBienvenida();
                controlador.iniciarControlador(new ModeloAjustes(true, 1, false, false));
            }
        });
    }
}

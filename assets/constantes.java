package assets;

import java.awt.*;

public final class constantes {

    // TITULO DEL JUEGO
    public static final String TITULO = "BloockBraker";
    // CONSTANTES DE LA PANTALLA
    public static final int ANCHO = 410;
    public static final int ALTO = 675;
    // PANTALLAS JUEGO
    public static final int x_EMPIEZA_CONTENIDO = 80;
    public static final int x_EMPIEZA_SEGUNDA_COLUMNA = 210;
    // CONSTANTES DE LOS BOTONES
    public static final int ANCHO_BOTON_GRANDE = 240;
    public static final int ALTO_BOTON_GRANDE = 30;
    public static final int longitud_BOTON_AJUSTES = 110;
    public static final int ANCHO_BOTON_SALIR = 170;
    public static final int x_BOTON_SALIR = 115;
    public static final int y_BOTON_SALIR = 600;
    public static final int SIZE_BOTON_NIVEL = 50;
    // CONTANSTES DE LAS IMAGENES
    public static final int ANCHO_LOGO = 400;
    public static final int ALTO_LOGO = 246;
    public static final int x_EMPIEZA_IMAGEN = 0;
    public static final int y_EMPIEZA_IMAGEN = 30;
    // CONSTANTES DE LOS LOGOS GRANDES
    public static final int ANCHO_LOGO_GRANDE = 200;
    public static final int ALTO_LOGO_GRANDE = 200;
    public static final int x_EMPIEZA_LOGO_GRANDE = 100;
    public static final int y_EMPIEZA_LOGO_GRANDE = 30;
    // COLORES
    public static final Color DARK_BLUE = new Color(0, 0, 50);
    public static final Color WHITE = new Color(255, 255, 255);
    public static final Color BLACK = new Color(0, 0, 0);
    public static final Color RED = new Color(255, 0, 0);
    public static final Color GREEN = new Color(34, 253, 45);
    public static final Color YELLOW = new Color(255, 255, 0);
    public static final Color BLUE_SETTINGS = new Color(4, 57, 143);
    public static final Color PINK = new Color(248, 91, 161);
    public static final Color BLUE = new Color(53, 198, 254);
    public static final Color ORANGE = new Color(254, 153, 0);
    public static final Color CYAN = new Color(0, 255, 255);
    public static final Color MAGENTA = new Color(255, 0, 255);
    public static final Color GRAY = new Color(128, 128, 128);
    // PELOTA
    public static final int ANCHO_PELOTA = 15;
    public static final int ALTO_PELOTA = 15;
    // ICONOS PEQUÑOS
    public static final int ANCHO_ICONO_PEQUENO = 30;
    public static final int ALTO_ICONO_PEQUENO = 30;
    // DATOS PARA EL FILTRO DE DALTONISMO
    public static final double[][] PROTANOPIA_MATRIX = {
            {0.567, 0.433, 0.000},
            {0.558, 0.442, 0.000},
            {0.000, 0.242, 0.758}
    };
    public static final double[][] DEUTERANOPIA_MATRIX = {
            {0.625, 0.375, 0.000},
            {0.700, 0.300, 0.000},
            {0.000, 0.300, 0.700}
    };
    public static final double[][] TRITANOPIA_MATRIX = {
            {0.950, 0.050, 0.000},
            {0.000, 0.433, 0.567},
            {0.000, 0.475, 0.525}
    };
    // NIVELES
    public static final int[][] nivel1 = {
            {0, 1, 1, 1, 1, 1, 1, 1, 0},
            {0, 1, 1, 1, 1, 1, 1, 1, 0},
            {0, 0, 0, 0, 0, 0, 0, 0, 0},
            {0, 1, 1, 1, 1, 1, 1, 1, 0},
            {0, 1, 1, 1, 1, 1, 1, 1, 0}
    };
    public static final int[][] nivel2 = {
            {0, 1, 1, 1, 0, 1, 1, 1, 0},
            {0, 0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 2, 0, 0, 0, 2, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 2, 0, 0, 0, 0},
            {0, 0, 1, 0, 0, 0, 1, 0, 0},
            {0, 0, 1, 1, 1, 1, 1, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0, 0}
    };
    public static final int[][] nivel3 = {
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
    public static final int[][] nivel4 = {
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
    public static final int[][] nivel5 = {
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
    public static final int[][] nivel6 = {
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
    public static final int[][] nivel7 = {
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
    public static final int[][] nivel8 = {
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
    public static final int[][] nivel9 = {
            {0, 0, 8, 7, 8, 7, 8, 7, 8},
            {0, 0, 7, 8, 7, 8, 7, 8, 7},
            {0, -1, -1, -1, -1, -1, -1, -1, 0},
            {0, 0, 0, 0, 0, 0, 0, 0, 0},
            {-1, -1, -1, -1, -1, -1, -1, -1, 2},
            {2, 2, 2, 2, 2, 2, 2, 2, 2}
    };

    // POTENCIADORES
    public static int ANCHO_PREMIO = 20;
    public static int ALTO_PREMIO = 10;

    private constantes() {
        throw new IllegalStateException("Utility class");
    }


}

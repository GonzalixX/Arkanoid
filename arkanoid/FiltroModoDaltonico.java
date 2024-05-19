package arkanoid;

import java.awt.*;
import java.awt.image.BufferedImage;

public class FiltroModoDaltonico {
    // Matrices de transformación https://gist.github.com/Lokno/df7c3bfdc9ad32558bb7
    private static final double[][] PROTANOPIA_MATRIX = {
            {0.567, 0.433, 0.000},
            {0.558, 0.442, 0.000},
            {0.000, 0.242, 0.758}
    };
    private static final double[][] DEUTERANOPIA_MATRIX = {
            {0.625, 0.375, 0.000},
            {0.700, 0.300, 0.000},
            {0.000, 0.300, 0.700}
    };
    private static final double[][] TRITANOPIA_MATRIX = {
            {0.950, 0.050, 0.000},
            {0.000, 0.433, 0.567},
            {0.000, 0.475, 0.525}
    };

    public static Color aplicarModoDaltonico(Color color, String modoDaltonico) {
        switch (modoDaltonico) {
            case "No":
                return color;
            case "Protanopia":
                return aplicarTransformacion(color, PROTANOPIA_MATRIX);
            case "Deuteranopia":
                return aplicarTransformacion(color, DEUTERANOPIA_MATRIX);
            case "Tritanopia":
                return aplicarTransformacion(color, TRITANOPIA_MATRIX);
            default:
                return color;
        }
    }

    private static Color aplicarTransformacion(Color color, double[][] matrix) {
        // Obtener los componentes RGB del color original
        int r = color.getRed();
        int g = color.getGreen();
        int b = color.getBlue();

        // Aplicar la transformación utilizando la matriz
        int newR = (int) (matrix[0][0] * r + matrix[0][1] * g + matrix[0][2] * b);
        int newG = (int) (matrix[1][0] * r + matrix[1][1] * g + matrix[1][2] * b);
        int newB = (int) (matrix[2][0] * r + matrix[2][1] * g + matrix[2][2] * b);

        // Asegurarse de que los valores están dentro del rango válido
        newR = Math.min(255, Math.max(0, newR));
        newG = Math.min(255, Math.max(0, newG));
        newB = Math.min(255, Math.max(0, newB));

        return new Color(newR, newG, newB);
    }

    public static BufferedImage aplicarModoDaltonico(BufferedImage image, String modoDaltonico) {
        int width = image.getWidth();
        int height = image.getHeight();
        BufferedImage filteredImage = new BufferedImage(width, height, image.getType());

        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                int rgb = image.getRGB(x, y);
                Color color = new Color(rgb, true);
                Color filteredColor = aplicarModoDaltonico(color, modoDaltonico);
                filteredImage.setRGB(x, y, filteredColor.getRGB());
            }
        }
        return filteredImage;
    }
}

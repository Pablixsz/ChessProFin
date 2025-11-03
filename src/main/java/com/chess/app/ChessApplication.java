package com.chess.app;

/**
 * Clase principal de la aplicación de ajedrez.
 *
 * Esta clase sirve como punto de entrada para la aplicación.
 * Actualmente contiene recursos web en src/main/resources/static
 *
 * @author Chess Team
 * @version 1.0.0
 */
public class ChessApplication {

    /**
     * Método principal que inicia la aplicación.
     *
     * @param args argumentos de línea de comandos
     */
    public static void main(String[] args) {
        System.out.println("=================================");
        System.out.println("   Chess Application v1.0.0");
        System.out.println("=================================");
        System.out.println();
        System.out.println("Aplicación de ajedrez iniciada correctamente.");
        System.out.println();
        System.out.println("Los recursos web están disponibles en:");
        System.out.println("  - HTML: src/main/resources/static/html/");
        System.out.println("  - CSS:  src/main/resources/static/css/");
        System.out.println("  - JS:   src/main/resources/static/js/");
        System.out.println("  - IMG:  src/main/resources/static/images/");
        System.out.println();
        System.out.println("Para ejecutar: mvn clean install");
        System.out.println("=================================");
    }
}

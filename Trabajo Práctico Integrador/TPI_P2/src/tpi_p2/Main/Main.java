
package tpi_p2.Main;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * @authors 
 * Gaston Alberto Cejas, 
 * Hernan Cóceres, 
 * Claudio Rodriguez, 
 * Hernan E.Bula
 */

/**
 * Punto de entrada alternativo de la aplicación.
 * Clase simple que delega inmediatamente a AppMenu.
 *
 * Responsabilidad:
 * - Proporcionar un punto de entrada main() estándar
 * - Delegar la ejecución a AppMenu
 *
 * Uso recomendado:
 * - Para ejecutar desde IDE: Usar AppMenu.main() o Main.main() (indistinto)
 * - Para ejecutar desde JAR: Especificar AppMenu o Main en manifest
 */

public class Main {
    /**
     * Punto de entrada alternativo de la aplicación Java.
     * Crea AppMenu y ejecuta el menú principal.
     *
     * Flujo:
     * 1. Crea instancia de AppMenu (inicializa toda la aplicación)
     * 2. Llama a app.run() que ejecuta el loop del menú
     * 3. Cuando el usuario sale (opción 0), run() termina y la aplicación finaliza
     *
     */
    public static void main(String[] args) {
        AppMenu app = new AppMenu();
        app.run();
    }

}
    
        
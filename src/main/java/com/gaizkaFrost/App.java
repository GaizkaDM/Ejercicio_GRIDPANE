package com.gaizkaFrost;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


/**
 * Clase principal de la aplicación JavaFX.
 * <p>
 * Esta clase se encarga de iniciar la aplicación, cargar la interfaz definida en un archivo FXML
 * y aplicar la hoja de estilos correspondiente. Además, configura parámetros básicos de la ventana
 * principal (Stage), como el título, tamaño mínimo y escena.
 * </p>
 */
public class App extends Application {

    /**
     * Logger para la clase App.
     * <p>
     * Permite registrar mensajes de depuración, información, advertencias o errores durante
     * la ejecución de la aplicación.
     * </p>
     */
    private static final Logger logger = LoggerFactory.getLogger(App.class);

    /**
     * Método de inicio de la aplicación JavaFX.
     * <p>
     * Se encarga de:
     * <ul>
     *     <li>Cargar el archivo FXML que define la interfaz.</li>
     *     <li>Aplicar la hoja de estilos CSS.</li>
     *     <li>Configurar el título, tamaño mínimo y escena de la ventana principal.</li>
     *     <li>Mostrar la ventana al usuario.</li>
     * </ul>
     * </p>
     *
     * @param stage Ventana principal (Stage) de la aplicación.
     * @throws Exception Si ocurre un error al cargar el archivo FXML o los recursos.
     */
    @Override
    public void start(Stage stage) throws Exception {

        logger.info("Lanzando el programa");
        logger.debug("Depuracion Mostrada");


        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("fxml/primary.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        scene.getStylesheets().add(getClass().getResource("css/styles.css").toExternalForm());
        stage.setTitle("GridPane");
        stage.setMinWidth(543);
        stage.setMinHeight(309);
        stage.setScene(scene);
        stage.show();
    }

    /**
     * Método principal de la aplicación.
     * <p>
     * Llama al método {@code launch()} que inicia el ciclo de vida de JavaFX,
     * ejecutando posteriormente el método {@code start(Stage)}.
     * </p>
     *
     * @param args Argumentos de línea de comandos (no utilizados en este caso).
     */
    public static void main(String[] args) {
        launch();
    }
}

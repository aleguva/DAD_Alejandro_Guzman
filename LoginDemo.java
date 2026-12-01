/*
 * Ejemplo de uso del componente loginapp.
 * Abre la ventana de login y, cuando el usuario es validado, abre una ventana de bienvenida.
 *
 * Compilar y ejecutar desde la carpeta del repositorio (<fx> = carpeta lib del SDK de JavaFX):
 *
 * java --module-path <fx> --add-modules javafx.controls,javafx.fxml \
 *      -cp .:loginapp.jar:lib/mysql-connector-j-26.7.0.jar LoginDemo.java
 *
 * En Windows, el separador del classpath es ; en lugar de :
 */
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import loginapp.Login;

public class LoginDemo extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {

        // Primero se prepara la reacción: isValidated pasa a true cuando el login es correcto
        Login.isValidated.addListener((observable, valorAnterior, valorNuevo) -> {
            if (valorNuevo) {
                // Se abre la ventana propia de la aplicación
                primaryStage.setTitle("Mi aplicación");
                primaryStage.setScene(new Scene(new StackPane(new Label("Acceso concedido")), 300, 150));
                primaryStage.show();
                // Y se cierra la ventana de login
                Login.login_stage.close();
            }
        });

        // Después se abre la ventana de login del componente
        Login login = new Login();
        login.login();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

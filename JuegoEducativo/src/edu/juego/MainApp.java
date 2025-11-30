package edu.juego;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;

public class MainApp extends Application {

    @Override
    public void start(Stage primaryStage) {
        // Aquí creamos un componente gráfico
        Label label = new Label("Bienvenido al juego: Descubre la respuesta correcta");

        // Creamos una escena con ese componente
        Scene scene = new Scene(label, 400, 200);

        // Configuramos la ventana (Stage)
        primaryStage.setTitle("Juego Educativo");
        primaryStage.setScene(scene);
        primaryStage.show();  // ¡Esto abre la ventana!
    }

    public static void main(String[] args) {
        launch(args);
    }
}




package app.controller;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Navigation {


	
    private static Stage stage;

    private static final double WIDTH = 800;
    private static final double HEIGHT = 600;

    public static void setStage(Stage s) {
        stage = s;
    }

    public static void cambiar(String fxml) {
        try {
            FXMLLoader loader = new FXMLLoader(
                    Navigation.class.getResource(fxml)
            );

            Parent root = loader.load();

            Scene scene = new Scene(root, WIDTH, HEIGHT);
            
           

            scene.getStylesheets().add(
                    Navigation.class
                            .getResource("/app/view/styles.css").toExternalForm()
            );

            stage.setScene(scene);
            stage.show();

        } catch (Exception e) {
            System.out.println("Error al cambiar a: " + fxml);
            e.printStackTrace();
        }
    }


}



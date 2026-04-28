package app;


import app.controller.Navigation;
import javafx.application.Application;
import javafx.stage.Stage;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;

public class Main extends Application {

	@Override
	public void start(Stage stage) throws Exception {
		
		Navigation.setStage(stage);
		
		Navigation.cambiar("/app/view/login.fxml");
		
		FXMLLoader loader = new FXMLLoader (
				Main.class.getResource("/app/view/login.fxml")
				);
		
		Scene scene = new Scene (loader.load());
		
        scene.getStylesheets().add(
                Navigation.class
                        .getResource("/app/view/styles.css").toExternalForm()
        );
		
		
		stage.setWidth(400);
		stage.setHeight(500);
		stage.setScene(scene);
		stage.setTitle("Trabajo Final Modulo 5");
		stage.show();
		
	}
	
	public static void main(String[] args) {
		launch();
	}

}

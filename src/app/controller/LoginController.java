package app.controller;

import javafx.fxml.FXML;
import javafx.scene.control.*;

public class LoginController {
	
	@FXML private TextField txtUser;
	@FXML private PasswordField txtPass;
	@FXML private Label lblError;
	
	@FXML
	public void ingresar() {
		
		if(txtUser.getText().equals("admin") &&
			txtPass.getText().equals("1234"))
		{
			Navigation.cambiar("/app/view/menu.fxml");
		} else {
			lblError.setText("Datos Incorrectos");
		}
	}

}

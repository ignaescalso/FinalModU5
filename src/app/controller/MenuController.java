package app.controller;

import javafx.fxml.FXML;
import javafx.scene.control.*;

public class MenuController {

	public void ingresarAlumnoList() {
		Navigation.cambiar("/app/view/alumnos.fxml");
	}
	public void ingresarCursoList() {
		Navigation.cambiar("/app/view/cursos.fxml");
	}
	public void VolverLogin() {
		Navigation.cambiar("/app/view/login.fxml");
	}
}

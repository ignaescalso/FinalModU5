package app.controller;

import app.service.CursoService;
import app.model.Alumno;
import app.model.Curso;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class CursosController {
	
	private CursoService service = new CursoService();
	
	@FXML private TableView <Curso> cursoTabla;
	@FXML private TableColumn<Curso, String> colCurso;
	@FXML private TableColumn<Curso, Integer> colHoras;
	
	@FXML private TextField txtCursoName;
	@FXML private TextField txtCursoHoras;
	
	@FXML private Label lblError;
	
	@FXML
	private void volverMenu() {
	    Navigation.cambiar("/app/view/Menu.fxml");
	}
    
    public void initialize() {
        // Conectar columnas con propiedades del modelo
        colCurso.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colHoras.setCellValueFactory(new PropertyValueFactory<>("horas"));

        // Cargar datos en la tabla
        cursoTabla.setItems(service.ObtenerListaCursos());

        // Limpiar errores al escribir
        txtCursoName.textProperty().addListener((obs, o, n) -> limpiarError());
        txtCursoHoras.textProperty().addListener((obs, o, n) -> limpiarError());

        limpiarError();
    }
    
    @FXML
    private void agregarCurso() {
        try {
            limpiarError();

            String nombre = txtCursoName.getText();
            int horas = Integer.parseInt(txtCursoHoras.getText());

            service.agregarCurso(nombre, horas);

            txtCursoName.clear();
            txtCursoHoras.clear();

        } catch (NumberFormatException e) {
            mostrarError("Las Horas deben ser un número entero");
        } catch (IllegalArgumentException e) {
            mostrarError(e.getMessage());
        }
    }
    
    @FXML
    private void eliminarCurso() {
        limpiarError();

        Curso seleccionado = cursoTabla.getSelectionModel().getSelectedItem();

        if (seleccionado == null) {
            mostrarError("Debe seleccionar un curso");
            return;
        }

        service.eliminarCurso(seleccionado);
    }
    
    private void mostrarError(String mensaje) {
        lblError.setText(mensaje);
        lblError.setVisible(true);
    }

    private void limpiarError() {
        lblError.setText("");
        lblError.setVisible(false);
    }

}

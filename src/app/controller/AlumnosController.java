package app.controller;

import app.model.Alumno;
import app.service.AlumnoService;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class AlumnosController {

    private AlumnoService service = new AlumnoService();

    @FXML private TableView<Alumno> alumnosTabla;
    @FXML private TableColumn<Alumno, String> colNombre;
    @FXML private TableColumn<Alumno, Integer> colEdad;

    @FXML private TextField txtAlumnoName;
    @FXML private TextField txtAlumnoEdad;

    @FXML private Label lblError;
    
    @FXML
    private void volverMenu() {
        Navigation.cambiar("/app/view/Menu.fxml");
    }

    @FXML
    public void initialize() {
        // Conectar columnas con propiedades del modelo
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colEdad.setCellValueFactory(new PropertyValueFactory<>("edad"));

        // Cargar datos en la tabla
        alumnosTabla.setItems(service.ObtenerListaAlumnos());

        // Limpiar errores al escribir
        txtAlumnoName.textProperty().addListener((obs, o, n) -> limpiarError());
        txtAlumnoEdad.textProperty().addListener((obs, o, n) -> limpiarError());

        limpiarError();
    }

    @FXML
    private void agregarAlumno() {
        try {
            limpiarError();

            String nombre = txtAlumnoName.getText();
            int edad = Integer.parseInt(txtAlumnoEdad.getText());

            service.agregarAlumno(nombre, edad);

            txtAlumnoName.clear();
            txtAlumnoEdad.clear();

        } catch (NumberFormatException e) {
            mostrarError("La edad debe ser un número entero");
        } catch (IllegalArgumentException e) {
            mostrarError(e.getMessage());
        }
    }

    @FXML
    private void eliminarAlumno() {
        limpiarError();

        Alumno seleccionado = alumnosTabla.getSelectionModel().getSelectedItem();

        if (seleccionado == null) {
            mostrarError("Debe seleccionar un alumno");
            return;
        }

        service.eliminarAlumno(seleccionado);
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

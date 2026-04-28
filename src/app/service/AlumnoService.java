package app.service;
import app.model.Alumno;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class AlumnoService {

	public ObservableList <Alumno> alumnoLista = FXCollections.observableArrayList();
	
	// Metodo Agregar
	
	public Alumno agregarAlumno(String nombre, int edad) {
	    
	    if (nombre == null || nombre.trim().isEmpty()) {
	        throw new IllegalArgumentException("El nombre no puede estar vacío");
	    }
	    
	    if (!nombre.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+")) {
	        throw new IllegalArgumentException("El nombre solo debe contener letras");
	    }
	    
	    if (edad <= 0) {
	        throw new IllegalArgumentException("La edad debe ser mayor a 0");
	    }

	    Alumno nuevo = new Alumno(nombre, edad);
	    alumnoLista.add(nuevo);
	    return nuevo;
	}
	
	// Metodo Eliminar
	
	public void eliminarAlumno (Alumno alumno) {
		alumnoLista.remove(alumno);
	}
	
	// Metodo Mostrar (no obligatorio pero añadido para visualizacion en el menu propio)
	
	public ObservableList <Alumno> ObtenerListaAlumnos () {
		return alumnoLista;
	}
}

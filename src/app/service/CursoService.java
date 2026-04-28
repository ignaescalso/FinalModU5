package app.service;
import app.model.Curso;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class CursoService {
	
	public ObservableList <Curso> cursoLista = FXCollections.observableArrayList();
	
	// Metodo Agregar
	
	public Curso agregarCurso (String nombre, int horas) {
		
	    if (nombre == null || nombre.trim().isEmpty()) {
	        throw new IllegalArgumentException("El nombre no puede estar vacío");
	    }
	    
	    if (!nombre.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+")) {
	        throw new IllegalArgumentException("El nombre solo debe contener letras");
	    }
	    
	    if (horas <= 0) {
	        throw new IllegalArgumentException("La edad debe ser mayor a 0");
	    }
		
		Curso nuevo = new Curso (nombre, horas);
		cursoLista.add(nuevo);
		return nuevo;
	}
	
	// Metodo Eliminar
	
	public void eliminarCurso (Curso curso) {
		cursoLista.remove(curso);
	}
	
	// Metodo Mostrar 
	
	public ObservableList<Curso> ObtenerListaCursos(){
		return cursoLista;
	}
	

}

package logica;

import excepciones.EspecialidadRepetidaException;

public interface IControladorEspecialidad {

public void crearEspecialidad(String nombre, float costo) throws EspecialidadRepetidaException;

public String [] getNombreEspecialidades ();

}

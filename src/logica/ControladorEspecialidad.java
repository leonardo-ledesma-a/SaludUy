package logica;

import excepciones.EspecialidadRepetidaException;

public class ControladorEspecialidad implements IControladorEspecialidad {

	@Override
	public String [] getNombreEspecialidades () {
	HandlerEspecialidades he = HandlerEspecialidades.getInstance();
	return he.listarNombreEspecialidades();	
	}
	
	@Override
	public void crearEspecialidad(String nombre, float costo) throws EspecialidadRepetidaException{
	HandlerEspecialidades he = HandlerEspecialidades.getInstance();
	if ( he.exists(nombre) ){ throw new EspecialidadRepetidaException();}
	Especialidad especialidad = new Especialidad(nombre, costo);
	he.add(especialidad);
	}
}


package logica;

import java.util.ArrayList;
import java.util.List;

import datatypes.DTConsulta;
import datatypes.DTDiaConsultaDetallado;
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
	
	@Override
	public List<DTDiaConsultaDetallado> listarDiasPorEspecialidad(String nombreEspecialidad) {
		HandlerEspecialidades he = HandlerEspecialidades.getInstance();
		Especialidad e = he.find(nombreEspecialidad);
		if (e == null) {
			return new ArrayList<>();
		}
		List<DTDiaConsultaDetallado> resultado = new ArrayList<>();
		for (DiaConsulta d : e.getDiasConsulta().values()) {
			resultado.add(d.getDTDiaConsultaDetallado());
		}
		return resultado;
	}
	
	@Override
	public List<DTConsulta> listarConsultasPorEspecialidad(String nombreEspecialidad) {
		HandlerEspecialidades he = HandlerEspecialidades.getInstance();
		Especialidad e = he.find(nombreEspecialidad);
		if (e == null) {
			return new ArrayList<>();
		}
		List<DTConsulta> resultado = new ArrayList<>();
		for (DiaConsulta d : e.getDiasConsulta().values()) {
			resultado.addAll(d.getDTConsultasAceptadas());
		}
		return resultado;
	}
	
}
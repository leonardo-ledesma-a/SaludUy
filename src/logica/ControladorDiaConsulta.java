package logica;

import excepciones.DiaConsultaRepetidoException;
import java.time.LocalTime;

import datatypes.DiaSemana;

public class ControladorDiaConsulta implements IControladorDiaConsulta {
	public int seleccionarPacienteConsulta(String nicknameP,String nombreC,String nombreDC) {
		return 1;
	}
	
	public void altaDiaCosulta (String nombre, String descripcion, DiaSemana dia, LocalTime horaInicio, String clinica, String especialidad) throws DiaConsultaException {
		
		HandlerDiaConsulta hdc = HandlerDiaConsulta.getInstance();
		if (hdc.exists(nombre)) {
			throw new DiaConsultaRepetidoException();
		}
		
		
		HandlerClinica hc = HandlerClinica.getInstance();
		Clinica objClinica = hc.find(clinica);
		
		HandlerEspecialidades he = HandlerEspecialidades.getInstance();
		Especialidad objEspecialidad = he.find(especialidad);
		
		float costo = objClinica.getcostoConsulta() * (1 + objEspecialidad.getCosto()/100);
		
		DiaConsulta dc = new DiaConsulta(nombre, descripcion, dia, horaInicio, costo, objClinica, objEspecialidad);
		
		hdc.add(dc);
		objClinica.agregarDiaConsulta(dc);
		
	}
}

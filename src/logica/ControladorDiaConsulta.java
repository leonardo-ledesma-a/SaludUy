package logica;

import java.time.LocalTime;

import datatypes.DiaSemana;

public class ControladorDiaConsulta implements IControladorDiaConsulta {
	public int seleccionarPacienteConsulta(String nicknameP,String nombreC,String nombreDC) {
		return 1;
	}

	@Override
	public boolean altaDiaConsulta(String nombreDC, String descripcion, DiaSemana dia, LocalTime horaInicio, Clinica c,
			 Especialidad e) {
		// TODO Auto-generated method stub
		HandlerDiaConsulta hc = HandlerDiaConsulta.getInstance();
		boolean existe = hc.existe(nombreDC);
		if (!existe) {
			DiaConsulta dc = new DiaConsulta(nombreDC, descripcion, dia, horaInicio, c, e);
			c.add(dc);
			e.add(dc);
			return true;
		}
		return false;
	}
	
		
		
		
		
		// HandlerDiaConsulta hdc = HandlerDiaConsulta.getInstance();
		//Clinica c = hc.buscarClinica(nombreClinica);
		//c.altaDiaConsulta(nombreDC, nombreClinica, descripcion, dia, horaInicio, especialidad);//
	}


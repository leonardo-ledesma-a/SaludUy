package logica;

import java.time.LocalDate;

public class ControladorDiaConsulta implements IControladorDiaConsulta {
	public int seleccionarPacienteConsulta(String nicknameP,String nombreC,String nombreDC) {
		return 1;
	}
	
	public int altaConsulta(String nombre, LocalDate fecha, int numSala, int nroDisp, String nickMedico, String nomDiaConsulta) {
		HandlerDiaConsulta hd= HandlerDiaConsulta.getInstance();
		boolean uno= hd.existeNombreConsulta(nombre);
		if(uno==true) {
			return 1;
		}
		DiaConsulta dc= hd.getDiaConsulta(nomDiaConsulta);
		Especialidad e= dc.getEspecialidad();
		HandlerUsuario hu= HandlerUsuario.getInstance();
		Usuario u= hu.obtenerUsuario(nickMedico);
		Medico m = (Medico) u; //casteo a medico
		boolean dos= m.tieneEspecialidad(e);
		if(dos==false) {
			return 2;
		}
		DiaSemana f= dc.getDia();
		//aca deberiamos agarrar el dia de la fecha y comaprarlo con f
		if(f!=diaFecha) {
			return 3;
		}
		float costoBase= dc.getCosto();
		float costoAdicional= m.getCostoAdicional();
		float costoConsulta= costoBase+(costoBase*costoAdicional / 100);
		hd.crearConsultaDia(nombre, fecha, numSala, nroDisp, costoConsulta, m, dc);
		return 0;
	}
}

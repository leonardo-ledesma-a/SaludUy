package logica;
import datatypes.DiaSemana;
import datatypes.DTConsultaMedico;
import excepciones.ConsultaRepetidaException;
import excepciones.DiaConsultaRepetidoException;
import excepciones.FechaNoCoincideException;
import excepciones.MedicoNoTieneEspecialidadException;

import java.time.LocalTime;

import java.time.LocalDate;
import java.util.List;
import datatypes.DTDiaConsulta;
import datatypes.DTConsulta;
//import datatypes.DTConsultaMedico;

public interface IControladorDiaConsulta {
	
	int seleccionarPacienteConsulta(String nicknameP,String nombreC,String nombreDC);
	
	void altaDiaConsulta(String nombreDC, String descripcion, DiaSemana dia, LocalTime horaInicio, String consulta,
			String especialidad) throws DiaConsultaRepetidoException;
	
	List<DTDiaConsulta> listarDiasConsultas();
	
	List<DTConsulta> listarConsultasDiaConsulta(String nombreDiaConsulta);
	
//	DTConsultaMedico consultarConsulta(DTConsulta consulta); 
	
	void altaConsulta(String nombre, LocalDate fecha, int numSala, int nroDisp, String nickMedico, String nomDiaConsulta) 
			throws FechaNoCoincideException, MedicoNoTieneEspecialidadException, ConsultaRepetidaException;
	
	DTConsultaMedico seleccionarConsultaMedico(String nombreDiaConsulta, String nombreConsulta);
}

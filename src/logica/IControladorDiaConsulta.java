package logica;
import datatypes.DiaSemana;
import java.time.LocalTime;

import java.time.LocalDate;
import java.util.List;
import datatypes.DTDiaConsulta;
import datatypes.DTConsulta;
//import datatypes.DTConsultaMedico;

public interface IControladorDiaConsulta {
	int seleccionarPacienteConsulta(String nicknameP,String nombreC,String nombreDC);
	boolean altaDiaConsulta(String nombreDC, String descripcion, DiaSemana dia, LocalTime horaInicio, Clinica c,
			Especialidad e);
	
	List<DTDiaConsulta> listarDiasConsultas();
	
	List<DTConsulta> listarConsultasDiaConsulta(String nombreDiaConsulta);
	
//	DTConsultaMedico consultarConsulta(DTConsulta consulta); 
	
	int altaConsulta(String nombre, LocalDate fecha, int numSala, int nroDisp, String nickMedico, String nomDiaConsulta);
}

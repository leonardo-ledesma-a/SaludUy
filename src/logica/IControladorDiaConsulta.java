package logica;

import java.time.LocalDate;
import java.util.List;
import datatypes.DTDiaConsulta;
import datatypes.DTConsulta;
//import datatypes.DTConsultaMedico;

public interface IControladorDiaConsulta {
	
	List<DTDiaConsulta> listarDiasConsultas();
	
	List<DTConsulta> listarConsultasDiaConsulta(String nombreDiaConsulta);
	
//	DTConsultaMedico consultarConsulta(DTConsulta consulta); 
	
	int seleccionarPacienteConsulta(String nicknameP, String nombreC, String nombreDC);
	
	int altaConsulta(String nombre, LocalDate fecha, int numSala, int nroDisp, String nickMedico, String nomDiaConsulta);
	
}

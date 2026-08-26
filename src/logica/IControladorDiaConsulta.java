package logica;

import java.time.LocalDate;

public interface IControladorDiaConsulta {
	int seleccionarPacienteConsulta(String nicknameP,String nombreC,String nombreDC);
	int altaConsulta(String nombre, LocalDate fecha, int numSala, int nroDisp, String nickMedico, String nomDiaConsulta);
}

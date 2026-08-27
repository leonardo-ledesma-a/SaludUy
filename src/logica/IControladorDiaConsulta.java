package logica;
import datatypes.DiaSemana;
import java.time.LocalTime;

public interface IControladorDiaConsulta {
	int seleccionarPacienteConsulta(String nicknameP,String nombreC,String nombreDC);
	boolean altaDiaConsulta(String nombreDC, String descripcion, DiaSemana dia, LocalTime horaInicio, Clinica c,
			Especialidad e);
}

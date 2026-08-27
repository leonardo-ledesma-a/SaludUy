package logica;

import java.time.LocalDate;
import datatypes.Mes;
import datatypes.DTPaciente;
import datatypes.DTReserva;
import datatypes.DTUsuario;
import java.util.List;

public interface IControladorUsuario {
	
	int altaPaciente(String nickname,String nombre,String apellido,String correo,
					 LocalDate fechaNacimiento,String ci,LocalDate fechaIngreso, String antecedentes);
	
	int altaMedico(String nickname,String nombre,String apellido,String correo,
				   int registro,Mes licencia,int costoAdicional,String web,List<String> especialidades);
	
	List<DTPaciente> listarPacientes(); 
	
	void altaReserva(String nicknamePaciente,String nicknameConsulta,LocalDate fecha,int nroPaciente,float costoReserva);
	
	List<DTReserva> listarReservas(String nickname);
	
	List<String> listarUsuarios();
	
	DTUsuario seleccionarUsuario(String nickname);
	
	void editarPaciente(Paciente p,String nombre,String apellido,LocalDate fechaNacimiento,String ci,
				        LocalDate fechaIngreso,String antecedentes);
	
	void editarMedico(Medico m,String nombre,String apellido,int registro,
				      Mes licencia,int costoAdicional,String web,List<Especialidad> especialidades);
	
}

package logica;

import java.time.LocalDate;
import datatypes.MesLicencia;
import datatypes.DTPaciente;
import datatypes.DTReserva;
import datatypes.DTUsuario;
import java.util.ArrayList;

public interface IControladorUsuario {
	
	int altaPaciente(String nickname,String nombre,String apellido,String correo,
					 LocalDate fechaNacimiento,String ci,LocalDate fechaIngreso, String antecedentes);
	
	int altaMedico(String nickname,String nombre,String apellido,String correo,
				   int registro,MesLicencia licencia,int costoAdicional,String web,ArrayList<String> especialidades);
	
	ArrayList<DTPaciente> listarPacientes(); 
	
	void altaReserva(String nicknamePaciente,String nicknameConsulta,LocalDate fecha,int nroPaciente,float costoReserva);
	
	ArrayList<DTReserva> listarReservas(String nickname);
	
	ArrayList<String> listarUsuarios();
	
	DTUsuario seleccionarUsuario(String nickname);
	
}

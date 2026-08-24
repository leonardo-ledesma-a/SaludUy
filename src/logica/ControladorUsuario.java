package logica;

import java.time.LocalDate;
import java.util.ArrayList;

import datatypes.DTPaciente;
import datatypes.DTReserva;
import datatypes.DTUsuario;
import datatypes.MesLicencia;

public class ControladorUsuario implements IControladorUsuario{
	
	@Override
	public int altaPaciente(String nickname,String nombre,String apellido,String correo,
			  				 LocalDate fechaNacimiento,String ci,LocalDate fechaIngreso, String antecedentes) {
		return 0;
		
	}

	@Override
	public int altaMedico(String nickname, String nombre, String apellido, String correo, int registro,
						  MesLicencia licencia, int costoAdicional, String web, ArrayList<String> especialidades) {
		return 0;
	}

	@Override
	public ArrayList<DTPaciente> listarPacientes() {
		return null;
	}

	@Override
	public void altaReserva(String nicknamePaciente, String nicknameConsulta, LocalDate fecha, int nroPaciente,
			float costoReserva) {
	}

	@Override
	public ArrayList<DTReserva> listarReservas(String nickname) {
		return null;
	}

	@Override
	public ArrayList<String> listarUsuarios() {
		return null;
	}

	@Override
	public DTUsuario seleccionarUsuario(String nickname) {
		return null;
	}
	
	
}

package logica;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import datatypes.DTPaciente;
import datatypes.DTReserva;
import datatypes.DTUsuario;
import datatypes.Mes;

public class ControladorUsuario implements IControladorUsuario{
	
	@Override
	public int altaPaciente(String nickname,String nombre,String apellido,String correo,
			  				 LocalDate fechaNacimiento,String ci,LocalDate fechaIngreso, String antecedentes) {
		HandlerUsuario hu = HandlerUsuario.getInstance();
		int error = hu.existeNicknameCorreo(nickname,correo);
		if (error == 0 ) {
			Paciente p = new Paciente(nickname,nombre,apellido,correo,fechaNacimiento,fechaIngreso,ci,antecedentes);
			hu.agregarPaciente(p);
		}
		return error;	
	}

	@Override
	public int altaMedico(String nickname, String nombre, String apellido, String correo, int registro,
						  Mes licencia, int costoAdicional, String web, List<String> especialidades) {
		HandlerUsuario hu = HandlerUsuario.getInstance();
		int error = hu.existeNicknameCorreo(nickname,correo);
		if (error == 0) {
			HandlerEspecialidades he = HandlerEspecialidades.getInstance();
			List<Especialidad> esp = new ArrayList<>() ;
			for (String especialidad : especialidades) {
				if (he.find(especialidad) != null) {
					esp.add(he.find(especialidad));
				}
			}
			Medico m = new Medico(nickname,nombre,apellido,correo,registro,licencia,costoAdicional,web,esp);
			hu.agregarMedico(m);
		}
		return error;
	}

	@Override
	public List<DTPaciente> listarPacientes() {
		HandlerUsuario hu = HandlerUsuario.getInstance();
		List<DTPaciente> pacientes = hu.listarPacientes();
		return pacientes;
	}

	@Override
	public void altaReserva(String nicknamePaciente, String nicknameConsulta, LocalDate fecha, int nroPaciente,
			float costoReserva) {
	}

	@Override
	public List<DTReserva> listarReservas(String nickname) {
		HandlerUsuario hu = HandlerUsuario.getInstance();
		Paciente p = (Paciente) hu.obtenerUsuario(nickname);
		List<DTReserva> reservas = p.obtenerReservas();
		return reservas;
	}

	@Override
	public List<String> listarUsuarios() {
		HandlerUsuario hu = HandlerUsuario.getInstance();
		return hu.listarUsuarios();
	}

	@Override
	public DTUsuario seleccionarUsuario(String nickname) {
		HandlerUsuario hu = HandlerUsuario.getInstance();
		Usuario u = hu.obtenerUsuario(nickname);
		return u.obtenerDTUsuario();
	}
	
	
}

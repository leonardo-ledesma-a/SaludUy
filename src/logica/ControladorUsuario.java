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

	@Override
	public void editarPaciente(Paciente p,String nombre, String apellido, LocalDate fechaNacimiento, String ci,
			LocalDate fechaIngreso, String antecedentes) {
		p.setNombre(nombre);
		p.setApellido(apellido);
		p.setFechaNacimiento(fechaNacimiento);
		p.setCi(ci);
		p.setFechaIngreso(fechaIngreso);
		p.setAntecedentes(antecedentes);		
	}

	@Override
	public void editarMedico(Medico m,String nombre, String apellido, int registro, Mes licencia, int costoAdicional, String web,
			List<Especialidad> especialidades) {
		m.setNombre(nombre);
		m.setApellido(apellido);
		m.setNroRegistro(registro);
		m.setLicencia(licencia);
		m.setCostoAdicional(costoAdicional);
		m.setSitioWeb(web);
		m.setEspecialidades(especialidades);
	}
	
	
}

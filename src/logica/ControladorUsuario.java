package logica;

import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.List;


import datatypes.DTBeneficioAnual;
import datatypes.DTMedico;
import datatypes.DTPaciente;

import excepciones.EspecialidadEnUsoException;


import datatypes.DTReserva;
import datatypes.DTUsuario;
import datatypes.DTBeneficioAnual;
import datatypes.Mes;
import excepciones.PacienteYaTieneReservaException;
import excepciones.SinCuposDisponiblesException;
import excepciones.UsuarioContrasenaInvalidaException;
import excepciones.UsuarioRepetidoException;
import excepciones.BeneficioAnualRepetidoException;
import excepciones.ContrasenaConfirmarException;
import excepciones.BeneficioAnualAnioPosteriorException;

@SuppressWarnings("unused")
public class ControladorUsuario implements IControladorUsuario{
	
	@Override
	public void altaPaciente(String nickname, String nombre, String apellido, String correo,
			  				 LocalDate fechaNacimiento, String ci, LocalDate fechaIngreso, String antecedentes, 
			  				 String contrasena, String foto) throws UsuarioRepetidoException  {
		HandlerUsuario hu = HandlerUsuario.getInstance();
		
		String excepcion = "";
		int caso = hu.existeNicknameCorreo(nickname, correo);
		if (caso == 1) {excepcion = "nickname";
		}
		if (caso == 2) {excepcion = "correo";
		}
		if (caso == 3) {excepcion = "nickname y correo";
		}
		if (caso != 0) {throw new UsuarioRepetidoException(excepcion);
		}
		
		Paciente p = new Paciente(nickname, nombre , apellido, correo, fechaNacimiento, fechaIngreso, ci, antecedentes, contrasena, foto);
		hu.agregarPaciente(p);
		}
	
	
	@Override
	public void altaMedico(String nickname, String nombre, String apellido, String correo, String registro,
						  Mes licencia, float costoAdicional, String web, List<String> especialidades,
						  String contrasena, String foto) throws UsuarioRepetidoException {
		
		HandlerUsuario hu = HandlerUsuario.getInstance();
		String excepcion = "";
		int caso = hu.existeNicknameCorreo(nickname, correo);
		if (caso == 1) {excepcion = "nickname";
		}
		if (caso == 2) {excepcion = "correo";
		}
		if (caso == 3) {excepcion = "nickname y correo";
		}
		if (caso != 0) {throw new UsuarioRepetidoException(excepcion);
		}
		
		HandlerEspecialidades he = HandlerEspecialidades.getInstance();
		List<Especialidad> listaEspecialidades = new ArrayList<>() ;
		for (String especialidad : especialidades) {
			Especialidad objEspecialidad = he.find(especialidad);
				if (objEspecialidad != null) {
					listaEspecialidades.add(he.find(especialidad));
				}
			}
			Medico m = new Medico(nickname, nombre, apellido, correo, registro, licencia, costoAdicional, web, listaEspecialidades, contrasena, foto);
			hu.agregarMedico(m);
		}

	@Override
	public List<DTPaciente> listarPacientes() {
		HandlerUsuario hu = HandlerUsuario.getInstance();
		List<DTPaciente> pacientes = hu.listarPacientes();
		return pacientes;
	}
	
	@Override
	public List<DTMedico> listarMedicos(){
		HandlerUsuario hu= HandlerUsuario.getInstance();
		List<DTMedico> medicos= hu.listarMedicos();
		return medicos;
	}

	@Override
	public boolean altaReserva(String nicknamePaciente, String nombreConsulta, LocalDate fecha,
			float costoReserva, int anioBeneficio) throws PacienteYaTieneReservaException, SinCuposDisponiblesException {
		
		HandlerUsuario hp = HandlerUsuario.getInstance();
		Paciente p = (Paciente) hp.obtenerPaciente(nicknamePaciente);
		int edadPaciente = Period.between(p.getFechaNacimiento(), LocalDate.now()).getYears();	//edad del paciente
		
		if (anioBeneficio != 0) {
			costoReserva = 0;
		} else {
			if (edadPaciente >= 60) {
				costoReserva = (float) (costoReserva*0.8);
			}//bonificacion del 20% si es mayor de 60
		}
		
		HandlerDiaConsulta hdc = HandlerDiaConsulta.getInstance();
		
		if (!hdc.hayCuposConsulta(nombreConsulta)) {
		throw new SinCuposDisponiblesException();
		}
		int nroPaciente = hdc.getNroActualConsulta(nombreConsulta);
		Reserva r = p.crearReserva(nombreConsulta, fecha, nroPaciente, costoReserva, anioBeneficio);
		return hdc.agregarReservaConsulta(r, nombreConsulta);
		
	}

	@Override
	public List<DTReserva> listarReservas(String nickname) {
		HandlerUsuario hu = HandlerUsuario.getInstance();
		Paciente p = (Paciente) hu.obtenerUsuario(nickname);
		List<DTReserva> reservas = p.obtenerReservas();
		return reservas;
	}

	@Override
	public List<DTUsuario> listarUsuarios() {
		HandlerUsuario hu = HandlerUsuario.getInstance();
		return hu.listarUsuarios();
	}

	@Override
	public DTUsuario seleccionarUsuario(String nickname) {
		HandlerUsuario hu = HandlerUsuario.getInstance();
		Usuario u = hu.obtenerUsuario(nickname);
		if (u == null) {
			return null;
		}
		return u.obtenerDTUsuario();
	}

	@Override
	public void editarPaciente(String nickname, String nombre, String apellido, LocalDate fechaNacimiento,
	                            LocalDate fechaIngreso, String ci, String antecedentes, String imagen) {
	    HandlerUsuario hu = HandlerUsuario.getInstance();
	    Usuario u = hu.obtenerPaciente(nickname);
	    Paciente p = (Paciente) u;
	    p.setNombre(nombre);
	    p.setApellido(apellido);
	    p.setFechaNacimiento(fechaNacimiento);
	    p.setCi(ci);
	    p.setFechaIngreso(fechaIngreso);
	    p.setAntecedentes(antecedentes);
	    p.setFoto(imagen);
	}	
	

	@Override
	public void altaBeneficioAnual(String nicknamePaciente, int anio, int cantOrdenes, int cantTickets) throws BeneficioAnualRepetidoException, BeneficioAnualAnioPosteriorException {
		int anioActual = LocalDate.now().getYear();
		if (anio > anioActual) {
			throw new BeneficioAnualAnioPosteriorException(anioActual);
		}
		HandlerUsuario hu = HandlerUsuario.getInstance();
		Paciente p = (Paciente) hu.obtenerPaciente(nicknamePaciente);
		if (p.tieneBeneficio(anio)) {
			throw new BeneficioAnualRepetidoException(anio); 
		}
		p.crearBeneficioAnual(anio, cantOrdenes, cantTickets);
	}
	
	@Override
	public void editarBeneficioAnual(String nicknamePaciente, int anio, int cantOrdenes, int cantTickets) {
		HandlerUsuario hu = HandlerUsuario.getInstance();
		Paciente p = (Paciente) hu.obtenerPaciente(nicknamePaciente);
		p.editarBeneficioAnual(anio, cantOrdenes, cantTickets);
	}
	

	
	@Override
	public DTBeneficioAnual getDTBeneficioAnualPacienteAnio(String nickPaciente, int anio) {
		HandlerUsuario hu = HandlerUsuario.getInstance();
		Paciente p = (Paciente) hu.obtenerPaciente(nickPaciente);
		return p.getDTBeneficioAnual(anio);
	}
		


	
	@Override
	public List<DTBeneficioAnual> listarBeneficioAnuales(String nickname) {
		HandlerUsuario hu = HandlerUsuario.getInstance();
		Paciente p = (Paciente) hu.obtenerPaciente(nickname);
		return p.listarBeneficiosAnual();
	}
	
	public List<DTBeneficioAnual> listarBeneficioAnualesConOrdenesDisponibles(String nickname) {
		HandlerUsuario hu = HandlerUsuario.getInstance();
		Paciente p = (Paciente) hu.obtenerPaciente(nickname);
		return p.listarBeneficiosAnualConOrdenesDisponibles();
	}
	
	public void editarMedico(String nickname, String nombre, String apellido, String registro, Mes licencia, 
	                          float costoAdicional, String web, List<String> especialidades, String imagen) throws EspecialidadEnUsoException {
	    HandlerUsuario hu = HandlerUsuario.getInstance();
	    Usuario u = hu.obtenerMedico(nickname);
	    Medico m = (Medico) u;
	    
	    HandlerEspecialidades he = HandlerEspecialidades.getInstance();
	    List<String> especialidadesActuales = m.getEspecialidades();
	    if (especialidadesActuales != null) {
	    for (String especialidadVieja : especialidadesActuales) {
	        if (especialidades!=null && !especialidades.contains(especialidadVieja)) {
	            Especialidad objEspecialidadVieja = he.find(especialidadVieja);
	            if (objEspecialidadVieja != null && m.tieneConsultaConEspecialidad(objEspecialidadVieja)) {
	                throw new EspecialidadEnUsoException(especialidadVieja);
	            }
	        } 
	    }
	    }
	    
	    List<Especialidad> listaEspecialidades = new ArrayList<>();
	    if (especialidades != null)
	    {
	    for (String especialidad : especialidades) {
	        Especialidad objEspecialidad = he.find(especialidad);
	        if (objEspecialidad != null) {
	            listaEspecialidades.add(objEspecialidad);
	        }
	    
	    }
	    }
	    m.setFoto(imagen);
	    m.setNombre(nombre);
	    m.setApellido(apellido);
	    m.setNroRegistro(registro);
	    m.setLicencia(licencia);
	    m.setCostoAdicional(costoAdicional);
	    m.setSitioWeb(web);
	    m.setEspecialidades(listaEspecialidades);
	}
	
 	@Override
	public String verificarCredenciales(String nickname, String contrasena) throws UsuarioContrasenaInvalidaException {
 	
 	HandlerUsuario hu = HandlerUsuario.getInstance();
 	Usuario usuario = hu.obtenerUsuario(nickname);
 	if (usuario == null || !usuario.getContrasena().equals(contrasena)) 
 		{throw new UsuarioContrasenaInvalidaException();
 		}
 	if (usuario instanceof Medico)
 		return "medico";
 	else {return "paciente";
 	}
 	}

 
public void modificarContrasena(String nick, String nueva, String confirmar) throws ContrasenaConfirmarException {
	HandlerUsuario hu = HandlerUsuario.getInstance();
	Usuario usuario = hu.obtenerUsuario(nick);
	if (usuario == null || !nueva.equals(confirmar)) 
		throw new ContrasenaConfirmarException();
	else {
		usuario.setContrasena(nueva);
	}
}
}
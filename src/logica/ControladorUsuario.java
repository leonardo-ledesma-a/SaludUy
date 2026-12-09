package logica;

import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.List;


import datatypes.DTBeneficioAnual;
import datatypes.DTCertificado;
import datatypes.DTMedico;
import datatypes.DTPaciente;
import datatypes.DTConsulta;
import datatypes.DTDetalleConsulta;
import datatypes.DTMedicamento;
import datatypes.DTDiaConsulta;
import datatypes.DTDetalleConsulta;
import datatypes.DTReservaArchivada;

import excepciones.EspecialidadEnUsoException;
import excepciones.SinBeneficioAnualException;
import excepciones.SinTicketsDisponiblesException;
import excepciones.ReservaNoDetalladaException;
import excepciones.YaExisteDetalleConsultaException;
import excepciones.NoExisteDetalleConsultaException;
import excepciones.MedicamentoVencidoException;
import excepciones.ElPacienteNoAsistioException;
import excepciones.FechaDebeSerPosteriorException;

import datatypes.DTConsultaArchivada;
import datatypes.DTReserva;
import datatypes.DTUsuario;
import datatypes.EstadoConsulta;
import datatypes.DTBeneficioAnual;
import datatypes.Mes;
import excepciones.PacienteYaTieneReservaException;
import excepciones.SinCuposDisponiblesException;
import excepciones.UsuarioContrasenaInvalidaException;
import excepciones.UsuarioNoExisteException;
import excepciones.UsuarioRepetidoException;
import excepciones.BeneficioAnualRepetidoException;
import excepciones.ContrasenaConfirmarException;
import excepciones.BeneficioAnualAnioPosteriorException;
import excepciones.LaConsultaNoPuedeArchivarseException;

@SuppressWarnings("unused")
public class ControladorUsuario implements IControladorUsuario{
	
	@Override
	public void altaPaciente(String nickname, String nombre, String apellido, String correo,
			  				 LocalDate fechaNacimiento, String cedula, LocalDate fechaIngreso, String antecedentes, 
			  				 String contrasena, String foto) throws UsuarioRepetidoException  {
		HandlerUsuario husr = HandlerUsuario.getInstance();
		
		String excepcion = "";
		int caso = husr.existeNicknameCorreo(nickname, correo);
		if (caso == 1) {excepcion = "nickname";
		}
		if (caso == 2) {excepcion = "correo";
		}
		if (caso == 3) {excepcion = "nickname y correo";
		}
		if (caso != 0) {throw new UsuarioRepetidoException(excepcion);
		}
		
		Paciente pac = new Paciente(nickname, nombre , apellido, correo, fechaNacimiento, fechaIngreso, cedula, antecedentes, contrasena, foto);
		husr.agregarPaciente(pac);
		}
	
	
	@Override
	public void altaMedico(String nickname, String nombre, String apellido, String correo, String registro,
						  Mes licencia, float costoAdicional, String web, List<String> especialidades,
						  String contrasena, String foto) throws UsuarioRepetidoException {
		
		HandlerUsuario husr = HandlerUsuario.getInstance();
		String excepcion = "";
		int caso = husr.existeNicknameCorreo(nickname, correo);
		if (caso == 1) {excepcion = "nickname";
		}
		if (caso == 2) {excepcion = "correo";
		}
		if (caso == 3) {excepcion = "nickname y correo";
		}
		if (caso != 0) {throw new UsuarioRepetidoException(excepcion);
		}
		
		HandlerEspecialidades hesp = HandlerEspecialidades.getInstance();
		List<Especialidad> listaEspecialidades = new ArrayList<>() ;
		for (String especialidad : especialidades) {
			Especialidad objEspecialidad = hesp.find(especialidad);
				if (objEspecialidad != null) {
					listaEspecialidades.add(hesp.find(especialidad));
				}
			}
			Medico med = new Medico(nickname, nombre, apellido, correo, registro, licencia, costoAdicional, web, listaEspecialidades, contrasena, foto);
			husr.agregarMedico(med);
		}

	@Override
	public List<DTPaciente> listarPacientes() {
		HandlerUsuario husr = HandlerUsuario.getInstance();
		List<DTPaciente> pacientes = husr.listarPacientes();
		return pacientes;
	}
	
	@Override
	public List<DTMedico> listarMedicos(){
		HandlerUsuario husr= HandlerUsuario.getInstance();
		List<DTMedico> medicos= husr.listarMedicos();
		return medicos;
	}

	@Override
	public boolean altaReserva(String nicknamePaciente, String nombreConsulta, LocalDate fecha,
			float costoReserva, int anioBeneficio) throws PacienteYaTieneReservaException, SinCuposDisponiblesException, UsuarioNoExisteException {
		
		HandlerUsuario husr = HandlerUsuario.getInstance();
		Paciente pac = (Paciente) husr.obtenerPaciente(nicknamePaciente);
		int edadPaciente = Period.between(pac.getFechaNacimiento(), LocalDate.now()).getYears();	//edad del paciente
		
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
		Reserva res = pac.crearReserva(nombreConsulta, fecha, nroPaciente, costoReserva, anioBeneficio);
		return hdc.agregarReservaConsulta(res, nombreConsulta);
		
	}

	@Override
	public List<DTReserva> listarReservas(String nickname) throws UsuarioNoExisteException{
		HandlerUsuario husr = HandlerUsuario.getInstance();
		Paciente pac = (Paciente) husr.obtenerUsuario(nickname);
		List<DTReserva> reservas = pac.obtenerReservas();
		return reservas;
	}

	@Override
	public List<DTUsuario> listarUsuarios() {
		HandlerUsuario husr = HandlerUsuario.getInstance();
		return husr.listarUsuarios();
	}

	@Override
	public DTUsuario seleccionarUsuario(String nickname) throws UsuarioNoExisteException {
		HandlerUsuario husr = HandlerUsuario.getInstance();
		Usuario usr = husr.obtenerUsuario(nickname);
		return usr.obtenerDTUsuario();
	}

	@Override
	public void editarPaciente(String nickname, String nombre, String apellido, LocalDate fechaNacimiento,
	                            LocalDate fechaIngreso, String cedula, String antecedentes, String imagen) throws UsuarioNoExisteException{
	    HandlerUsuario husr = HandlerUsuario.getInstance();
	    Usuario usr = husr.obtenerPaciente(nickname);
	    Paciente pac = (Paciente) usr;
	    pac.setNombre(nombre);
	    pac.setApellido(apellido);
	    pac.setFechaNacimiento(fechaNacimiento);
	    pac.setCi(cedula);
	    pac.setFechaIngreso(fechaIngreso);
	    pac.setAntecedentes(antecedentes);
	    pac.setFoto(imagen);
	}	
	

	@Override
	public void altaBeneficioAnual(String nicknamePaciente, int anio, int cantOrdenes, int cantTickets) throws BeneficioAnualRepetidoException, BeneficioAnualAnioPosteriorException, UsuarioNoExisteException {
		int anioActual = LocalDate.now().getYear();
		if (anio > anioActual) {
			throw new BeneficioAnualAnioPosteriorException(anioActual);
		}
		HandlerUsuario husr = HandlerUsuario.getInstance();
		Paciente pac = (Paciente) husr.obtenerPaciente(nicknamePaciente);
		if (pac.tieneBeneficio(anio)) {
			throw new BeneficioAnualRepetidoException(anio); 
		}
		pac.crearBeneficioAnual(anio, cantOrdenes, cantTickets);
	}
	
	@Override
	public void editarBeneficioAnual(String nicknamePaciente, int anio, int cantOrdenes, int cantTickets) throws UsuarioNoExisteException{
		HandlerUsuario husr = HandlerUsuario.getInstance();
		Paciente pac = (Paciente) husr.obtenerPaciente(nicknamePaciente);
		pac.editarBeneficioAnual(anio, cantOrdenes, cantTickets);
	}
	

	
	@Override
	public DTBeneficioAnual getDTBeneficioAnualPacienteAnio(String nickPaciente, int anio) throws UsuarioNoExisteException {
		HandlerUsuario husr = HandlerUsuario.getInstance();
		Paciente pac = (Paciente) husr.obtenerPaciente(nickPaciente);
		return pac.getDTBeneficioAnual(anio);
	}
		


	
	@Override
	public List<DTBeneficioAnual> listarBeneficioAnuales(String nickname) throws UsuarioNoExisteException {
		HandlerUsuario husr = HandlerUsuario.getInstance();
		Paciente pac = (Paciente) husr.obtenerPaciente(nickname);
		return pac.listarBeneficiosAnual();
	}
	
	@Override
	public List<DTBeneficioAnual> listarBeneficioAnualesConOrdenesDisponibles(String nickname) throws UsuarioNoExisteException {
		HandlerUsuario husr = HandlerUsuario.getInstance();
		Paciente pac = (Paciente) husr.obtenerPaciente(nickname);
		return pac.listarBeneficiosAnualConOrdenesDisponibles();
	}
	
	@Override
	public void editarMedico(String nickname, String nombre, String apellido, String registro, Mes licencia, 
	                          float costoAdicional, String web, List<String> especialidades, String imagen) throws EspecialidadEnUsoException, UsuarioNoExisteException {
	    HandlerUsuario husr = HandlerUsuario.getInstance();
	    Usuario usr = husr.obtenerMedico(nickname);
	    Medico med = (Medico) usr;
	    
	    HandlerEspecialidades hesp = HandlerEspecialidades.getInstance();
	    List<String> especialidadesActuales = med.getEspecialidades();
	    if (especialidadesActuales != null) {
	    for (String especialidadVieja : especialidadesActuales) {
	        if (especialidades!=null && !especialidades.contains(especialidadVieja)) {
	            Especialidad objEspecialidadVieja = hesp.find(especialidadVieja);
	            if (objEspecialidadVieja != null && med.tieneConsultaConEspecialidad(objEspecialidadVieja)) {
	                throw new EspecialidadEnUsoException(especialidadVieja);
	            }
	        } 
	    }
	    }
	    
	    List<Especialidad> listaEspecialidades = new ArrayList<>();
	    if (especialidades != null)
	    {
	    for (String especialidad : especialidades) {
	        Especialidad objEspecialidad = hesp.find(especialidad);
	        if (objEspecialidad != null) {
	            listaEspecialidades.add(objEspecialidad);
	        }
	    
	    }
	    }
	    med.setFoto(imagen);
	    med.setNombre(nombre);
	    med.setApellido(apellido);
	    med.setNroRegistro(registro);
	    med.setLicencia(licencia);
	    med.setCostoAdicional(costoAdicional);
	    med.setSitioWeb(web);
	    med.setEspecialidades(listaEspecialidades);
	}
	
	/*@Override
	public String verificarCredencialesSoloPaciente (String nickname, String contrasena) throws UsuarioContrasenaInvalidaException {
	HandlerUsuario husr = HandlerUsuario.getInstance();
	Paciente usuario = (Paciente) husr.obtenerPaciente(nickname);
	if (usuario == null || !usuario.getContrasena().equals(contrasena))
 		{throw new UsuarioContrasenaInvalidaException();}
	
	return "paciente";
	}*/
	
 	@Override
	public String verificarCredenciales(String nickname, String contrasena) throws UsuarioContrasenaInvalidaException, UsuarioNoExisteException {
 	
 	HandlerUsuario husr = HandlerUsuario.getInstance();
 	Usuario usuario = husr.obtenerUsuario(nickname);
 	if (usuario == null || !usuario.getContrasena().equals(contrasena)) 
 		{throw new UsuarioContrasenaInvalidaException();
 		}
 	if (usuario instanceof Medico)
 		return "medico";
 	else {return "paciente";
 	}
 	}

 	@Override
 	public void modificarContrasena(String nick, String nueva, String confirmar) throws ContrasenaConfirmarException, UsuarioNoExisteException {
 		HandlerUsuario husr = HandlerUsuario.getInstance();
 		Usuario usuario = husr.obtenerUsuario(nick);
		if (usuario == null || !nueva.equals(confirmar)) 
			throw new ContrasenaConfirmarException();
		else {
			usuario.setContrasena(nueva);
		}
 	}
 	
 	@Override
 	public List<DTConsulta> listarConsultasMedico(String nicknameMedico) throws UsuarioNoExisteException {
 		HandlerUsuario husr = HandlerUsuario.getInstance();
 		Medico medico = (Medico) husr.obtenerMedico(nicknameMedico);
 		return medico.obtenerConsultas();
 	}
 	
 	@Override
 	public DTReserva seleccionarReserva(String nicknamePaciente, String nombreConsulta) throws UsuarioNoExisteException {
 		HandlerUsuario husr = HandlerUsuario.getInstance();
 		Paciente paciente = (Paciente) husr.obtenerPaciente(nicknamePaciente);
 		for (DTReserva dr : paciente.obtenerReservas()) {
 			if (dr.getNombreConsulta().equals(nombreConsulta)) {
 				return dr;
 			}
 		}
 		return null;
 	}
 	
 	@Override
	public DTDetalleConsulta consultarDetalleConsulta(DTReserva reserva) throws NoExisteDetalleConsultaException,UsuarioNoExisteException {
 		if (reserva != null) {
			HandlerUsuario husr = HandlerUsuario.getInstance();
			Paciente paciente = (Paciente) husr.obtenerUsuario(reserva.getNicknamePaciente());
			for (Reserva r: paciente.getReservas()) {
				if (r.getNombreConsulta().equals(reserva.getNombreConsulta())) {
					DetalleConsulta detalle = r.getDetalleConsulta();
					if (detalle != null) {
						return detalle.getDTDetalleConsulta();				
					} else {
						throw new NoExisteDetalleConsultaException();
					}
				}
			}
		}
 		throw new NoExisteDetalleConsultaException();
 	}
	
	@Override
	public List<DTConsulta> listarConsultasAsistidas(String nickname) throws UsuarioNoExisteException {
		HandlerUsuario husr = HandlerUsuario.getInstance();
		Paciente paciente = (Paciente) husr.obtenerPaciente(nickname);
		return paciente.listarConsultasAsistidas();
		}
	
	@Override
	public DTConsulta seleccionarConsultaAsistida(String nickname, String nombreConsulta) throws UsuarioNoExisteException {
		HandlerUsuario husr = HandlerUsuario.getInstance();
		Paciente paciente = (Paciente) husr.obtenerPaciente(nickname);
		return paciente.seleccionarConsultaAsistida(nombreConsulta);
	}
	
	@Override
	public void valorarConsulta(String nickname, String nombreConsulta, int calificacion) throws UsuarioNoExisteException {
		HandlerUsuario husr = HandlerUsuario.getInstance();
		Paciente paciente = (Paciente) husr.obtenerPaciente(nickname);
		paciente.valorarConsulta(nombreConsulta, calificacion);
	}
	
	@Override
	public boolean yaCalificado(String nickname, String nombreConsulta) throws UsuarioNoExisteException {
		HandlerUsuario husr = HandlerUsuario.getInstance();
		Paciente paciente = (Paciente) husr.obtenerPaciente(nickname);
		return paciente.yaCalificado(nombreConsulta);
	}
	
	@Override
	public List<DTMedicamento> listarMedicamentos(String nicknamePaciente) throws UsuarioNoExisteException {
		HandlerUsuario husr= HandlerUsuario.getInstance();
		Paciente paciente= (Paciente) husr.obtenerPaciente(nicknamePaciente);
		return paciente.obtenerTodosLosMedicamentos();
	}
	
	@Override
	public List<DTBeneficioAnual> listarBeneficiosConTickets(String nicknamePaciente) throws UsuarioNoExisteException { //para q elija si usar ben anual para el medicamento
	    Paciente paciente = (Paciente) HandlerUsuario.getInstance().obtenerPaciente(nicknamePaciente);
	    return paciente.listarBeneficiosAnualConTicketsDisponibles();
	}
	
	@Override
	public void solicitarMedicamentoADomicilio(String nicknamePaciente, int idMed , LocalDate fechaEntrega, String direccion, int anioBeneficio) throws ReservaNoDetalladaException, SinBeneficioAnualException, SinTicketsDisponiblesException, MedicamentoVencidoException, UsuarioNoExisteException {			

		HandlerUsuario hu = HandlerUsuario.getInstance();
		Paciente paciente = (Paciente) hu.obtenerPaciente(nicknamePaciente);
		paciente.solicitarMedicamento(direccion, fechaEntrega, idMed, anioBeneficio);
	}
	
	@Override
	public void altaDetallesConsulta(String nickMedico, String nicknamePaciente, String nombreConsulta, boolean asistio, String motivoConsulta, String diagnostico) throws YaExisteDetalleConsultaException, UsuarioNoExisteException {
		HandlerUsuario hu = HandlerUsuario.getInstance();
		Medico m = (Medico) hu.obtenerMedico(nickMedico);
		Consulta c = m.obtenerConsulta(nombreConsulta);
		Reserva r = c.getReservaConsultaPaciente(nicknamePaciente);
		if (r.getDetalleConsulta() != null) {
			throw new YaExisteDetalleConsultaException();
		}
		else {
			r.ingresarDetalles(asistio, motivoConsulta, diagnostico);
		}
	}
	
	@Override
	public void recetarMedicamento(String nickMedico, String nickPaciente, String nombreConsulta, String nombreMedicamento, String posologia)
									throws NoExisteDetalleConsultaException, ElPacienteNoAsistioException, UsuarioNoExisteException {
	
		HandlerUsuario hu = HandlerUsuario.getInstance();
		Medico medico = (Medico) hu.obtenerMedico(nickMedico);
		Consulta consulta = medico.obtenerConsulta(nombreConsulta);
		Reserva reserva = consulta.getReservaConsultaPaciente(nickPaciente);
		DetalleConsulta detalle = reserva.getDetalleConsulta();
		
		if (detalle == null) {throw new NoExisteDetalleConsultaException();}
		if (!detalle.getAsistencia()) {throw new ElPacienteNoAsistioException();}
		
		Medicamento med = detalle.recetarMedicamento(nombreMedicamento, posologia);
		Paciente pac = (Paciente) hu.obtenerUsuario(nickPaciente);
		pac.setMedicamento(med);
	}
	
	@Override
	public void archivarConsulta(String nickMedico, String nombreConsulta) throws LaConsultaNoPuedeArchivarseException, UsuarioNoExisteException {
		HandlerUsuario hu = HandlerUsuario.getInstance();
		Medico medico = (Medico) hu.obtenerMedico(nickMedico);
		Consulta c = medico.obtenerConsulta(nombreConsulta);
		// Verificamos que la consulta pueda archivarse
		if (c == null ||c.getEstadoActual() != EstadoConsulta.Aceptada ||!c.getFecha().isBefore(LocalDate.now())) {
			throw new LaConsultaNoPuedeArchivarseException();
		}
		// Primero guardamos la consulta en HSQLDB
		PersistenciaArchivados persistencia =new PersistenciaArchivados();
		persistencia.guardarConsulta(c);
		// si se guardo correct => actualizamos su estado
    	//c.setEstadoActual(EstadoConsulta.valueOf("Archivada")); ya que las consutas no estan mas en memoria
    	c.getDiaConsulta().eliminarConsulta(c.getNombre());
    	medico.eliminarConsulta(c.getNombre());
    	for (Reserva r : c.getReservas()) {
    	    r.getPaciente().eliminarReserva(c.getNombre());
    	}
    	c.desasociarDiaConsulta();
	}
	//consultar los historiales mediante JPA, sin depender de las colecciones en memoria.

	@Override
	public List<DTConsultaArchivada> listarConsultasArchivadasMedico(String nickname) {
		PersistenciaArchivados persistencia = new PersistenciaArchivados();
		List<ConsultaArchivada> consultas =persistencia.obtenerConsultasArchivadasMedico(nickname);
		List<DTConsultaArchivada> resultado = new ArrayList<>();
		for (ConsultaArchivada c : consultas) {
			DTConsultaArchivada dt = new DTConsultaArchivada(
            c.getNombre(),
            c.getFechaConsulta(),
            c.getFechaArchivo(),
            c.getNumeroSala(),
            c.getCantidadNumeros(),
            c.getCosto(),
            c.getNombreDiaConsulta(),
            c.getMedico().getNickname()
			);
			resultado.add(dt);
		}
		return resultado;
	}
	@Override
	public List<DTConsultaArchivada> listarConsultasArchivadasPaciente(String nickname) {
		PersistenciaArchivados persistencia = new PersistenciaArchivados();
		List<ConsultaArchivada> consultas =
        persistencia.obtenerConsultasArchivadasPaciente(nickname);
		List<DTConsultaArchivada> resultado = new ArrayList<>();
		for (ConsultaArchivada c : consultas) {
			DTConsultaArchivada dt = new DTConsultaArchivada(
					c.getNombre(),
					c.getFechaConsulta(),
					c.getFechaArchivo(),
					c.getNumeroSala(),
					c.getCantidadNumeros(),
					c.getCosto(),
					c.getNombreDiaConsulta(),
					c.getMedico().getNickname()
					);
			resultado.add(dt);
		}
		return resultado;
	}
	@Override
	public List<DTReservaArchivada> listarReservasArchivadasConsultaMedico(String nickMedico, String nombreConsulta) {
		PersistenciaArchivados persistencia = new PersistenciaArchivados();
		// Comprobamos que la consulta archivada pertenezca al médico.
		boolean esPropietario = persistencia.obtenerConsultasArchivadasMedico(nickMedico).stream().anyMatch(c -> c.getNombre().equals(nombreConsulta));
		if (!esPropietario) {
			throw new SecurityException("El médico no tiene acceso a esta consulta archivada.");
		}
		List<DTReservaArchivada> resultado = new ArrayList<>();
		for (ReservaArchivada r :persistencia.obtenerReservasArchivadasConsulta(nombreConsulta)) {
			DTReservaArchivada dt = new DTReservaArchivada(
					r.getPaciente().getNickname(),
					nombreConsulta,
					r.isUsaBeneficio(),
					r.getNumero(),
					r.getFechaReserva(),
					r.getCosto(),
					r.isAsiste(),
					r.getMotivo(),
					r.getDiagnostico()
					);
			resultado.add(dt);
		}
		return resultado;
	}

	@Override
	public DTReservaArchivada obtenerReservaArchivadaPaciente(String nickPaciente, String nombreConsulta) {
		PersistenciaArchivados persistencia = new PersistenciaArchivados();
		ReservaArchivada r = persistencia.obtenerReservaArchivadaPaciente(nickPaciente, nombreConsulta);
		if (r == null) {
			return null;
		}
		return new DTReservaArchivada(
				r.getPaciente().getNickname(),
				r.getConsulta().getNombre(),
				r.isUsaBeneficio(),
				r.getNumero(),
				r.getFechaReserva(),
				r.getCosto(),
				r.isAsiste(),
				r.getMotivo(),
				r.getDiagnostico()
				);
	}
	
	@Override
	public DTCertificado getDatosCertificado(String nickPaciente, String nombreConsulta) throws UsuarioNoExisteException {
		HandlerUsuario hu = HandlerUsuario.getInstance();
		Paciente paciente = (Paciente) hu.obtenerPaciente(nickPaciente);
		
		HandlerDiaConsulta hdc = HandlerDiaConsulta.getInstance();
		DTConsulta dtconsulta = hdc.seleccionarConsulta(nombreConsulta);
		
		DTDiaConsulta dtdiaconsulta = hdc.getDTDiaConsulta(dtconsulta.getNombreDia());
		
		String nombrePaciente = paciente.getNombre() + " " + paciente.getApellido();
		String fecha = dtconsulta.getFecha().toString();
		String hora = dtdiaconsulta.getHoraInicio().toString();
		String clinica = dtdiaconsulta.getClinica();
		DTCertificado datos = new DTCertificado(nombrePaciente, fecha, hora, clinica);
		
		return datos;
	}
	
	@Override
	
	public boolean existeNickname(String nick) {
		HandlerUsuario hu = HandlerUsuario.getInstance();
		return hu.existeNickname(nick);
	}
	
	@Override 
	
	public boolean existeCorreo(String correo) {
		HandlerUsuario hu = HandlerUsuario.getInstance();
		return hu.existeCorreo(correo);
	}

}

	

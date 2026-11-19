package publicar;

import jakarta.xml.ws.Endpoint;
import jakarta.jws.WebService;
import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.soap.SOAPBinding;

import logica.Fabrica;
import logica.IControladorClinica;
import logica.IControladorDiaConsulta;
import logica.IControladorEspecialidad;
import logica.IControladorUsuario;
import utilidades.AlmacenImagenes;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


import datatypes.DTBeneficioAnual;
import datatypes.DTCertificado;
import datatypes.DTClinica;
import datatypes.DTConsulta;
import datatypes.DTConsultaArchivada;
import datatypes.DTDetalleConsulta;
import datatypes.DTDiaConsulta;
import datatypes.DTDiaConsultaDetallado;
import datatypes.DTPaciente;
import datatypes.DTReserva;
import datatypes.DTReservaArchivada;
import datatypes.DTUsuario;
import datatypes.DiaSemana;
import datatypes.DTMedicamento;
import datatypes.Mes;
import excepciones.BeneficioAnualAnioPosteriorException;
import excepciones.BeneficioAnualRepetidoException;
import excepciones.ClinicaRepetidaException;
import excepciones.ConsultaRepetidaException;
import excepciones.ContrasenaConfirmarException;
import excepciones.DiaConsultaRepetidoException;
import excepciones.ElPacienteNoAsistioException;
import excepciones.EspecialidadEnUsoException;
import excepciones.EspecialidadRepetidaException;
import excepciones.FechaDebeSerPosteriorException;
import excepciones.FechaNoCoincideException;
import excepciones.LaConsultaNoPuedeArchivarseException;
import excepciones.MedicamentoVencidoException;
import excepciones.MedicoNoTieneEspecialidadException;
import excepciones.NoExisteDetalleConsultaException;
import excepciones.PacienteYaTieneReservaException;
import excepciones.ReservaNoDetalladaException;
import excepciones.SinBeneficioAnualException;
import excepciones.SinCuposDisponiblesException;
import excepciones.SinTicketsDisponiblesException;
import excepciones.UsuarioContrasenaInvalidaException;
import excepciones.UsuarioNoExisteException;
import excepciones.UsuarioRepetidoException;
import excepciones.YaExisteDetalleConsultaException;


@WebService
@SOAPBinding(style = SOAPBinding.Style.RPC, parameterStyle = SOAPBinding.ParameterStyle.WRAPPED)
public class Publicador {
	private IControladorUsuario icu;
	private IControladorDiaConsulta icdc;
	private IControladorClinica icc;
	private IControladorEspecialidad ice;
	private AlmacenImagenes almacen;
	
	private Endpoint endpoint = null;
	
	//Constructor vacío 
	public Publicador() {
		this(new AlmacenImagenes());
	}
	
	//Constructor que inicializa los controladores
	public Publicador(AlmacenImagenes almacen) {
		Fabrica fabrica = Fabrica.getInstance();
		icu = fabrica.getIControladorUsuario();
		icdc = fabrica.getIControladorDiaConsulta();
		icc = fabrica.getIControladorClinica();
		ice = fabrica.getIControladorEspecialidad();
		this.almacen = almacen;
	}
	
	//Operaciones para publicar
	
	//Método para publicar la URL que va a reponder (no hay que hardcodearlo)
	@WebMethod(exclude = true)
	public void publicar() {
		String url = cargarUrl();
	    endpoint = Endpoint.publish(url, this);
	    System.out.println("Web Service publicado en: " + url);
	}
	
	@WebMethod(exclude = true)
	public void detener() {
	    if (endpoint != null && endpoint.isPublished()) endpoint.stop();
	}
	
	private Properties cargarProps() {
		String ruta = System.getProperty("user.home")
                + "/.saludUy/servidor.properties";

    Properties props = new Properties();

    try (InputStream in = new FileInputStream(ruta)) {
        props.load(in);
    } catch (IOException e) {
        throw new RuntimeException(
            "No se pudo leer el archivo de configuración: " + ruta, e);
    }

    return props;
	}
	
	private String cargarUrl() {
	    Properties props = cargarProps();
	    String url = props.getProperty("publicador.url");
	    if (url == null || url.isBlank()) {
	        throw new RuntimeException(
	            "Falta la propiedad 'publicador.url' en servidor.properties");
	    }
	    return url.trim();
	}
	
	//Para las imagenes
	
	@WebMethod
	public byte[] getFile(@WebParam(name = "fileName") String name) throws IOException {
	    return almacen.getFile(name);
	}
	
	@WebMethod
	public String guardarImagen(
			@WebParam (name = "contenido") byte[] contenido,
			@WebParam (name = "nombreOriginal") String nombreOriginal)
				throws IOException {
		return almacen.guardarImagen(contenido, nombreOriginal);
	}
	
	
	//CONTROLADOR USUARIO
	
	
	@WebMethod
	public DTUsuario seleccionarUsuario(@WebParam (name = "nickname") String nickname) throws UsuarioNoExisteException {
		return icu.seleccionarUsuario(nickname);
	}
	
	@WebMethod
	public DTPaciente[] listarPacientes() {
		return icu.listarPacientes().toArray(new DTPaciente[0]);
	}
	
	@WebMethod
	public void altaBeneficioAnual(
			@WebParam (name = "nicknamePaciente") String nicknamePaciente,
			@WebParam (name = "anio") int anio,
			@WebParam (name = "cantOrdenes") int cantOrdenes,
			@WebParam (name = "cantTickets") int cantTickets) 
					throws BeneficioAnualRepetidoException, BeneficioAnualAnioPosteriorException, UsuarioNoExisteException {
		icu.altaBeneficioAnual(nicknamePaciente, anio, cantOrdenes, cantTickets);
	}
	
	@WebMethod
	public void editarBeneficioAnual(
			@WebParam(name = "nicknamePaciente") String nicknamePaciente,
			@WebParam(name = "anio") int anio,
			@WebParam(name = "cantOrdenes") int cantOrdenes,
			@WebParam(name = "cantTickets") int cantTickets) throws UsuarioNoExisteException {
		icu.editarBeneficioAnual(nicknamePaciente, anio, cantOrdenes, cantTickets);
	}
	
	@WebMethod
	public DTBeneficioAnual[] listarBeneficioAnuales(String nickname) throws UsuarioNoExisteException {
		return icu.listarBeneficioAnuales(nickname).toArray(new DTBeneficioAnual[0]);
	}
	
	@WebMethod
	public DTBeneficioAnual[] listarBeneficioAnualesConOrdenesDisponibles(@WebParam (name = "nickname") String nickname) throws UsuarioNoExisteException {
		return icu.listarBeneficioAnuales(nickname).toArray(new DTBeneficioAnual[0]);
	}
	
	@WebMethod
	public boolean altaReserva( 
			@WebParam (name = "nicknamePaciente") String nicknamePaciente, 
			@WebParam (name = "nombreConsulta") String nombreConsulta, 
			@WebParam (name = "fecha") String fecha,
			@WebParam (name = "costoReserva") float costoReserva, 
			@WebParam (name = "anioBeneficio") int anioBeneficio) 
					throws PacienteYaTieneReservaException, SinCuposDisponiblesException, UsuarioNoExisteException {
		return icu.altaReserva(nicknamePaciente, nombreConsulta, LocalDate.parse(fecha), costoReserva, anioBeneficio);
	}
	
	@WebMethod
	public void editarMedico(
			@WebParam (name = "nickname") String nickname, 
			@WebParam (name = "nombre") String nombre, 
			@WebParam (name = "apellido") String apellido, 
			@WebParam (name = "registro") String registro, 
			@WebParam (name = "licencia") Mes licencia, 
			@WebParam (name = "costoAdicional") float costoAdicional, 
			@WebParam (name = "web") String web, 
			@WebParam (name = "especialidades") String[] especialidades, 
			@WebParam (name = "imagen") String imagen) 
					throws EspecialidadEnUsoException, UsuarioNoExisteException {
		List<String> listaEspecialidades = (especialidades != null) ? new ArrayList<>(Arrays.asList(especialidades)) : new ArrayList<>();
		icu.editarMedico(nickname, nombre, apellido, registro, licencia, costoAdicional, web, listaEspecialidades, imagen);
	}
	
	@WebMethod
	public void editarPaciente(
			@WebParam (name = "nickname") String nickname, 
			@WebParam (name = "nombre") String nombre, 
			@WebParam (name = "apellido") String apellido, 
			@WebParam (name = "fechaNacimiento") String fechaNacimiento, 
			@WebParam (name = "fechaIngreso") String fechaIngreso, 
			@WebParam (name = "cedula") String cedula, 
			@WebParam (name = "antecedentes") String antecedentes, 
			@WebParam (name = "imagen") String imagen) throws UsuarioNoExisteException {
		icu.editarPaciente(nickname, nombre, apellido, LocalDate.parse(fechaNacimiento), LocalDate.parse(fechaIngreso), cedula, antecedentes, imagen);
	}
	
	@WebMethod
	public void altaPaciente(
			@WebParam (name = "nickname") String nickname, 
			@WebParam (name = "nombre") String nombre, 
			@WebParam (name = "apellido") String apellido, 
			@WebParam (name = "correo") String correo, 
			@WebParam (name = "fechaNacimiento") String fechaNacimiento, 
			@WebParam (name = "cedula") String cedula, 
			@WebParam (name = "fechaIngreso") String fechaIngreso, 
			@WebParam (name = "antecedentes") String antecedentes, 
			@WebParam (name = "contrasena") String contrasena, 
			@WebParam (name = "foto") String foto) 
					throws UsuarioRepetidoException  {
		icu.altaPaciente(nickname, nombre, apellido, correo, LocalDate.parse(fechaNacimiento), cedula, LocalDate.parse(fechaIngreso), antecedentes, contrasena, foto);
	}
	
	@WebMethod
	public void altaMedico(
			@WebParam (name = "nickname") String nickname, 
			@WebParam (name = "nombre") String nombre, 
			@WebParam (name = "apellido") String apellido, 
			@WebParam (name = "correo") String correo,
			@WebParam (name = "registro") String registro, 
			@WebParam (name = "licencia") Mes licencia, 
			@WebParam (name = "costoAdicional") float costoAdicional, 
			@WebParam (name = "web") String web, 
			@WebParam (name = "especialidades") String[] especialidades,
			@WebParam (name = "contrasena") String contrasena, 
			@WebParam (name = "foto") String foto) 
					throws UsuarioRepetidoException {
		List<String> esp = (especialidades == null) ? new ArrayList<>() : new ArrayList<>(Arrays.asList(especialidades));
		if (web != null && web.isBlank()) {
			web = null;
		}
		icu.altaMedico(nickname, nombre, apellido, correo, registro, licencia, costoAdicional, web, esp, contrasena, foto);
	}
	
	@WebMethod
	public String verificarCredenciales(
			@WebParam (name = "nickname") String nickname, 
			@WebParam (name = "contrasena") String contrasena) 
					throws UsuarioContrasenaInvalidaException, UsuarioNoExisteException {
		return icu.verificarCredenciales(nickname, contrasena);
	}
	
	@WebMethod
	public void modificarContrasena(String nick, String nueva, String confirmar) throws ContrasenaConfirmarException, UsuarioNoExisteException {
		icu.modificarContrasena(nick, nueva, confirmar);
	}
	
	@WebMethod
	public void archivarConsulta(
			@WebParam (name = "nickMedico") String nickMedico, 
			@WebParam (name = "nombreConsulta") String nombreConsulta) 
					throws LaConsultaNoPuedeArchivarseException, UsuarioNoExisteException {
		icu.archivarConsulta(nickMedico, nombreConsulta);
	}
	
	@WebMethod
	public DTConsultaArchivada[] listarConsultasArchivadasMedico(String nickname) {
		return icu.listarConsultasArchivadasMedico(nickname).toArray(new DTConsultaArchivada[0]);
	}
	
	@WebMethod
	public DTConsultaArchivada[]  listarConsultasArchivadasPaciente(String nickname) {
		return icu.listarConsultasArchivadasPaciente(nickname).toArray(new DTConsultaArchivada[0]);
	}
	
	@WebMethod
	public DTReservaArchivada[] listarReservasArchivadasConsultaMedico(String nickMedico, String nombreConsulta) {
		return icu.listarReservasArchivadasConsultaMedico(nickMedico, nombreConsulta).toArray(new DTReservaArchivada[0]);
	}
	
	@WebMethod
	public DTReservaArchivada obtenerReservaArchivadaPaciente(String nickPaciente, String nombreConsulta) {
		return icu.obtenerReservaArchivadaPaciente(nickPaciente, nombreConsulta);
	}
	
	@WebMethod
	public DTUsuario[] listarUsuarios() {
		return icu.listarUsuarios().toArray(new DTUsuario[0]);
	}
	
	
	@WebMethod
	public DTReserva seleccionarReserva(String nicknamePaciente, String nombreConsulta) throws UsuarioNoExisteException {
		return icu.seleccionarReserva(nicknamePaciente, nombreConsulta);
	}
	
	@WebMethod
	public DTDetalleConsulta consultarDetalleConsulta(DTReserva reserva) throws NoExisteDetalleConsultaException, UsuarioNoExisteException {
		return icu.consultarDetalleConsulta(reserva);
	}
	
	@WebMethod
	public DTMedicamento[] listarMedicamentos(
		@WebParam (name = "nickPaciente") String nickname) throws UsuarioNoExisteException {
		return icu.listarMedicamentos(nickname).toArray(new DTMedicamento[0]);
	}
	
	@WebMethod
	public void recetarMedicamento(
			@WebParam ( name = "nickMedico") String nickMedico, 
			@WebParam ( name = "nickPaciente") String nickPaciente, 
			@WebParam ( name = "nombreConsulta")String nombreConsulta, 
			@WebParam ( name = "nombreMedicamento")String nombreMedicamento,
			@WebParam ( name = "posologia")String posologia) throws NoExisteDetalleConsultaException, ElPacienteNoAsistioException, UsuarioNoExisteException {
		icu.recetarMedicamento(nickMedico, nickPaciente, nombreConsulta, nombreMedicamento, posologia);	
	}
	
	@WebMethod
	public DTCertificado getDatosCertificado(
			@WebParam ( name = "nickPaciente")String nickPaciente, 
			@WebParam ( name = "nombreConsulta")String nombreConsulta) throws UsuarioNoExisteException {
		return icu.getDatosCertificado(nickPaciente, nombreConsulta);
	}
	
	@WebMethod
	public DTConsulta[] listarConsultasAsistidas(
			@WebParam ( name = "nickPaciente") String nickname) throws UsuarioNoExisteException {
		return icu.listarConsultasAsistidas(nickname).toArray(new DTConsulta[0]);
	}
	
	@WebMethod
	public DTConsulta seleccionarConsultaAsistida(
			@WebParam ( name = "nickPaciente") String nickname, 
			@WebParam ( name = "nombreConsulta") String nombreConsulta) throws UsuarioNoExisteException {
		return icu.seleccionarConsultaAsistida(nickname, nombreConsulta);
	}
	
	@WebMethod
	public void valorarConsulta(
			@WebParam ( name = "nickPaciente") String nickname, 
			@WebParam ( name = "nombreConsulta") String nombreConsulta, 
			@WebParam ( name = "calificacion") int calificacion) throws UsuarioNoExisteException {
		icu.valorarConsulta(nickname, nombreConsulta, calificacion);		
	}
	
	@WebMethod
	public void altaDetallesConsulta(
			@WebParam ( name = "nickMedico") String nickMedico,
			@WebParam ( name = "nickPacinte") String nicknamePaciente,		
			@WebParam ( name = "nomConsulta") String nombreConsulta,
			@WebParam ( name = "asistencia") boolean asistio,
			@WebParam ( name = "motivo") String motivoConsulta,
			@WebParam ( name = "diagnostico")  String diagnostico) throws YaExisteDetalleConsultaException, UsuarioNoExisteException { 
			
		icu.altaDetallesConsulta(nickMedico, nicknamePaciente, nombreConsulta, asistio, motivoConsulta, diagnostico);
	}
	
	@WebMethod
	public boolean yaCalificado(
			@WebParam ( name = "nicknamePaciente") String nicknamePaciente,
			@WebParam ( name = "nombreConsulta") String nombreConsulta) throws UsuarioNoExisteException {
		return icu.yaCalificado(nicknamePaciente, nombreConsulta);
	}
	
	@WebMethod
	public boolean existeNickname( 
			@WebParam ( name = "nick") String nick ) {
		return icu.existeNickname(nick);
	}
	
	@WebMethod
	public boolean existeCorreo( 
			@WebParam ( name = "correo") String correo) {
		return icu.existeCorreo(correo);
	}
	
	
	//------------------------------------------------------------------------------------------------------//
	
	
	//CONTROLADOR DIA CONSULTA
	
	@WebMethod
	public DTDiaConsulta[] listarDiasConsultas() {
		return icdc.listarDiasConsultas().toArray(new DTDiaConsulta[0]);
	}
	
	@WebMethod
	public void altaConsulta(
			@WebParam (name = "nombre") String nombre, 
			@WebParam (name = "fecha") String fecha, 
			@WebParam (name = "numSala") int numSala, 
			@WebParam (name = "nroDisp") int nroDisp, 
			@WebParam (name = "nickMedico") String nickMedico, 
			@WebParam (name = "nomDiaConsulta") String nomDiaConsulta, 
			@WebParam (name = "imagen") String imagen) 
					throws FechaNoCoincideException, MedicoNoTieneEspecialidadException, ConsultaRepetidaException, UsuarioNoExisteException {
		icdc.altaConsulta(nombre, LocalDate.parse(fecha), numSala, nroDisp, nickMedico, nomDiaConsulta, imagen);
	}
	
	@WebMethod
	public void altaDiaConsulta(
			@WebParam (name = "nombreDC") String nombreDC, 
			@WebParam (name = "descripcion") String descripcion, 
			@WebParam (name = "dia") DiaSemana dia, 
			@WebParam (name = "horaInicio") String horaInicio, 
			@WebParam (name = "clinica") String clinica, 
			@WebParam (name = "especialidad") String especialidad, 
			@WebParam (name = "imagen") String imagen) 
					throws DiaConsultaRepetidoException {
		icdc.altaDiaConsulta(nombreDC, descripcion, dia, LocalTime.parse(horaInicio), clinica, especialidad, imagen);
	}
	
	@WebMethod
	public DTConsulta[] listarConsultasDiaConsultaAceptadasConCupo(@WebParam (name = "nombreDiaConsulta") String nombreDiaConsulta){
		return icdc.listarConsultasDiaConsultaAceptadasConCupo(nombreDiaConsulta).toArray(new DTConsulta[0]);
	}
	
	@WebMethod
	public DTConsulta seleccionarConsulta(@WebParam (name = "nombreConsulta") String nombreConsulta) {
		return icdc.seleccionarConsulta(nombreConsulta);
	}
	
	@WebMethod
	public DTDiaConsultaDetallado getDTDiaConsultaDetalladoNombre(@WebParam (name = "nombreDia") String nombreDia) {
		return icdc.getDTDiaConsultaDetalladoNombre(nombreDia);
	}
	
	@WebMethod
	public DTConsulta[] listarTodasConsultasAceptada() {
		return icdc.listarTodasConsultasAceptada().toArray(new DTConsulta[0]);
	}
	
	@WebMethod
	public DTDiaConsultaDetallado getDTDiaConsultaDetalladoAceptadas(@WebParam (name = "nombreDia") String nombreDia) {
		return icdc.getDTDiaConsultaDetalladoAceptadas(nombreDia);
	}
	
	@WebMethod
	public DTConsulta[] filtrarConsultasAceptadasFechaCreciente(@WebParam (name = "query") String query) {
		return icdc.filtrarConsultasAceptadasFechaCreciente(query).toArray(new DTConsulta[0]);
	}

	@WebMethod
	public DTConsulta[]  filtrarConsultasAceptadasAZ(@WebParam (name = "query") String query) {
		return icdc.filtrarConsultasAceptadasAZ(query).toArray(new DTConsulta[0]);
	}


	@WebMethod
	public DTConsulta[]  filtrarConsultasAceptadasZA(@WebParam (name = "query") String query) {
		return icdc.filtrarConsultasAceptadasZA(query).toArray(new DTConsulta[0]);
	}


	@WebMethod
	public DTDiaConsulta[]  filtrarDiasConsultaFechaCreciente(@WebParam (name = "query") String query) {
		return icdc.filtrarDiasConsultaFechaCreciente(query).toArray(new DTDiaConsulta[0]);
	}


	@WebMethod
	public DTDiaConsulta[]  filtrarDiasConsultaAZ(@WebParam (name = "query") String query) {
		return icdc.filtrarDiasConsultaAZ(query).toArray(new DTDiaConsulta[0]);
	}
	
	@WebMethod
	public DTDiaConsulta[]  filtrarDiasConsultaZA(@WebParam (name = "query") String query) {
		return icdc.filtrarDiasConsultaZA(query).toArray(new DTDiaConsulta[0]);
	}

	//------------------------------------------------------------------------------------------------------//
	
	
	//CONTROLADOR CLINICA
	
	@WebMethod
	public void altaClinica(
			@WebParam (name = "nombreClinica") String nombreClinica, 
			@WebParam (name = "descripcion") String descripcion, 
			@WebParam (name = "direccion") String direccion, 
			@WebParam (name = "costoTicketMedicamento") float costoTicketMedicamento, 
			@WebParam (name = "costoOrdenConsulta") float costoOrdenConsulta, 
			@WebParam (name = "sitioWeb") String sitioWeb, 
			@WebParam (name = "foto") String foto) 
					throws ClinicaRepetidaException {
		if (sitioWeb != null && sitioWeb.isBlank()) {
			sitioWeb = null;
		}
		icc.altaClinica(nombreClinica, descripcion, direccion, costoTicketMedicamento, costoOrdenConsulta, sitioWeb, foto);
	}
	
	@WebMethod
	public String[] listarNombreClinicas(){
		return icc.listarNombreClinicas().toArray(new String[0]);
	}
	
	@WebMethod
	public DTClinica[] listarClinicas() {
		return icc.listarClinicas().toArray(new DTClinica[0]);
	}
	
	@WebMethod
	public DTClinica seleccionarClinica(@WebParam (name = "nombreClinica") String nombreClinica) {
		return icc.seleccionarClinica(nombreClinica);
	}
	
	
	//------------------------------------------------------------------------------------------------------//
	
	
	//CONTROLADOR ESPECIALIDAD
	
	@WebMethod
	public String[] getNombreEspecialidades() {
		return ice.getNombreEspecialidades();
	}
	
	@WebMethod
	public void crearEspecialidad(
			@WebParam (name = "nombre") String nombre, 
			@WebParam (name = "costo") float costo) 
					throws EspecialidadRepetidaException {
		ice.crearEspecialidad(nombre, costo);
	} 
	
	@WebMethod
	public DTConsulta[] listarConsultasPorEspecialidad(@WebParam (name = "nombreEspecialidad") String nombreEspecialidad) {
		return ice.listarConsultasPorEspecialidad(nombreEspecialidad).toArray(new DTConsulta[0]);
	}
	
	@WebMethod
	public DTDiaConsultaDetallado[] listarDiasPorEspecialidad(String nombreEspecialidad) {
		return ice.listarDiasPorEspecialidad(nombreEspecialidad).toArray(new DTDiaConsultaDetallado[0]);
	}
	
	@WebMethod
	public void solicitarMedicamentoADomicilio(
			@WebParam(name = "nickname") String nickname,
			@WebParam(name = "idMed") int idMed,
			@WebParam(name = "fechaEntrega") String fechaEntrega,
			@WebParam(name = "direccion") String direccion,
			@WebParam(name = "anioBeneficio") int anioBeneficio)
			throws ReservaNoDetalladaException, SinBeneficioAnualException,
			SinTicketsDisponiblesException, MedicamentoVencidoException, FechaDebeSerPosteriorException, UsuarioNoExisteException {
		icu.solicitarMedicamentoADomicilio(nickname, idMed, LocalDate.parse(fechaEntrega), direccion, anioBeneficio);
	}

	
	//------------------------------------------------------------------------------------------------------//
	
}

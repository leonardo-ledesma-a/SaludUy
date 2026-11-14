package publicar;

import jakarta.xml.ws.Endpoint;
import jakarta.jws.WebService;
import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.soap.SOAPBinding;

import logica.CargaDatos;
import logica.Fabrica;
import logica.IControladorClinica;
import logica.IControladorDiaConsulta;
import logica.IControladorEspecialidad;
import logica.IControladorUsuario;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.awt.image.BufferedImage;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ByteArrayInputStream;
import java.util.Properties;
import java.util.UUID;

import javax.imageio.ImageIO;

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
import excepciones.FechaNoCoincideException;
import excepciones.LaConsultaNoPuedeArchivarseException;
import excepciones.MedicoNoTieneEspecialidadException;
import excepciones.NoExisteDetalleConsultaException;
import excepciones.PacienteYaTieneReservaException;
import excepciones.SinCuposDisponiblesException;
import excepciones.UsuarioContrasenaInvalidaException;
import excepciones.UsuarioRepetidoException;


@WebService
@SOAPBinding(style = SOAPBinding.Style.RPC, parameterStyle = SOAPBinding.ParameterStyle.WRAPPED)
public class Publicador {
	private IControladorUsuario icu;
	private IControladorDiaConsulta icdc;
	private IControladorClinica icc;
	private IControladorEspecialidad ice;
	
	private Endpoint endpoint = null;
	
	//Constructor que inicializa los controladores
	public Publicador() {
		Fabrica fabrica = Fabrica.getInstance();
		icu = fabrica.getIControladorUsuario();
		icdc = fabrica.getIControladorDiaConsulta();
		icc = fabrica.getIControladorClinica();
		ice = fabrica.getIControladorEspecialidad();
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
	    if (endpoint != null) endpoint.stop();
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
	private Path resolver(String name) throws IOException {
		if (name == null || name.isBlank()) {
			throw new IOException("Nombre de archivo inválido");
		}
	    Properties props = cargarProps();
	    String dir = props.getProperty("imagenes.dir", "~/saludUyImg");
	    if (dir.startsWith("~")) {
	        dir = System.getProperty("user.home") + dir.substring(1);
	    }
	    Path base = Path.of(dir).toAbsolutePath().normalize();
	    Path archivo = base.resolve(name).normalize();
	    if (!archivo.startsWith(base)) {
	        throw new IOException("Nombre de archivo inválido: " + name);
	    }
	    return archivo;
	}
	
	@WebMethod
	public byte[] getFile(@WebParam(name = "fileName") String name) throws IOException {
	    Path archivo = resolver(name);
	    if (!Files.isRegularFile(archivo)) {
	        throw new IOException("Imagen no encontrada: " + name);
	    }
	    return Files.readAllBytes(archivo);
	}
	
	private void guardarFile(String name, byte[] contenido) throws IOException {
	    Path archivo = resolver(name);
	    Files.createDirectories(archivo.getParent());
	    Files.write(archivo, contenido, StandardOpenOption.CREATE_NEW, StandardOpenOption.WRITE);
	}
	
	@WebMethod
	public String guardarImagen(
			@WebParam (name = "contenido") byte[] contenido,
			@WebParam (name = "nombreOriginal") String nombreOriginal)
				throws IOException {
		if (contenido == null || contenido.length == 0) {
			throw new IllegalArgumentException("No se recibió ningún contenido");
		}
		
		if (contenido.length > 5 * 1024 * 1024) {
			throw new IllegalArgumentException("La imagen no puede superar los 5MB");
		}
		
		if (nombreOriginal == null || nombreOriginal.isBlank()) {
			throw new IllegalArgumentException("Nombre de archivo inválido");
		}
		
		int ultimoPunto = nombreOriginal.lastIndexOf(".");
		
		if (ultimoPunto <= 0 || ultimoPunto == nombreOriginal.length() - 1) {
			throw new IllegalArgumentException("El archivo no tiene una extensión válida");
		}
		
		String extension = nombreOriginal.substring(ultimoPunto).toLowerCase();
		
		if (!List.of(".jpg", ".jpeg", ".png").contains(extension)) {
			throw new IllegalArgumentException("Formato de imagen no válido");
		}
		
		BufferedImage imagen = ImageIO.read(new ByteArrayInputStream(contenido));

		if (imagen == null) {
		    throw new IllegalArgumentException("El archivo no es una imagen válida.");
		}
		
		String nombreArchivo = UUID.randomUUID() + extension;
		
		guardarFile(nombreArchivo, contenido);
		
		return nombreArchivo;
	}
	
	
	//CONTROLADOR USUARIO
	
	
	@WebMethod
	public DTUsuario seleccionarUsuario(@WebParam (name = "nickname") String nickname) {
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
					throws BeneficioAnualRepetidoException, BeneficioAnualAnioPosteriorException {
		icu.altaBeneficioAnual(nicknamePaciente, anio, cantOrdenes, cantTickets);
	}
	
	@WebMethod
	public void editarBeneficioAnual(
			@WebParam(name = "nicknamePaciente") String nicknamePaciente,
			@WebParam(name = "anio") int anio,
			@WebParam(name = "cantOrdenes") int cantOrdenes,
			@WebParam(name = "cantTickets") int cantTickets) {
		icu.editarBeneficioAnual(nicknamePaciente, anio, cantOrdenes, cantTickets);
	}
	
	@WebMethod
	public DTBeneficioAnual[] listarBeneficioAnuales(String nickname) {
		return icu.listarBeneficioAnuales(nickname).toArray(new DTBeneficioAnual[0]);
	}
	
	@WebMethod
	public DTBeneficioAnual[] listarBeneficioAnualesConOrdenesDisponibles(@WebParam (name = "nickname") String nickname) {
		return icu.listarBeneficioAnuales(nickname).toArray(new DTBeneficioAnual[0]);
	}
	
	@WebMethod
	public boolean altaReserva( 
			@WebParam (name = "nicknamePaciente") String nicknamePaciente, 
			@WebParam (name = "nombreConsulta") String nombreConsulta, 
			@WebParam (name = "fecha") String fecha,
			@WebParam (name = "costoReserva") float costoReserva, 
			@WebParam (name = "anioBeneficio") int anioBeneficio) 
					throws PacienteYaTieneReservaException, SinCuposDisponiblesException {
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
					throws EspecialidadEnUsoException {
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
			@WebParam (name = "imagen") String imagen) {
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
					throws UsuarioContrasenaInvalidaException {
		return icu.verificarCredenciales(nickname, contrasena);
	}
	
	@WebMethod
	public void modificarContrasena(String nick, String nueva, String confirmar) throws ContrasenaConfirmarException {
		icu.modificarContrasena(nick, nueva, confirmar);
	}
	
	@WebMethod
	public void archivarConsulta(
			@WebParam (name = "nickMedico") String nickMedico, 
			@WebParam (name = "nombreConsulta") String nombreConsulta) 
					throws LaConsultaNoPuedeArchivarseException {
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
	public DTReserva seleccionarReserva(String nicknamePaciente, String nombreConsulta) {
		return icu.seleccionarReserva(nicknamePaciente, nombreConsulta);
	}
	
	@WebMethod
	public DTDetalleConsulta consultarDetalleConsulta(DTReserva reserva) throws NoExisteDetalleConsultaException {
		return icu.consultarDetalleConsulta(reserva);
	}
	
	@WebMethod
	public DTMedicamento[] listarMedicamentos(
		@WebParam (name = "nickPaciente") String nickname) {
		return icu.listarMedicamentos(nickname).toArray(new DTMedicamento[0]);
	}
	
	@WebMethod
	public void recetarMedicamento(
			@WebParam ( name = "nickMedico") String nickMedico, 
			@WebParam ( name = "nickPaciente") String nickPaciente, 
			@WebParam ( name = "nombreConsulta")String nombreConsulta, 
			@WebParam ( name = "nombreMedicamento")String nombreMedicamento,
			@WebParam ( name = "posologia")String posologia) throws NoExisteDetalleConsultaException, ElPacienteNoAsistioException {
		icu.recetarMedicamento(nickMedico, nickPaciente, nombreConsulta, nombreMedicamento, posologia);	
	}
	
	@WebMethod
	public DTCertificado getDatosCertificado(
			@WebParam ( name = "nickPaciente")String nickPaciente, 
			@WebParam ( name = "nombreConsulta")String nombreConsulta) {
		return icu.getDatosCertificado(nickPaciente, nombreConsulta);
	}
	
	@WebMethod
	public DTConsulta[] listarConsultasAsistidas(
			@WebParam ( name = "nickPaciente") String nickname) {
		return icu.listarConsultasAsistidas(nickname).toArray(new DTConsulta[0]);
	}
	
	@WebMethod
	public DTConsulta seleccionarConsultaAsistida(
			@WebParam ( name = "nickPaciente") String nickname, 
			@WebParam ( name = "nombreConsulta") String nombreConsulta) {
		return icu.seleccionarConsultaAsistida(nickname, nombreConsulta);
	}
	
	@WebMethod
	public void valorarConsulta(
			@WebParam ( name = "nickPaciente") String nickname, 
			@WebParam ( name = "nombreConsulta") String nombreConsulta, 
			@WebParam ( name = "calificacion") int calificacion) {
		icu.valorarConsulta(nickname, nombreConsulta, calificacion);		
	}
	
	@WebMethod
	public String verificarCredencialesSoloPaciente(@WebParam (name = "nickname") String nickname, @WebParam (name = "contrasena") String contrasena ) throws UsuarioContrasenaInvalidaException {
		return icu.verificarCredencialesSoloPaciente(nickname, contrasena);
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
					throws FechaNoCoincideException, MedicoNoTieneEspecialidadException, ConsultaRepetidaException {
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
	
	
	//------------------------------------------------------------------------------------------------------//
	
	
	//CARGA DATOS
	
	@WebMethod
	public void cargar() {
		CargaDatos.cargar();
	}
	
	@WebMethod
	public boolean estanCargados() {
		return CargaDatos.estanCargados();
	}
	
	//------------------------------------------------------------------------------------------------------//
}

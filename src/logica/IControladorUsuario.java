package logica;

import excepciones.PacienteYaTieneReservaException;
import excepciones.UsuarioRepetidoException;
import excepciones.SinTicketsDisponiblesException;
import excepciones.SinBeneficioAnualException;
import excepciones.ReservaNoDetalladaException;
import excepciones.YaExisteDetalleConsultaException;
import excepciones.NoExisteDetalleConsultaException;
import excepciones.MedicamentoVencidoException;
import excepciones.ElPacienteNoAsistioException;
import java.time.LocalDate;
import datatypes.Mes;
import datatypes.DTBeneficioAnual;
import datatypes.DTCertificado;
import datatypes.DTMedico;
import datatypes.DTPaciente;
import datatypes.DTReserva;
import datatypes.DTUsuario;
import datatypes.DTConsulta;
import datatypes.DTMedicamento;
import datatypes.DTConsultaArchivada;
import datatypes.DTBeneficioAnual;
import datatypes.DTReservaArchivada;
import datatypes.DTReservaArchivada;
import datatypes.DTDetalleConsulta;
import excepciones.LaConsultaNoPuedeArchivarseException;
import java.util.List;
import excepciones.SinCuposDisponiblesException;
import excepciones.SinTicketsDisponiblesException;
import excepciones.UsuarioContrasenaInvalidaException;
import excepciones.UsuarioNoExisteException;
import excepciones.BeneficioAnualRepetidoException;
import excepciones.ContrasenaConfirmarException;
import excepciones.EspecialidadEnUsoException;
import excepciones.BeneficioAnualAnioPosteriorException;
import excepciones.FechaDebeSerPosteriorException;

public interface IControladorUsuario {
	
	void altaPaciente(String nickname, String nombre, String apellido, String correo,
					 LocalDate fechaNacimiento, String cedula, LocalDate fechaIngreso, String antecedentes,
					 String contrasena, String foto) throws UsuarioRepetidoException;
	
	
	void altaMedico(String nickname, String nombre, String apellido, String correo,
				   String registro, Mes licencia, float costoAdicional, String web, List<String> especialidades,
				   String contrasena, String foto) throws UsuarioRepetidoException;
	
	List<DTPaciente> listarPacientes(); 
	
	List<DTMedico> listarMedicos();
	
	boolean altaReserva(String nicknamePaciente, String nombreConsulta, LocalDate fecha, float costoReserva, int anioBeneficio) throws PacienteYaTieneReservaException, SinCuposDisponiblesException, UsuarioNoExisteException;
	
	List<DTReserva> listarReservas(String nickname) throws UsuarioNoExisteException;
	
	List<DTUsuario> listarUsuarios();
	
	DTUsuario seleccionarUsuario(String nickname) throws UsuarioNoExisteException;
	
	void editarPaciente(String nickname, String nombre, String apellido, LocalDate fechaNacimiento, 
            LocalDate fechaIngreso, String cedula, String antecedentes, String imagen) throws UsuarioNoExisteException;	
	
	void editarMedico(String nickname, String nombre, String apellido, String registro,
				      Mes licencia, float costoAdicional, String web, List<String> especialidades, String imagen) throws EspecialidadEnUsoException, UsuarioNoExisteException;
	
	void altaBeneficioAnual(String nicknamePaciente, int anio, int cantOrdenes, int cantTickets) throws BeneficioAnualRepetidoException, BeneficioAnualAnioPosteriorException, UsuarioNoExisteException;

	void editarBeneficioAnual(String nicknamePaciente, int anio, int cantOrdenes, int cantTickets) throws UsuarioNoExisteException;
	
	
	public DTBeneficioAnual getDTBeneficioAnualPacienteAnio(String nickPaciente, int anio) throws UsuarioNoExisteException;

	List<DTBeneficioAnual> listarBeneficioAnuales(String nickname) throws UsuarioNoExisteException;
	
	List<DTBeneficioAnual> listarBeneficioAnualesConOrdenesDisponibles(String nickname) throws UsuarioNoExisteException;
	
	String verificarCredenciales(String nickname, String contrasena) throws UsuarioContrasenaInvalidaException, UsuarioNoExisteException;
	
	void modificarContrasena(String nick, String nueva, String confirmar) throws ContrasenaConfirmarException, UsuarioNoExisteException;

	List<DTConsulta> listarConsultasAsistidas(String nickname) throws UsuarioNoExisteException;
	
	DTConsulta seleccionarConsultaAsistida(String nickname, String nombreConsulta) throws UsuarioNoExisteException;
	
	void valorarConsulta(String nickname, String nombreConsulta, int calificacion) throws UsuarioNoExisteException;
	
	boolean yaCalificado(String nickname, String nombreConsulta) throws UsuarioNoExisteException;
	
	List<DTConsulta> listarConsultasMedico(String nicknameMedico) throws UsuarioNoExisteException;
	
	DTReserva seleccionarReserva(String nicknamePaciente, String nombreConsulta) throws UsuarioNoExisteException;
	
	DTDetalleConsulta consultarDetalleConsulta(DTReserva reserva) throws NoExisteDetalleConsultaException, UsuarioNoExisteException;
	
	List<DTBeneficioAnual> listarBeneficiosConTickets(String nicknamePaciente) throws UsuarioNoExisteException;
	
	void solicitarMedicamentoADomicilio(String nicknamePaciente, int idMed, LocalDate fechaEntrega, String direccion, int anioBeneficio) throws ReservaNoDetalladaException, SinBeneficioAnualException, SinTicketsDisponiblesException, MedicamentoVencidoException, FechaDebeSerPosteriorException, UsuarioNoExisteException;

	void altaDetallesConsulta(String nickMedico, String nicknamePaciente, String nombreConsulta, boolean asistio,
			String motivoConsulta, String diagnostico) throws YaExisteDetalleConsultaException, UsuarioNoExisteException;
	
	List<DTMedicamento> listarMedicamentos(String nicknamePaciente) throws UsuarioNoExisteException;

	void recetarMedicamento(String nickMedico, String nickPaciente, String nombreConsulta, String nombreMedicamento,
			String posologia) throws NoExisteDetalleConsultaException, ElPacienteNoAsistioException, UsuarioNoExisteException;

	
	public List<DTConsultaArchivada>  listarConsultasArchivadasMedico(String nickname);
	
	public List<DTConsultaArchivada> listarConsultasArchivadasPaciente(String nickname);
	
	void archivarConsulta(String nickMedico, String nombreConsulta) throws LaConsultaNoPuedeArchivarseException, UsuarioNoExisteException;
	
	List<DTReservaArchivada> listarReservasArchivadasConsultaMedico(String nickMedico, String nombreConsulta);
	
	public DTReservaArchivada obtenerReservaArchivadaPaciente(String nickPaciente, String nombreConsulta);


	//String verificarCredencialesSoloPaciente(String nickname, String contrasena) throws UsuarioContrasenaInvalidaException;


	DTCertificado getDatosCertificado(String nickPaciente, String nombreConsulta) throws UsuarioNoExisteException;


	boolean existeNickname(String nick);
	
	boolean existeCorreo(String correo);
}
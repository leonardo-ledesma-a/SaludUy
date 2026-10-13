package logica;

import excepciones.PacienteYaTieneReservaException;
import excepciones.ContrasenaIncorrectaException;
import excepciones.UsuarioRepetidoException;
import java.time.LocalDate;
import datatypes.Mes;
import datatypes.DTBeneficioAnual;
import datatypes.DTReserva;
import datatypes.DTUsuario;
import datatypes.DTBeneficioAnual;
import java.util.List;
import excepciones.SinCuposDisponiblesException;
import excepciones.UsuarioContrasenaInvalidaException;
import excepciones.BeneficioAnualRepetidoException;
import excepciones.EspecialidadEnUsoException;

@SuppressWarnings("unused")
public interface IControladorUsuario {
	
	void altaPaciente(String nickname,String nombre,String apellido,String correo,
					 LocalDate fechaNacimiento,String ci,LocalDate fechaIngreso, String antecedentes,
					 String contrasena,String confirmarContrasena) throws UsuarioRepetidoException, ContrasenaIncorrectaException;
	
	
	void altaMedico(String nickname,String nombre,String apellido,String correo,
				   String registro,Mes licencia,float costoAdicional,String web,List<String> especialidades,
				   String contrasena,String confirmarContrasena) throws UsuarioRepetidoException, ContrasenaIncorrectaException;
	
	List<DTUsuario> listarPacientes(); 
	
	List<DTUsuario> listarMedicos();
	
	boolean altaReserva(String nicknamePaciente,String nombreConsulta,LocalDate fecha,float costoReserva) throws PacienteYaTieneReservaException, SinCuposDisponiblesException;
	
	List<DTReserva> listarReservas(String nickname);
	
	List<String> listarUsuarios();
	
	DTUsuario seleccionarUsuario(String nickname);
	
	void editarPaciente(String nickname, String nombre, String apellido, LocalDate fechaNacimiento, 
            LocalDate fechaIngreso, String ci, String antecedentes);	
	
	void editarMedico(String nickname,String nombre,String apellido,String registro,
				      Mes licencia,float costoAdicional,String web,List<String> especialidades) throws EspecialidadEnUsoException;
	
	void altaBeneficioAnual(String nicknamePaciente, int anio, int cantOrdenes, int cantTickets) throws BeneficioAnualRepetidoException;
	
	void editarBeneficioAnual(String nicknamePaciente, int anio, int cantOrdenes, int cantTickets);
	
	
	public DTBeneficioAnual getDTBeneficioAnualPacienteAnio(String nickPaciente, int anio);

	List<DTBeneficioAnual> listarBeneficioAnuales(String nickname);
	
	String verificarCredenciales(String nickname, String contrasena) throws UsuarioContrasenaInvalidaException;

}

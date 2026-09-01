package logica;

import excepciones.PacienteYaTieneReservaException;
import excepciones.UsuarioRepetidoException;
import java.time.LocalDate;
import datatypes.Mes;
import datatypes.DTBeneficioAnual;
import datatypes.DTReserva;
import datatypes.DTUsuario;
import java.util.List;
import excepciones.SinCuposDisponiblesException;
import excepciones.BeneficioAnualRepetidoException;

public interface IControladorUsuario {
	
	void altaPaciente(String nickname,String nombre,String apellido,String correo,
					 LocalDate fechaNacimiento,String ci,LocalDate fechaIngreso, String antecedentes) throws UsuarioRepetidoException;
	
	void altaMedico(String nickname,String nombre,String apellido,String correo,
				   String registro,Mes licencia,float costoAdicional,String web,List<String> especialidades) throws UsuarioRepetidoException;
	
	List<DTUsuario> listarPacientes(); 
	
	List<DTUsuario> listarMedicos();
	
	boolean altaReserva(String nicknamePaciente,String nombreConsulta,LocalDate fecha,float costoReserva) throws PacienteYaTieneReservaException, SinCuposDisponiblesException;
	
	List<DTReserva> listarReservas(String nickname);
	
	List<String> listarUsuarios();
	
	DTUsuario seleccionarUsuario(String nickname);
	
	/*void editarPaciente(Paciente p,String nombre,String apellido,LocalDate fechaNacimiento,String ci,
				        LocalDate fechaIngreso,String antecedentes);
	
	void editarMedico(Medico m,String nombre,String apellido,String registro,
				      Mes licencia,int costoAdicional,String web,List<Especialidad> especialidades);*/
	
	void altaBeneficioAnual(String nicknamePaciente, int anio, int cantOrdenes, int cantTickets) throws BeneficioAnualRepetidoException;
	
	void editarBeneficioAnual(String nicknamePaciente, int anio, int cantOrdenes, int cantTickets);
	
	public List<DTBeneficioAnual> getDTBeneficioAnual(String nickPaciente);
	
	public DTBeneficioAnual getDTBeneficioAnualPacienteAnio(String nickPaciente, int anio);

}

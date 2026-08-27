package logica;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import datatypes.DTUsuario;
import datatypes.DTPaciente;
import datatypes.DTReserva;
import java.util.ArrayList;
import java.util.List;

public class Paciente extends Usuario{
	private final LocalDate fechaNacimiento;
	private final LocalDate fechaIngreso;
	private final String ci;
	private String antecedentes;
	
	private Map <Integer, BeneficioAnual> beneficiosPorAnio;
	private List<Reserva> reservas;
	
	
	public Paciente(String nickname, String nombre, String apellido, String correo, LocalDate fechaNacimiento, LocalDate fechaIngreso, String ci, String antecedentes) {
		super(nickname, nombre, apellido, correo);
		this.fechaNacimiento = fechaNacimiento;
		this.fechaIngreso = fechaIngreso;
		this.ci = ci;
		this.antecedentes = antecedentes;
		this.reservas = new ArrayList<>();
		this.beneficiosPorAnio = new HashMap<>();
	}
	
	
	public LocalDate getFechaNacimiento() { return fechaNacimiento; }
	
	public LocalDate getFechaIngreso() { return fechaIngreso; }
	
	public String getCi() { return ci; }
	
	public String getAntecedentes() { return antecedentes; }
	
	@Override 
	public DTUsuario obtenerDTUsuario() {
		DTPaciente dtu = new DTPaciente(this.getNickname(), this.getNombre(), this.getApellido(), this.getCorreo(), this.fechaNacimiento, this.fechaIngreso, this.ci, this.antecedentes);
		return dtu;
	}
	
	public List<DTReserva> obtenerReservas() {
		List<DTReserva> resultado = new ArrayList<>();
		for (Reserva r: reservas) {
			DTReserva dtr = r.getDTReserva();
			resultado.add(dtr);
		}
		return resultado;
	}
	
	
	public Reserva crearReserva(LocalDate fecha, int nroReserva, float costo, boolean usaBeneficio) {
		Reserva r = new Reserva(fecha, nroReserva, costo, usaBeneficio);
		reservas.add(r);
		return r;
	}
	
	
}
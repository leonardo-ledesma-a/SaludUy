package logica;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;
import datatypes.*;
import java.util.ArrayList;

public class Paciente extends Usuario{
	private final LocalDate fechaNacimiento;
	private final LocalDate fechaIngreso;
	private final String ci;
	private String antecedentes;
	
	private Map <Integer, BeneficioAnual> beneficiosPorAnio;
	private ArrayList <Reserva> reservas;

	
	// Constructor sin beneficios para Pacientes nuevos
	public Paciente(String nickname, String nombre, String apellido, String correo, LocalDate fechaNacimiento, LocalDate fechaIngreso, String ci, String antecedentes, ArrayList <Reserva> reservas) {
		this(nickname, nombre, apellido, correo, fechaNacimiento, fechaIngreso, ci, antecedentes, reservas, null);
	}
	
	
	//Constructor con beneficios
	public Paciente(String nickname, String nombre, String apellido, String correo, LocalDate fechaNacimiento, LocalDate fechaIngreso, String ci, String antecedentes, ArrayList <Reserva> reservas, Map<Integer, BeneficioAnual> beneficiosPorAnio) {
		super(nickname, nombre, apellido, correo);
		this.fechaNacimiento = fechaNacimiento;
		this.fechaIngreso = fechaIngreso;
		this.ci = ci;
		this.antecedentes = antecedentes;
		this.reservas = new ArrayList<>();
		this.beneficiosPorAnio = new HashMap<>();
		if (reservas != null) {
			this.reservas.addAll(reservas);
		}
		if (beneficiosPorAnio != null) {
			this.beneficiosPorAnio.putAll(beneficiosPorAnio);
		}
	}
	
	
	public LocalDate getFechaNacimiento() { return fechaNacimiento; }
	
	public LocalDate getFechaIngreso() { return fechaIngreso; }
	
	public String getCi() { return ci; }
	
	public String getAntecedentes() { return antecedentes; }
	
	@Override 
	public DTUsuario obtenerDTUsuario() {
		DTUsuario dtu = new DTPaciente(this.getNickname(), this.getNombre(), this.getApellido(), this.getCorreo(), this.fechaNacimiento, this.fechaIngreso, this.ci, this.antecedentes);
		return dtu;
	}
	
	
	//La función de obtenerDTUsuario hace lo mismo que esto, no sé como debería quedar
	public DTPaciente getDTPaciente() {
		DTPaciente dtp = new DTPaciente(this.getNickname(), this.getNombre(), this.getApellido(), this.getCorreo(), this.fechaNacimiento, this.fechaIngreso, this.ci, this.antecedentes);
		return dtp;
	}
	
	
	
	public ArrayList<DTReserva> obtenerReservas() {
		ArrayList<DTReserva> resultado = new ArrayList<>();
		for (Reserva r: reservas) {
			DTReserva dtr = r.getDTReserva();
			resultado.add(dtr);
		}
		return resultado;
	}
	
	
	public Reserva crearReserva(LocalDate fecha, int nroReserva, float costo) {
		Reserva r = new Reserva(fecha, nroReserva, costo);
		reservas.add(r);
		return r;
	}
	
}
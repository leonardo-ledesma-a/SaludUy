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
	private ArrayList <Reservas> reservas;

	
	// Constructor sin beneficios para Pacientes nuevos
	public Paciente(String nickname, String nombre, String apellido, String correo, LocalDate fechaNacimiento, LocalDate fechaIngreso, String ci, String antecedentes) {
		super(nickname, nombre, apellido, correo);
		this.fechaNacimiento = fechaNacimiento;
		this.fechaIngreso = fechaIngreso;
		this.ci = ci;
		this.antecedentes = antecedentes;
		this.beneficiosPorAnio = new HashMap<>();
	}
	
	
	//Constructor con beneficios
	public Paciente(String nickname, String nombre, String apellido, String correo, LocalDate fechaNacimiento, LocalDate fechaIngreso, String ci, String antecedentes, Map<Integer, BeneficioAnual> beneficiosPorAnio) {
		super(nickname, nombre, apellido, correo);
		this.fechaNacimiento = fechaNacimiento;
		this.fechaIngreso = fechaIngreso;
		this.ci = ci;
		this.antecedentes = antecedentes;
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
		DTUsuario = new DTPaciente(this.getNickname(), this.getNombre(), this.getApellido(), this.getCorreo());
	}
	
	public DTPaciente getDTPaciente() {
		DTPaciente dtp = new DTPaciente(this.getNickname(), this.getNombre(), this.getApellido(), this.getCorreo(), this.getFechaNacimiento(), this.getFechaIngreso(), this.getCi(), this.getAntecedentes());
		return dtp;
	}
	/*
	public ArrayList<Reservas> obtenerReservas() {
		
	}
	*/
	
	public Reserva crearReserva(LocalDate fecha, int nroReserva, float Costo) {
		Reserva r = new Reserva(fecha, nroReserva, Costo);
		return r;
	}
	
}
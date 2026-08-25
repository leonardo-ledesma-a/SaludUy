package datatypes;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Map;

import logica.BeneficioAnual;
import logica.Reserva;

public class DTPaciente extends DTUsuario{
	
	private final LocalDate fechaNacimiento;
	private final LocalDate fechaIngreso;
	private final String ci;
	private String antecedentes;
	
	//Constructor de 4 parámetros corto, porque crea solo los datos del usuario
	public DTPaciente (String nickname, String nombre, String apellido, String correo) {
		this(nickname, nombre, apellido, correo, null, null, null, null);
	}
	
	//Constructor de 8 parámetros largo, crea todos los datos del paciente
	public DTPaciente (String nickname, String nombre, String apellido, String correo, LocalDate fechaNacimiento, LocalDate fechaIngreso, String ci, String antecedentes) {
		super(nickname, nombre, apellido, correo);
		this.fechaNacimiento = fechaNacimiento;
		this.fechaIngreso = fechaIngreso;
		this.ci = ci;
		this.antecedentes = antecedentes;
	}
	
	public LocalDate getFechaNacimiento() { return fechaNacimiento; }
	
	public LocalDate getFechaIngreso() { return fechaIngreso; }
	
	public String getCi() { return ci; }
	
	public String getAntecedentes() { return antecedentes; }
	
}
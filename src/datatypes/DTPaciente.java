package datatypes;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Map;

import logica.BeneficioAnual;
import logica.Reservas;

public class DTPaciente extends DTUsuario{
	
	private final LocalDate fechaNacimiento;
	private final LocalDate fechaIngreso;
	private final String ci;
	private String antecedentes;
	
	DTPaciente (String nickname, String nombre, String apellido, String correo, LocalDate fechaNacimiento, LocalDate fechaIngreso, String ci, String antecedentes) {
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
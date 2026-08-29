package datatypes;

import java.time.LocalTime;

public class DTDiaConsulta {
	private final String nombre;
	private final String descripcion;
	private final DiaSemana dia;
	private final LocalTime horaInicio;
	private final float costo;
	
	public DTDiaConsulta(String nombre, String descripcion, DiaSemana dia, LocalTime horaInicio,float costo) {
		this.nombre=nombre;
		this.descripcion=descripcion;
		this.dia=dia;
		this.horaInicio=horaInicio;
		this.costo=costo;
	}
	public String getNombre() {
		return this.nombre;
	}
	public String getDescripcion() {
		return this.descripcion;
	}
	public DiaSemana getDia() {
		return this.dia;
	}
	public LocalTime getHoraInicio() {
		return this.horaInicio;
	}
	public float getCosto() {
		return this.costo;
	}
	@Override
	public String toString() {
		return this.nombre;
	}
}

package datatypes;

import java.time.LocalTime;

public class DTDiaConsulta {
	private final String nombre;
	private final String descripcion;
	private final DiaSemana dia;
	private final LocalTime horaInicio;
	private final float costo;
	private final String imagen;
	
	public DTDiaConsulta(String nombre, String descripcion, DiaSemana dia, LocalTime horaInicio,float costo, String imagen) {
		this.nombre = nombre;
		this.descripcion = descripcion;
		this.dia = dia;
		this.horaInicio = horaInicio;
		this.costo = costo;
		this.imagen = imagen;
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
	public String getImagen() {
		return this.imagen;
	}
	@Override
	public String toString() {
		return this.nombre;
	}
}

package datatypes;

import java.time.LocalTime;

public class DTDiaConsulta {
	private String nombre;
	private String descripcion;
	private DiaSemana dia;
	private LocalTime horaInicio;
	private float costo;
	
	public DTDiaConsulta(String nom, String descrip,DiaSemana diaSem,LocalTime fechaAct,float cost) {
		this.nombre=nom;
		this.descripcion=descrip;
		this.dia=diaSem;
		this.horaInicio=fechaAct;
		this.costo=cost;
	}
	public String getNombre() {
		return this.nombre;
	}
	public String getDescripcion() {
		return this.descripcion;
	}
	public DiaSemana getDiaSemana() {
		return this.dia;
	}
	public LocalTime getHoraInicio() {
		return this.horaInicio;
	}
	public float getCosto() {
		return this.costo;
	}
}

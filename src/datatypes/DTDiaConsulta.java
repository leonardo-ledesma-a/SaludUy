package datatypes;

import java.time.LocalDate;

public class DTDiaConsulta {
	private String nombre;
	private String descripcion;
	private DiaSemana dia;
	private LocalDate fecha;
	private float costo;
	
	public DTDiaConsulta(String nom, String descrip,DiaSemana diaSem,LocalDate fechaAct,float cost) {
		nombre=nom;
		descripcion=descrip;
		dia=diaSem;
		fecha=fechaAct;
		costo=cost;
	}
	public String getNombre() {
		return nombre;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public DiaSemana getDiaSemana() {
		return dia;
	}
	public LocalDate getFecha() {
		return fecha;
	}
	public float getCosto() {
		return costo;
	}
}

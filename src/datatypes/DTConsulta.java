package datatypes;


import java.time.LocalDate;

public class DTConsulta {
	private final String nombre;
	private final LocalDate fecha;
	private final int numSala;
	private final int nroDisp;
	private final float costo;
	private final int nroActual;
	

	public DTConsulta(String nombre, LocalDate fecha, int numSala, int nroDisp, float costo, int contador) {
		this.nombre=nombre;
		this.fecha=fecha;
		this.numSala=numSala;
		this.nroDisp=nroDisp;
		this.costo=costo;
		this.nroActual = contador;
	}
	
	public DTConsulta(String nombre, LocalDate fecha, int numSala, int nroDisp, float costo) {
		this.nombre=nombre;
		this.fecha=fecha;
		this.numSala=numSala;
		this.nroDisp=nroDisp;
		this.costo=costo;
		this.nroActual = 0;
	}
	public int getNroActual() {
		return nroActual;
	}
	
	public String getNombre() {
		return nombre;
	}
	public LocalDate getFecha() {
		return fecha;
	}
	public int getNumSala() {
		return numSala;
	}
	public int getNroDisp() {
		return nroDisp;
	}
	public float getCosto() {
		return costo;
	}
	@Override
	public String toString() {
		return this.nombre;
	}
}

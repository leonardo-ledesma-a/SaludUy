package datatypes;


import java.time.LocalDate;
import java.util.List;

public class DTConsulta {
	private final String nombre;
	private final LocalDate fecha;
	private final int numSala;
	private final int nroDisp;
	private final float costo;
	private final int nroActual;
	private List<DTReserva> reservas;
	private String nombreMedico;
	private EstadoConsulta estadoActual;
	

	public DTConsulta(String nombre, LocalDate fecha, int numSala, int nroDisp, float costo, int contador, List<DTReserva> reservas, String nombreMedico, EstadoConsulta estadoActual) {
		this.nombre=nombre;
		this.fecha=fecha;
		this.numSala=numSala;
		this.nroDisp=nroDisp;
		this.costo=costo;
		this.nroActual = contador;
		this.reservas = reservas;
		this.nombreMedico = nombreMedico;
		this.estadoActual= estadoActual;
	}
	
	/*public DTConsulta(String nombre, LocalDate fecha, int numSala, int nroDisp, float costo) {
		this.nombre=nombre;
		this.fecha=fecha;
		this.numSala=numSala;
		this.nroDisp=nroDisp;
		this.costo=costo;
		this.nroActual = 0;
	}*/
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
	public EstadoConsulta getEstadoActual() {
	    return estadoActual;
	}
	public List<DTReserva> getReservas() {
		return reservas;
	}
	public String getNombreMedico() {
		return nombreMedico;
	}
	@Override
	public String toString() {
		return this.nombre;
	}
}

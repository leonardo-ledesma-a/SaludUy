package datatypes;

import java.time.LocalDate;

public class DTReserva{
		
	private final LocalDate fecha;
	private final int nroPaciente;
	private final float costo;
	private final boolean usaBeneficio;
		
	public DTReserva(LocalDate fecha, int nroPaciente, float costo, boolean usaBeneficio) {
	 	  this.fecha = fecha;
	 	  this.nroPaciente = nroPaciente;
	 	  this.costo = costo;
	 	  this.usaBeneficio = usaBeneficio;
	 }
	 	  
	
	public LocalDate getFecha() { return fecha; }
		
	public int getNroPaciente() { return nroPaciente; }
		
	public float getCosto() { return costo; }
		
	public boolean getUsaBeneficio() { return usaBeneficio; }
	
	@Override
	public String toString() {
		return ("Nro Paciente: " + nroPaciente + "\nFecha: " + fecha);
	}
}
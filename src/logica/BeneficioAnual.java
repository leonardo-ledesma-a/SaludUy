package logica;

public class BeneficioAnual {
	private final int anio;
	private int cantidadOrdenes;
	private int cantidadTickets;
	@SuppressWarnings("unused")
	private final Paciente paciente;
	
	public BeneficioAnual(int anio, int cantOrdenes, int cantTickets, Paciente paciente) {
		this.anio = anio;
		this.cantidadOrdenes = cantOrdenes;
		this.cantidadTickets = cantTickets;
		this.paciente = paciente;
	}
	
	public int getAnio() { return anio; }
	
	public int getCantidadOrdenes() { return cantidadOrdenes; }
	public void setCantidadOrdenes(int cantOrdenes) { this.cantidadOrdenes = cantOrdenes; }
	
	//SOLO LAS RESERVAS PUEDEN MODIFICAR CANTIDAD(POR AHORA)
	public boolean usarReserva() {
		if (cantidadOrdenes >=0) {
			cantidadOrdenes--;
			return true;
		}
		return false;		
	}
	
	public int getCantidadTickets() { return cantidadTickets; }
	public void setCantidadTickets(int cantTickets) { this.cantidadTickets = cantTickets; }
	
	//public Paciente getPaciente() { return this.paciente;}
	
}
package logica;

public class BeneficioAnual {
	private int anio;
	private int tickets;
	private int consultas;
	private final Paciente paciente;
	
	public BeneficioAnual(int anio, int tickets, int consultas, Paciente paciente) {
		this.anio = anio;
		this.tickets = tickets;
		this.consultas = consultas;
		this.paciente = paciente;
	}
	
	public int getAnio() { return anio; }
	public void setAnio(int anio) { this.anio = anio; }
	
	public int getTickets() { return tickets; }
	public void setTickets(int tickets) { this.tickets = tickets; }
	
	public int getConsultas() { return consultas; }
	public void setConsultas(int consultas) { this.consultas = consultas; }
	
	public Paciente getPaciente(Paciente paciente) { return this.paciente;}
	
}
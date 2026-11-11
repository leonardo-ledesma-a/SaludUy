package datatypes;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;

@XmlAccessorType(XmlAccessType.FIELD)
public class DTBeneficioAnual {
	private int anio;
	private int cantidadOrdenes;
	private int cantidadTickets;
	private String nicknamePaciente;
	
	public DTBeneficioAnual() {}
	
	public DTBeneficioAnual(int anio, int cantOrdenes, int cantTickets, String nickPaciente) {
		this.anio = anio;
		this.cantidadOrdenes = cantOrdenes;
		this.cantidadTickets = cantTickets;
		this.nicknamePaciente = nickPaciente;
	}

	public int getAnio() {
		return anio;
	}

	public int getCantidadOrdenes() {
		return cantidadOrdenes;
	}

	public int getCantidadTickets() {
		return cantidadTickets;
	}

	public String getNicknamePaciente() {
		return nicknamePaciente;
	}
	
	public void setAnio(int anio) {
		this.anio = anio;
	}

	public void setCantidadOrdenes(int cantidadOrdenes) {
		this.cantidadOrdenes = cantidadOrdenes;
	}

	public void setCantidadTickets(int cantidadTickets) {
		this.cantidadTickets = cantidadTickets;
	}

	public void setNicknamePaciente(String nicknamePaciente) {
		this.nicknamePaciente = nicknamePaciente;
	}
}
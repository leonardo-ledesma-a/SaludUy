package datatypes;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;

@XmlAccessorType(XmlAccessType.FIELD)
public class DTCertificado {

	private String nombrePaciente;
	private String fecha;
	private String hora;
	private String clinica;
	
	public DTCertificado(String nombre, String fecha, String hora, String clinica) {
		this.nombrePaciente = nombre;
		this.fecha = fecha;
		this.hora = hora;
		this.clinica = clinica;
	}
	
	public DTCertificado() {}

	public String getNombrePaciente() {
		return nombrePaciente;
	}

	public String getFecha() {
		return fecha;
	}

	public String getHora() {
		return hora;
	}

	public String getClinica() {
		return clinica;
	}
	
	
}

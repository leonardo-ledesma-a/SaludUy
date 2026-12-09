package datatypes;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.adapters.XmlJavaTypeAdapter;

@XmlAccessorType(XmlAccessType.FIELD)
public class DTReserva{
	
	@XmlJavaTypeAdapter(LocalDateAdapter.class)
	private LocalDate fecha;
	private int nroPaciente;
	private float costo;
	private boolean usaBeneficio;
	private String nicknamePaciente;
	private String nombreConsulta;
	private boolean tieneDetalle;
	
	public DTReserva() {}
		
	public DTReserva(LocalDate fecha, int nroPaciente, float costo, boolean usaBeneficio, String nicknamePaciente, String nombreConsulta, boolean tieneDetalle) {
	 	  this.fecha = fecha;
	 	  this.nroPaciente = nroPaciente;
	 	  this.costo = costo;
	 	  this.usaBeneficio = usaBeneficio;
	 	  this.nicknamePaciente = nicknamePaciente;
	 	  this.nombreConsulta = nombreConsulta;
	 	  this.tieneDetalle = tieneDetalle;
	 }
	 	  
	
	
	public LocalDate getFecha() { return fecha; }
		
	public int getNroPaciente() { return nroPaciente; }
		
	public float getCosto() { return costo; }
		
	public boolean getUsaBeneficio() { return usaBeneficio; }
	
	public String getNicknamePaciente() { return nicknamePaciente; }
	
	public String getNombreConsulta() { return nombreConsulta; }
	
	public boolean isTieneDetalle() {return tieneDetalle;}
	
	@Override
	public String toString() {
		return nicknamePaciente + " " + nombreConsulta + " " +  fecha.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
	}


	public void setFecha(LocalDate fecha) {
		this.fecha = fecha;
	}

	public void setNroPaciente(int nroPaciente) {
		this.nroPaciente = nroPaciente;
	}

	public void setCosto(float costo) {
		this.costo = costo;
	}

	public void setUsaBeneficio(boolean usaBeneficio) {
		this.usaBeneficio = usaBeneficio;
	}

	public void setNicknamePaciente(String nicknamePaciente) {
		this.nicknamePaciente = nicknamePaciente;
	}

	public void setNombreConsulta(String nombreConsulta) {
		this.nombreConsulta = nombreConsulta;
	}
	
}
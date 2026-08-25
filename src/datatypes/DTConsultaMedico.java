package datatypes;

import java.time.LocalDate;
import java.util.List;


public class DTConsultaMedico extends DTConsulta{
	private String nombreMedico;
	private List<DTReserva> reservas;
	
	public DTConsultaMedico(String nombre, LocalDate fecha, int numSala, int nroDisp, float costo, String nomMedico, List<DTReserva> reservas) {
		super(nombre,fecha,numSala,nroDisp,costo);
		this.nombreMedico= nomMedico;
		this.reservas= reservas;
	}
	
	public String getNombreMedico() {
		return nombreMedico;
	}
	public List<DTReserva> getDTReservas(){
		return reservas;
	}
}

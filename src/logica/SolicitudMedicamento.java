package logica;
import java.time.LocalDate;

public class SolicitudMedicamento {
	private Medicamento medicamento;
	private LocalDate fechaEntrega;
	private LocalDate fechaSolicitud;
	private String direccion;
	private float costo;
	
	public SolicitudMedicamento(String direccion, LocalDate fechaEntrega, LocalDate fechaSolicitud, float costo, Medicamento medicamento) {
		this.direccion = direccion;
		this.fechaEntrega = fechaEntrega;
		this.fechaSolicitud = fechaSolicitud;
		this.costo = costo;
		this.medicamento = medicamento;
	}

	//public Medicamento getMedicamento() {
		//return medicamento;
	//}

	//public LocalDate getFechaEntrega() {
		//return fechaEntrega;
	//}
	
	//public LocalDate getFechaSolicitud() {
		//return fechaSolicitud;
	//}
	
	//public String getDireccion() {
		//return direccion;
	//}

	//public float getCosto() {
		//return costo;
	//}

}

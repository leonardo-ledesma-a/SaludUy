package logica;
import java.time.LocalDate;

public class SolicitudMedicamento {
	private Medicamento medicamento;
	private LocalDate fecha;
	private String direccion;
	private float costo;
	
	public SolicitudMedicamento(String direccion, LocalDate fechaEntrega,float costo, Medicamento medicamento) {
		fecha = fechaEntrega;
		this.medicamento = medicamento;
		this.direccion = direccion;
		this.costo=costo;
	}

	public Medicamento getMedicamento() {
		return medicamento;
	}

	public LocalDate getFecha() {
		return fecha;
	}

	public String getDireccion() {
		return direccion;
	}

	public float getCosto() {
		return costo;
	}

}

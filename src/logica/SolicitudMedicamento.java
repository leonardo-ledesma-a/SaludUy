package logica;
import java.time.LocalDate;

public class SolicitudMedicamento {
	private Medicamento medicamento;
	private LocalDate fecha;
	private String direccion;
	private float costo;
	private boolean beneficio;
	
	public SolicitudMedicamento(String direccion, LocalDate fechaEntrega, int anioBeneficio, float costo, Medicamento medicamento) {
		fecha = fechaEntrega;
		this.medicamento = medicamento;
		this.direccion = direccion;
		if (anioBeneficio != 0) {
			costo = 0;
			beneficio = true;
		} else {
			this.costo = costo;
			beneficio = false;
		}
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

	public boolean isBeneficio() {
		return beneficio;
	}
}

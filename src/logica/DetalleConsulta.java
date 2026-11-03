package logica;
import datatypes.DTMedicamento;
import java.util.List;
import java.util.ArrayList;

public class DetalleConsulta {
	private boolean asistencia;
	private String motivo;
	private String diagnostico;
	private List<DTMedicamento> medicamentos;
	
	public DetalleConsulta(boolean asistencia, String motivo, String diagnostico, List<DTMedicamento> medicamentos) {
		this.asistencia=asistencia;
		this.motivo=motivo;
		this.diagnostico=diagnostico;
		this.medicamentos=medicamentos;
	}
}
	


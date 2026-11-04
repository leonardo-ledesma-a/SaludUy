package logica;

import datatypes.DTMedicamento;
import java.util.ArrayList;
import java.util.List;


public class DetalleConsulta {
	private boolean asistencia;
	private String motivo;
	private String diagnostico;
	private List<DTMedicamento> medicamentos;
	private Reserva reserva;
	private List<SolicitudMedicamento> solicitudes;
	
	public DetalleConsulta(boolean asistencia,String motivo,String diagnostico,List<DTMedicamento> medicamentos,Reserva reserva) {
		this.asistencia = asistencia;
		this.motivo = motivo;
		this.diagnostico = diagnostico;
		this.medicamentos = medicamentos;
		this.reserva = reserva;
		this.solicitudes= new ArrayList<>();
	}
	
	public boolean getAsistencia() {
		return asistencia;
	}
	
	public String getMotivo() {
		return motivo;
	}
	
	public String getDiagnostico() {
		return diagnostico;
	}
	
	public List<DTMedicamento> getMedicamentos() {
		return medicamentos;
	}
	
	public Reserva getReserva() {
		return reserva;
	}
	public void agregarSolicitud(SolicitudMedicamento solicitud) {
	    solicitudes.add(solicitud);
	}
	
}

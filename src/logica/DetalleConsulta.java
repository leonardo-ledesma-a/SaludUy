package logica;

import datatypes.DTMedicamento;
import java.util.ArrayList;
import java.util.List;
import datatypes.DTDetalleConsulta;


public class DetalleConsulta {
	private boolean asistencia;
	private String motivo;
	private String diagnostico;
	private List<DTMedicamento> medicamentos;
	private Reserva reserva;
	private List<SolicitudMedicamento> solicitudes;
	
	public DetalleConsulta(boolean asistencia, String motivo, String diagnostico, List<DTMedicamento> medicamentos, Reserva reserva) {
		this.asistencia = asistencia;
		this.motivo = motivo;
		this.diagnostico = diagnostico;
		if (medicamentos == null) {
		    this.medicamentos = new ArrayList<>();
		} else {
		    this.medicamentos = medicamentos;
		}
		this.reserva = reserva;
		this.solicitudes= new ArrayList<>();
	}
	
	public DTDetalleConsulta getDTDetalleConsulta() {
	    return new DTDetalleConsulta(this.asistencia, this.motivo, this.diagnostico, this.medicamentos);
	}
	
	public boolean getAsistencia() {
		return asistencia;
	}
	public void agregarSolicitud(SolicitudMedicamento solicitud) {
		this.solicitudes.add(solicitud);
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
	public List<SolicitudMedicamento> getSolicitudes(){
		return this.solicitudes;
	}
	public void agregarMedicamento(DTMedicamento medicamento) {
	    this.medicamentos.add(medicamento);
	}
	
	
}

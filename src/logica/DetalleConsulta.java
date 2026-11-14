package logica;

import datatypes.DTMedicamento;
import java.util.ArrayList;
import java.util.List;
import datatypes.DTDetalleConsulta;
import java.time.LocalDate;


public class DetalleConsulta {
	private boolean asistencia;
	private String motivo;
	private String diagnostico;
	private List<Medicamento> medicamentos;
	private Reserva reserva;
	
	public DetalleConsulta(boolean asistencia, String motivo, String diagnostico, Reserva reserva) {
		this.asistencia = asistencia;
		this.motivo = motivo;
		this.diagnostico = diagnostico;
		medicamentos = new ArrayList<>();
		this.reserva = reserva;
	}
	
	public DTDetalleConsulta getDTDetalleConsulta() {
		List<DTMedicamento> listaDtm = new ArrayList<>();
		for (Medicamento medicamento: this.medicamentos) {
			listaDtm.add(medicamento.getDTMedicamento());
		}
	    return new DTDetalleConsulta(this.asistencia, this.motivo, this.diagnostico, listaDtm);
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
	
	public Reserva getReserva() {
		return reserva;
	}

	public List<Medicamento> getMedicamentos(){
		return medicamentos;
	}
	
	public List<DTMedicamento> getDTMedicamentos(){
		List<DTMedicamento> listaDTMedicamentos = new ArrayList<>();
		for (Medicamento medicamento : this.medicamentos ) {
			DTMedicamento dtm = medicamento.getDTMedicamento();
			listaDTMedicamentos.add(dtm);
		}
		
		return listaDTMedicamentos;
	}
	
	public Medicamento recetarMedicamento(String nomMedicamento, String posologia) {
		float costo = reserva.getCostoTicket();
		Medicamento medicamento = new Medicamento(nomMedicamento, posologia, costo, this);
		this.medicamentos.add(medicamento);
		return medicamento;
		
	}
	
	public boolean solicitarMedicamento(String direccion, LocalDate fecha, int id, int anio) {
		boolean solicitud = false;
		for (Medicamento m: medicamentos) {
			solicitud = (m.getId() == id);
			if (solicitud) {
				m.crearSolicitud(direccion,fecha,anio);
				return solicitud;
			}	
		}
		return solicitud;
	}
	
	
}

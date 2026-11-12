package datatypes;

import java.util.List;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;

@XmlAccessorType(XmlAccessType.FIELD)
public class DTDetalleConsulta {
	private boolean asistencia;
	private String motivo;
	private String diagnostico;
	private List<DTMedicamento> medicamentos;
	
	public DTDetalleConsulta() {}
	
    public DTDetalleConsulta(boolean asistencia, String motivo,
            String diagnostico, List<DTMedicamento> medicamentos) {
    	this.asistencia = asistencia;
        this.motivo = motivo;
        this.diagnostico = diagnostico;
        this.medicamentos = medicamentos;
    }
    
    public boolean isAsistencia() {
    	return this.asistencia;
    }
    public String getMotivo() {
    	return this.motivo;
    }
    public String getDiagnostico() {
    	return this.diagnostico;
    }
    public List<DTMedicamento> getMedicamentos(){
    	return this.medicamentos;
    }

	public void setAsistencia(boolean asistencia) {
		this.asistencia = asistencia;
	}

	public void setMotivo(String motivo) {
		this.motivo = motivo;
	}

	public void setDiagnostico(String diagnostico) {
		this.diagnostico = diagnostico;
	}

	public void setMedicamentos(List<DTMedicamento> medicamentos) {
		this.medicamentos = medicamentos;
	}

}

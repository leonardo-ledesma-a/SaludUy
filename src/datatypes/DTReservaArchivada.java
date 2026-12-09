package datatypes;

import java.time.LocalDate;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.adapters.XmlJavaTypeAdapter;

@XmlAccessorType(XmlAccessType.FIELD)
public class DTReservaArchivada {
    private String nicknamePaciente;
    private String nombreConsulta;
    private boolean usaBeneficio;
    private int numero;
    @XmlJavaTypeAdapter(LocalDateAdapter.class)
    private LocalDate fechaReserva;
    private float costo;
    private boolean asiste;
    private String motivo;
    private String diagnostico;
    
    public DTReservaArchivada(String nicknamePaciente,String nombreConsulta,boolean usaBeneficio,int numero,
            LocalDate fechaReserva,float costo,boolean asiste,String motivo,String diagnostico) {
        this.nicknamePaciente = nicknamePaciente;
        this.nombreConsulta = nombreConsulta;
        this.usaBeneficio = usaBeneficio;
        this.numero = numero;
        this.fechaReserva = fechaReserva;
        this.costo = costo;
        this.asiste = asiste;
        this.motivo = motivo;
        this.diagnostico = diagnostico;
    }
    
    public DTReservaArchivada() {}
    
    public String getNicknamePaciente() {
        return nicknamePaciente;
    }

    public String getNombreConsulta() {
        return nombreConsulta;
    }

    public boolean isUsaBeneficio() {
        return usaBeneficio;
    }

    public int getNumero() {
        return numero;
    }

    public LocalDate getFechaReserva() {
        return fechaReserva;
    }

    public float getCosto() {
        return costo;
    }

    public boolean isAsiste() {
        return asiste;
    }

    public String getMotivo() {
        return motivo;
    }

    public String getDiagnostico() {
        return diagnostico;
    }

	public void setNicknamePaciente(String nicknamePaciente) {
		this.nicknamePaciente = nicknamePaciente;
	}

	public void setNombreConsulta(String nombreConsulta) {
		this.nombreConsulta = nombreConsulta;
	}

	public void setUsaBeneficio(boolean usaBeneficio) {
		this.usaBeneficio = usaBeneficio;
	}

	public void setNumero(int numero) {
		this.numero = numero;
	}

	public void setFechaReserva(LocalDate fechaReserva) {
		this.fechaReserva = fechaReserva;
	}

	public void setCosto(float costo) {
		this.costo = costo;
	}

	public void setAsiste(boolean asiste) {
		this.asiste = asiste;
	}

	public void setMotivo(String motivo) {
		this.motivo = motivo;
	}

	public void setDiagnostico(String diagnostico) {
		this.diagnostico = diagnostico;
	}
}

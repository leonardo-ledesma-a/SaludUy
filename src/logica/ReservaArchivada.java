package logica;

import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorColumn;
import jakarta.persistence.DiscriminatorType;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Enumerated;
import jakarta.persistence.EnumType;
import jakarta.persistence.Convert;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.MapsId;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.JoinColumn;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name="RESERVA_ARCHIVADA")


public class ReservaArchivada {

	@EmbeddedId
	private ReservaArchivadaID id = new ReservaArchivadaID(); //creamos pk con la comb de id paciente y id consulta

	@MapsId("idPaciente")
	@ManyToOne //un paciente puede tener varias
	@JoinColumn(name = "id_paciente") //tiene fk del paciente, si hacemos join conseguimos las reservas para un paciente especific
	private PacienteArchivado paciente;

	@MapsId("idConsulta")
	@ManyToOne //una consulta puede tener varias
	@JoinColumn(name = "id_consulta") //tiene fk de la consulta
	private ConsultaArchivada consulta;

	@Column(nullable=false)
	private boolean usaBeneficio;
	
	@Column(nullable=false)
	private int numero; //del paciente
	
	@Column(nullable=false)
	private LocalDate fecha_reserva;
	
	@Column(nullable=false)
	private float costo;
	
	@Column(nullable = false)
	private boolean asiste;

	@Column
	private String motivo;

	@Column
	private String diagnostico;
	
	protected ReservaArchivada() {
		
	}

	public ReservaArchivada(PacienteArchivado paciente,ConsultaArchivada consulta, boolean usaBeneficio,
        int numero, LocalDate fechaReserva, float costo,boolean asiste, String motivo, String diagnostico) {
		this.paciente = paciente;
		this.consulta = consulta;
		this.usaBeneficio = usaBeneficio;
		this.numero = numero;
		this.fecha_reserva = fechaReserva;
		this.costo = costo;
		this.asiste = asiste;
		this.motivo = motivo;
		this.diagnostico = diagnostico;
	}

	public PacienteArchivado getPaciente() {
	    return paciente;
	}

	public ConsultaArchivada getConsulta() {
	    return consulta;
	}

	public boolean isUsaBeneficio() {
	    return usaBeneficio;
	}

	public int getNumero() {
	    return numero;
	}

	public LocalDate getFechaReserva() {
	    return fecha_reserva;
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
	
	
}

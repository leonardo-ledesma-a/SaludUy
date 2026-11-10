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
import java.util.List;
import java.time.LocalDate;

@Entity
@Table(name="PACIENTES_ARCHIVADOS")
@PrimaryKeyJoinColumn(name="id_usuario")
//indica que id_usuario es la clave que relaciona ambas tablas. En PACIENTES_ARCHIVADOS funciona como PK y FK.

public class PacienteArchivado extends UsuarioArchivado{

	
	@Column(nullable=false)
	private LocalDate fecha_nacimiento;
	
	@Column(nullable=false)
	private String numero_documento;
	
	@Column(name = "ANTECEDENTES", length = 4000)
	private String antecedentes;

    protected PacienteArchivado() {
    }
    public PacienteArchivado(String nickname, String email,String nombre, String apellido,
            	LocalDate fechaNacimiento, String numeroDocumento,String antecedentesMedicos) {
        super(nickname, email, nombre, apellido);
        this.fecha_nacimiento = fechaNacimiento;
        this.numero_documento = numeroDocumento;
        this.antecedentes = antecedentesMedicos;
    }
	
	
	
}

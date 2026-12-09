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


@Entity
@Table(name="USUARIOS_ARCHIVADOS")
@Inheritance(strategy = InheritanceType.JOINED) //clase padre de medicos y pacientes
@DiscriminatorColumn( // Indica si el usuario archivado es un médico o un paciente
	    name = "tipo_usuario",
	    discriminatorType = DiscriminatorType.STRING
	)
public class UsuarioArchivado {

	@Id
	@GeneratedValue(strategy= GenerationType.IDENTITY) //clave primaria automatic
	private Long id;
	
	@Column(nullable=false, unique=true) //columna de nicks, nullable(no acepta valores nulos y unique reestriccion de unicidad, no clave necesariamente)
	private String nickname;
	
	@Column(nullable=false, unique=true)
	private String email;
	
	@Column(nullable=false)
	private String nombre;
	
	@Column(nullable=false)
	private String apellido;
	
	protected UsuarioArchivado() {
	}
	protected UsuarioArchivado(String nickname, String email,String nombre, String apellido) {
			this.nickname = nickname;
			this.email = email;
			this.nombre = nombre;
			this.apellido = apellido;
	}
	public String getNickname() {
	    return nickname;
	}
}

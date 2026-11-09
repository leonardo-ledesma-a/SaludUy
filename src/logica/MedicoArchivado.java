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


import datatypes.Mes;


@Entity
@Table(name="MEDICOS_ARCHIVADOS")
@PrimaryKeyJoinColumn(name= "id_usuario")
//indica que id_usuario es la clave que relaciona ambas tablas. En MEDICOS_ARCHIVADOS funciona como PK y FK.



public class MedicoArchivado extends UsuarioArchivado { //clase q hereda
	
	@Column(nullable=false)
	private String numero_registro;
	
	@Enumerated(EnumType.STRING) //para los enumerados
	@Column(nullable=false)
	private Mes mes_licencia;
	
	@Convert(converter = EspecialidadesConverter.class) //convertimos las especialdiades para guardar sus nombres
	@Column(name = "especialidades")
	private List<String> especialidades;
	
	@Column()
	private String sitio_web;
	
	protected MedicoArchivado() {	
	}
	
	protected MedicoArchivado(String nickname,String nroRegistro, Mes mes,String nombre, String apellido,
			String email,List<String> especialidades, String sitioWeb) {
		super(nickname,email,nombre,apellido);
		this.numero_registro = nroRegistro;
		this.mes_licencia= mes;
		this.especialidades=especialidades;
		this.sitio_web= sitioWeb;
}
	
}

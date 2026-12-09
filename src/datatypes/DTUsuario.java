package datatypes;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlSeeAlso;

@XmlSeeAlso({DTPaciente.class, DTMedico.class})
@XmlAccessorType(XmlAccessType.FIELD)
public abstract class DTUsuario {
	
	private String nickname;
	private String nombre;
	private String apellido;
	private String correo;
	private String foto;
	
	public DTUsuario() {}
	
	public DTUsuario(String nickname, String nombre, String apellido, String correo, String foto){
		this.nickname = nickname;
		this.nombre = nombre;
		this.apellido = apellido;
		this.correo = correo;
		this.foto = foto;
	}
	
	 public String getNickname() {return this.nickname; }
	 
	 public String getNombre() {return this.nombre; }
	 
	 public String getApellido() {return this.apellido; }
	 
	 public String getCorreo() {return this.correo; }
	 
	 public String getFoto() {return this.foto; }
	 
	 @Override
	 public String toString() {
		 return this.nickname;
	 }

	 public void setNickname(String nickname) {
		 this.nickname = nickname;
	 }

	 public void setNombre(String nombre) {
		 this.nombre = nombre;
	 }

	 public void setApellido(String apellido) {
		 this.apellido = apellido;
	 }

	 public void setCorreo(String correo) {
		 this.correo = correo;
	 }

	 public void setFoto(String foto) {
		 this.foto = foto;
	 }	
}
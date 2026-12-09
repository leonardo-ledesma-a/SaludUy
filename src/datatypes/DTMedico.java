package datatypes;

import java.util.List;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;

@XmlAccessorType(XmlAccessType.FIELD)
public class DTMedico extends DTUsuario {

	private String nroRegistro;
	private Mes licencia;
	private float costoAdicional;
	private String sitioWeb;
	private List<DTConsulta> consultas;
	private List<String> especialidades;
	
	public DTMedico() {}
	
	public DTMedico(String nickname, String nombre, String apellido, String correo, String nroRegistro, Mes licencia, float costoAdicional, String sitioWeb, String foto) {
		super(nickname, nombre, apellido, correo, foto);
		this.nroRegistro = nroRegistro;
		this.licencia = licencia;
		this.costoAdicional = costoAdicional;
		this.sitioWeb = sitioWeb;
		this.especialidades = null;
		this.consultas = null;
	}
	
	public DTMedico(String nickname, String nombre, String apellido, String correo, String nroRegistro, Mes licencia, float costoAdicional, String foto) {
		super(nickname, nombre, apellido, correo, foto);
		this.nroRegistro = nroRegistro;
		this.licencia = licencia;
		this.costoAdicional = costoAdicional;
		this.sitioWeb = "";
		this.especialidades = null;
		this.consultas = null;
	}
	
	public DTMedico(String nickname, String nombre, String apellido, String correo, String nroRegistro, Mes licencia, float costoAdicional, String sitioWeb, List<DTConsulta> consultas, List<String> especialidades, String foto) {
		super(nickname, nombre, apellido, correo, foto);
		this.nroRegistro = nroRegistro;
		this.licencia = licencia;
		this.costoAdicional = costoAdicional;
		this.sitioWeb = sitioWeb;
		this.consultas = consultas;
		this.especialidades = especialidades;
	}

	public String getNroRegistro() {return this.nroRegistro; }
	
	public Mes getLicencia() {return this.licencia; }
	
	public float getCostoAdicional() {return this.costoAdicional; }
	
	public String getSitioWeb() {return this.sitioWeb; }

	public List<DTConsulta> getConsultas() {
		return consultas;
	}
	
	public List<String> getEspecialidades() {
		return especialidades;
	}

	public void setNroRegistro(String nroRegistro) {
		this.nroRegistro = nroRegistro;
	}

	public void setLicencia(Mes licencia) {
		this.licencia = licencia;
	}

	public void setCostoAdicional(float costoAdicional) {
		this.costoAdicional = costoAdicional;
	}

	public void setSitioWeb(String sitioWeb) {
		this.sitioWeb = sitioWeb;
	}

	public void setConsultas(List<DTConsulta> consultas) {
		this.consultas = consultas;
	}

	public void setEspecialidades(List<String> especialidades) {
		this.especialidades = especialidades;
	}
	
	
}

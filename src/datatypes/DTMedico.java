package datatypes;

import java.util.List;


public class DTMedico extends DTUsuario {

	private final String nroRegistro;
	private final Mes licencia;
	private final float costoAdicional;
	private final String sitioWeb;
	
	public DTMedico (String nickname,String nombre, String apellido, String correo, String nroRegistro, Mes licencia, float costoAdicional, String sitioWeb){
		super(nickname, nombre, apellido, correo);
		this.nroRegistro = nroRegistro;
		this.licencia = licencia;
		this.costoAdicional = costoAdicional;
		this.sitioWeb = sitioWeb;
	}
	
	public DTMedico (String nickname,String nombre, String apellido, String correo, String nroRegistro, Mes licencia, float costoAdicional, List<String> especialidades){
		super(nickname, nombre, apellido, correo);
		this.nroRegistro = nroRegistro;
		this.licencia = licencia;
		this.costoAdicional = costoAdicional;
		this.sitioWeb = "";
	}

	public String getNroRegistro() {return this.nroRegistro;}
	
	public Mes getLicencia() {return this.licencia;}
	
	public float getCostoAdicional() {return this.costoAdicional;}
	
	public String getSitioWeb() {return this.sitioWeb;}
	
	
}

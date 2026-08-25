package datatypes;

import datatypes.Mes;

public class DTMedico extends DTUsuario {

	private int nroRegistro;
	private Mes licencia;
	private float costoAdicional;
	private String sitioWeb;
	
	DTMedico (String nickname,String nombre, String apellido, String correo, int nroRegistro, Mes licencia, float costoAdicional, String sitioWeb){
		super(nickname, nombre, apellido, correo);
		this.nroRegistro = nroRegistro;
		this.licencia = licencia;
		this.costoAdicional = costoAdicional;
		this.sitioWeb = sitioWeb;
	}
	
	DTMedico (String nickname,String nombre, String apellido, String correo, int nroRegistro, Mes licencia, float costoAdicional){
		super(nickname, nombre, apellido, correo);
		this.nroRegistro = nroRegistro;
		this.licencia = licencia;
		this.costoAdicional = costoAdicional;
		this.sitioWeb = "";
	}
	
	public int getNroRegistro() {return this.nroRegistro;}
	
	public Mes getLicencia() {return this.licencia;}
	
	public float getCostoAdicional() {return this.costoAdicional;}
	
	public String getSitioWeb() {return this.sitioWeb;}
	
	
}

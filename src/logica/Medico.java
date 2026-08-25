package logica;

import datatypes.Mes;
import java.util.ArrayList;
import datatypes.DTUsuario;
import datatypes.DTMedico;
import datatypes.DTConsulta;

public class Medico extends Usuario {
	
	private int nroRegistro;
	private Mes licencia;
	private float costoAdicional;
	private String sitioWeb;
	
	private ArrayList <Especialidad> especialidades;
	private ArrayList <Consulta> consultas;
	
	//constructor
	
	Medico (String nickname, String nombre, String apellido, String correo, int nroRegistro, Mes licencia, float costoAdicional, String sitioWeb, ArrayList<Especialidad> especialidades){
		super(nickname, nombre, apellido, correo);
		this.nroRegistro = nroRegistro;
		this.licencia = licencia;
		this.costoAdicional = costoAdicional;
		this.sitioWeb = sitioWeb;
		this.especialidades = especialidades;
	}
	
	//contructor sin sitioweb
	
	Medico (String nickname,String nombre, String apellido, String correo, int nroRegistro, Mes licencia, float costoAdicional){
		super(nickname, nombre, apellido, correo);
		this.nroRegistro = nroRegistro;
		this.licencia = licencia;
		this.costoAdicional = costoAdicional;
		this.sitioWeb = "";
	}
	
	//getters
	
	public int getNroRegistro() {return this.nroRegistro;}
	
	public Mes getLicencia() {return this.licencia;}
	
	public float getCostoAdicional() {return this.costoAdicional;}
	
	public String getSitioWeb() {return this.sitioWeb;}
	
	//setters
	
	public void setNroRegistro(int nroRegistro) {this.nroRegistro = nroRegistro;}
	
	public void setLicencia(Mes licencia) {this.licencia = licencia;}
	
	public void setCostoAdicional(float costoAdicional) {this.costoAdicional = costoAdicional;}
	
	public void setSitioWeb(String sitioWeb) {this.sitioWeb = sitioWeb;}
	
	
	
	@Override
	public DTUsuario obtenerDTUsuario() {
		DTUsuario dtu = new DTMedico(this.getNickname(), this.getNombre(), this.getApellido(), this.getCorreo(), this.nroRegistro, this.licencia, this.costoAdicional, this.sitioWeb);
		return dtu;
		}
	
	
	public ArrayList<DTConsulta> obtenerConsultas() {
		ArrayList <DTConsulta> res;
		for (Consulta consulta : this.consultas) {
			res.add(consulta.getDTConsulta());
		}
		return res;
	}
	
	
}

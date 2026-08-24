package logica;

import datatypes.*;
import java.util.ArrayList;

public class Medico extends Usuario {
	
	private int nroRegistro;
	private Mes licencia;
	private float costoAdicional;
	private String sitioWeb;
	
	private ArrayList <Especialidad> especialidades;
	private ArrayList <Consulta> consultas;
	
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
	
	public int getNroRegistro() {return this.nroRegistro;}
	
	public Mes getLicencia() {return this.licencia;}
	
	public float getCostoAdicional() {return this.costoAdicional;}
	
	public String getSitioWeb() {return this.sitioWeb;}
	

	
	
	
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

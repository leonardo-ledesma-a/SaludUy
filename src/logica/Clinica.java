package logica;
import datatypes.DTClinica;
import datatypes.DiaSemana;
import java.time.LocalTime;
import java.util.HashMap;

public class Clinica {
	private String nombre;
	private String descripcion;
	private String direccion;
	private String sitioWeb;
	private float costoTicket;
	private float costoConsulta;
	private HashMap<String, DiaConsulta> diasconsulta;

	public Clinica() {};
	public Clinica(String nombre, String descripcion,
			String direccion, float costoTicket, float costoConsulta,String sitioWeb){
		    this.nombre = nombre;
		    this.descripcion = descripcion;
		    this.direccion = direccion;
		    this.sitioWeb = sitioWeb;
		    this.costoTicket = costoTicket;
		    this.costoConsulta = costoConsulta;
		    this.diasconsulta = new HashMap<>();

	};
	public Clinica(String nombre, String descripcion,
			String direccion, float costoTicket, float costoConsulta){
		    this.nombre = nombre;
		    this.descripcion = descripcion;
		    this.direccion = direccion;
		    this.costoTicket = costoTicket;
		    this.costoConsulta = costoConsulta;
		    this.diasconsulta = new HashMap<>();
	};
	/* public Clinica(Clinica obj1){
		this.nombre = obj1.nombre;
		this.descripcion = obj1.descripcion;
		this.direccion = obj1.direccion;
		this.sitioWeb = obj1.sitioWeb;
		this.costoTicket = obj1.costoTicket;
		this.costoConsulta = obj1.costoConsulta;
		this.diasconsulta = new HashMap<>();
	}; */
	public String getNombre() {
		return nombre;
	};
	/* public String getDescripcion() {
		return descripcion;
	};
	public String getDireccion() {
		return direccion;
	};
	public String getsitioWeb() {
		return sitioWeb;
	};
	public float getcostoTicket() {
		return costoTicket;
	}; */
	public float getcostoConsulta() {
		return costoConsulta;
	};
/*	public void setNombre(String nombre) {
		this.nombre = nombre;
	};
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	};
	public void setDireccion(String direccion) {
		this.direccion = direccion;
	};
	public void setcostoTicket(float costoTicket) {
		this.costoTicket = costoTicket;
	};
	public void setcostoConsulta(float costoConsulta) {
		this.costoConsulta = costoConsulta;
	};
	public void setsitioWeb(String sitioWeb) {
		this.sitioWeb = sitioWeb;
	}*/
	public void add(DiaConsulta dia) {
		this.diasconsulta.put(dia.getNombre(), dia);
	}
	
	
	public DTClinica getDTClinica() {
		DTClinica DT = new DTClinica(this.nombre, this.descripcion, this.direccion, 
				this.sitioWeb, this.costoTicket, this.costoConsulta);
		return DT;
		
	}
	/* public boolean altaDiaConsulta(String nombreDC, String nombreClinica, 
			String descripcion, DiaSemana dia, LocalTime horaInicio, String especialidad) {
		return false;
	};
	public boolean exists(String nombreDiaConsulta) {
		return diasconsulta.containsKey(nombreDiaConsulta);
	}*/
}

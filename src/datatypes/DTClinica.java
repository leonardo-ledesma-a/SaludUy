package datatypes;

import java.util.List;
import java.util.ArrayList;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;

@XmlAccessorType(XmlAccessType.FIELD)
public class DTClinica{
	private String nombre; 
	private String descripcion;
	private String direccion;
	private String sitioWeb;
	private float costoTicket;
	private float costoConsulta;
	private List<DTDiaConsultaDetallado> diasConsulta;
	private String foto;
	
	public DTClinica() {}
	
	public DTClinica(String nombre, String descripcion, String direccion, String sitioWeb, float costoTicket, float costoConsulta, List<DTDiaConsultaDetallado> diasConsulta, String foto) {
		this.nombre = nombre;
		this.descripcion = descripcion;
		this.direccion = direccion;
		this.sitioWeb = sitioWeb;
		this.costoTicket = costoTicket;
		this.costoConsulta = costoConsulta;
		this.diasConsulta = (diasConsulta == null) ? new ArrayList<>() : new ArrayList<>(diasConsulta);
		this.foto=foto;
	}
	public String getNombre() {
		return nombre;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public String getDireccion() {
		return direccion;
	}
	public String getSitioWeb() {
		return sitioWeb;
	}
	public float getCostoTicket() {
		return costoTicket;
	}
	public float getCostoConsulta() {
		return costoConsulta;
	}
	public List<DTDiaConsultaDetallado> getDiasConsulta() {
		return diasConsulta;
	}
	public String getFoto() {
		return foto;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}

	public void setSitioWeb(String sitioWeb) {
		this.sitioWeb = sitioWeb;
	}

	public void setCostoTicket(float costoTicket) {
		this.costoTicket = costoTicket;
	}

	public void setCostoConsulta(float costoConsulta) {
		this.costoConsulta = costoConsulta;
	}

	public void setDiasConsulta(List<DTDiaConsultaDetallado> diasConsulta) {
		this.diasConsulta = diasConsulta;
	}

	public void setFoto(String foto) {
		this.foto = foto;
	}
	
};
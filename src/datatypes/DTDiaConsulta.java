package datatypes;

import java.time.LocalTime;

import jakarta.xml.bind.annotation.adapters.XmlJavaTypeAdapter;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;

@XmlAccessorType(XmlAccessType.FIELD)
public class DTDiaConsulta {
	private String nombre;
	private String descripcion;
	private DiaSemana dia;
	@XmlJavaTypeAdapter(LocalTimeAdapter.class)
	private LocalTime horaInicio;
	private float costo;
	private String imagen;
	private String clinica;
	
	public DTDiaConsulta() {}
	
	public DTDiaConsulta(String nombre, String descripcion, DiaSemana dia, LocalTime horaInicio, float costo, String clinica, String imagen) {
		this.nombre = nombre;
		this.descripcion = descripcion;
		this.dia = dia;
		this.horaInicio = horaInicio;
		this.costo = costo;
		this.imagen = imagen;
		this.clinica = clinica;
	}
	public String getNombre() {
		return this.nombre;
	}
	public String getDescripcion() {
		return this.descripcion;
	}
	public DiaSemana getDia() {
		return this.dia;
	}
	public LocalTime getHoraInicio() {
		return this.horaInicio;
	}
	public float getCosto() {
		return this.costo;
	}
	public String getImagen() {
		return this.imagen;
	}
	public String getClinica() {
		return this.clinica; 
	}
	@Override
	public String toString() {
		return this.nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public void setDia(DiaSemana dia) {
		this.dia = dia;
	}

	public void setHoraInicio(LocalTime horaInicio) {
		this.horaInicio = horaInicio;
	}

	public void setCosto(float costo) {
		this.costo = costo;
	}

	public void setImagen(String imagen) {
		this.imagen = imagen;
	}

	public void setClinica(String clinica) {
		this.clinica = clinica;
	}
}

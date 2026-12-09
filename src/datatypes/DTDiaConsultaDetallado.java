package datatypes;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;

@XmlAccessorType(XmlAccessType.FIELD)
public class DTDiaConsultaDetallado extends DTDiaConsulta{
	private List<DTConsulta> consultas;
	private String especialidad;
	
	public DTDiaConsultaDetallado() {}
	
	public DTDiaConsultaDetallado(String nombre, String descripcion, DiaSemana dia, LocalTime horaInicio, float costo, List<DTConsulta> consultas, String clinica, String especialidad, String imagen) {
		super(nombre, descripcion, dia, horaInicio, costo, clinica, imagen);
		this.consultas = (consultas == null) ? new ArrayList<>() : new ArrayList<>(consultas);
		this.especialidad = especialidad;
	}
	
	public List<DTConsulta> getConsultas() { return this.consultas; }
	
	public String getEspecialidad() { return this.especialidad; }

	public void setConsultas(List<DTConsulta> consultas) {
		this.consultas = consultas;
	}

	public void setEspecialidad(String especialidad) {
		this.especialidad = especialidad;
	}
}
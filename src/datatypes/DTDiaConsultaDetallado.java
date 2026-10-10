package datatypes;

import java.time.LocalTime;
import java.util.List;


public class DTDiaConsultaDetallado extends DTDiaConsulta{
	private final List<DTConsulta> consultas;
	
	
	public DTDiaConsultaDetallado(String nombre, String descripcion, DiaSemana dia, LocalTime horaInicio, float costo, List<DTConsulta> consultas, String imagen) {
		super(nombre, descripcion, dia, horaInicio, costo, imagen);
		this.consultas = (consultas == null) ? List.of() : List.copyOf(consultas);
	}
	
	public List<DTConsulta> getConsultas() { return this.consultas; }
}
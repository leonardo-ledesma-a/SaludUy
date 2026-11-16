package logica;

import java.time.LocalDate;

import datatypes.DTMedicamento;

public class Medicamento {

	private static int proximaId = 0; //valor incremental para la id
	private String nombre;
	private String posologia;
	private float costo;
	private LocalDate fecha;
	private int id;
	private DetalleConsulta detalleConsulta;
	private SolicitudMedicamento solicitud;
		
	Medicamento(String nombre, String posologia, float costo, DetalleConsulta detalleConsulta){
		this.nombre = nombre;
		this.posologia = posologia;
		this.costo = costo;
		this.fecha = LocalDate.now();
		this.id = proximaId;
		proximaId++;
		this.detalleConsulta = detalleConsulta;
		solicitud = null;
	}
	
	DTMedicamento getDTMedicamento () {
		DTMedicamento dtm = new DTMedicamento(this.nombre, this.posologia, this.fecha, this.costo, this.id);
		return dtm;
	}
	
	int getId() {
		return this.id;
	}
	
	//DetalleConsulta getDetalleConsulta() {
		//return this.detalleConsulta;
	//}
	
	public void crearSolicitud(String direccion, LocalDate fechaEntrega, float costo) {
		solicitud = new SolicitudMedicamento(direccion, fechaEntrega, LocalDate.now(), costo, this);
		
	}
	
	public float getCosto() {
		return this.costo;
	}
	
	public LocalDate getFecha() {
		return fecha;
	}
	
	//public SolicitudMedicamento getSolicitud() {
		//return this.solicitud;
	//}
	
	public static void reiniciarIds() {
	    proximaId = 0;
	}
	
}
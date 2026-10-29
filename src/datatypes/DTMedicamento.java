package datatypes;
import java.time.LocalDate;


public class DTMedicamento {
	private final String nombre; 
	private final String posologia;
	private final LocalDate fecha;
	
	public DTMedicamento(String nombre, String posologia) {
		this.nombre=nombre;
		this.posologia=posologia;
		this.fecha=LocalDate.now();
	}
	public String getNombre() {
		return this.nombre;
	}
	public String getPosologia() {
		return this.posologia;
	}
	public LocalDate getFecha() {
		return this.fecha;
	}
}

package datatypes;
import java.time.LocalDate;


public class DTMedicamento {
	private final String nombre; 
	private final String posologia;
	private final LocalDate fecha;
	private final float costo;
	private final int id;
	
	public DTMedicamento(String nombre, String posologia, LocalDate fecha, float costo, int id) {
		this.nombre=nombre;
		this.posologia=posologia;
		this.fecha=fecha;
		this.costo=costo;
		this.id=id;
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
	public int getId() {
		return this.id;
	}
}

package datatypes;
import java.time.LocalDate;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.adapters.XmlJavaTypeAdapter;

@XmlAccessorType(XmlAccessType.FIELD)
public class DTMedicamento {
	private String nombre; 
	private String posologia;
	@XmlJavaTypeAdapter(LocalDateAdapter.class)
	private LocalDate fecha;
	private float costo;
	private int id;
	
	public DTMedicamento() {}
	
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
	public float getCosto() {
		return costo;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public void setPosologia(String posologia) {
		this.posologia = posologia;
	}

	public void setFecha(LocalDate fecha) {
		this.fecha = fecha;
	}

	public void setCosto(float costo) {
		this.costo = costo;
	}

	public void setId(int id) {
		this.id = id;
	}
}

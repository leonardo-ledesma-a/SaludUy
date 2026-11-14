package datatypes;


import java.time.LocalDate;
import java.util.List;

import jakarta.xml.bind.annotation.adapters.XmlJavaTypeAdapter;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;

@XmlAccessorType(XmlAccessType.FIELD)
public class DTConsulta {
	private String nombre;
	@XmlJavaTypeAdapter(LocalDateAdapter.class)
	private LocalDate fecha;
	private int numSala;
	private int nroDisp;
	private float costo;
	private int nroActual;
	private List<DTReserva> reservas;
	private String nombreMedico;
	private String apellidoMedico;
	private String nicknameMedico;
	private EstadoConsulta estadoActual;
	private String nombreDia;
	private String nombreClinica;
	private String imagen;
	private float calificacion;
	private int votos;
	
	public DTConsulta() {}
	
	public DTConsulta(String nombre, LocalDate fecha, int numSala, int nroDisp, float costo, int contador, List<DTReserva> reservas, String nombreMedico, String apellidoMedico, String nicknameMedico, EstadoConsulta estadoActual, String nombreDia, String nombreClinica, String imagen, float calificacion, int votos) {
		this.nombre=nombre;
		this.fecha=fecha;
		this.numSala=numSala;
		this.nroDisp=nroDisp;
		this.costo=costo;
		this.nroActual = contador;
		this.reservas = reservas;
		this.nombreMedico = nombreMedico;
		this.apellidoMedico = apellidoMedico;
		this.nicknameMedico = nicknameMedico;
		this.estadoActual= estadoActual;
		this.nombreDia = nombreDia;
		this.nombreClinica = nombreClinica;
		this.imagen = imagen;
		this.calificacion = calificacion;
		this.votos = votos;
	}
	
	public int getNroActual() {
		return nroActual;
	}
	
	public String getNombre() {
		return nombre;
	}
	public LocalDate getFecha() {
		return fecha;
	}
	public int getNumSala() {
		return numSala;
	}
	public int getNroDisp() {
		return nroDisp;
	}
	public float getCosto() {
		return costo;
	}
	public EstadoConsulta getEstadoActual() {
	    return estadoActual;
	}
	public List<DTReserva> getReservas() {
		return reservas;
	}
	public String getNombreMedico() {
		return nombreMedico;
	}
	public String getApellidoMedico() {
		return apellidoMedico;
	}
	public String getNicknameMedico() {
		return nicknameMedico;
	}
	public String getNombreDia() {
		return nombreDia;
	}
	public String getImagen() {
		return this.imagen;
	}
	public String getNombreClinica() {
		return this.nombreClinica;
	}
	public float getCalificacion() {
		return calificacion;
	}
	@Override
	public String toString() {
		return this.nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public void setFecha(LocalDate fecha) {
		this.fecha = fecha;
	}

	public void setNumSala(int numSala) {
		this.numSala = numSala;
	}

	public void setNroDisp(int nroDisp) {
		this.nroDisp = nroDisp;
	}

	public void setCosto(float costo) {
		this.costo = costo;
	}

	public void setNroActual(int nroActual) {
		this.nroActual = nroActual;
	}

	public void setReservas(List<DTReserva> reservas) {
		this.reservas = reservas;
	}

	public void setNombreMedico(String nombreMedico) {
		this.nombreMedico = nombreMedico;
	}

	public void setApellidoMedico(String apellidoMedico) {
		this.apellidoMedico = apellidoMedico;
	}

	public void setNicknameMedico(String nicknameMedico) {
		this.nicknameMedico = nicknameMedico;
	}

	public void setEstadoActual(EstadoConsulta estadoActual) {
		this.estadoActual = estadoActual;
	}

	public void setNombreDia(String nombreDia) {
		this.nombreDia = nombreDia;
	}

	public void setNombreClinica(String nombreClinica) {
		this.nombreClinica = nombreClinica;
	}

	public void setImagen(String imagen) {
		this.imagen = imagen;
	}

	public void setCalificacion(float calificacion) {
		this.calificacion = calificacion;
	}

	public int getVotos() {
		return votos;
	}

	public void setVotos(int votos) {
		this.votos = votos;
	}
}

package logica;

import java.time.LocalDate;

import java.util.Map;
import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;

import datatypes.DTReserva;
import datatypes.DTConsulta;
import datatypes.DTConsultaMedico;


public class Consulta {
	private String nombre;
	private LocalDate fecha;
	private int numSala;
	static private int contador = 0;
	private int nroDisp;
	private int nroActual;
	private float costo;
	private Medico medico;
	private Map<Integer,Reserva> reservas; //usar Integer en el map
	private DiaConsulta diaConsulta;
	
	public Consulta(String nombre, LocalDate fecha, int numSala, int nroDisp, float costo, Medico medico) {
		contador++;
		this.nroActual = contador;
		this.nombre=nombre;
		this.fecha=fecha;
		this.numSala=numSala;
		this.nroDisp=nroDisp;
		this.costo=costo;
		this.medico=medico;
		reservas= new HashMap<>();
	}
	
	public String getNickMedico() {
		return medico.getNickname();
	}
	

	public int getnroActual() {
		return this.nroActual;
	}
	
	public static int getContador() {
		return contador;
	}
	
	public String getNombreDiaConsulta() {
		return diaConsulta.getNombre();
	}
	
	public List<DTReserva> getDTReservas(){
		List<DTReserva> reservs= new ArrayList<>();
		for(Reserva r : reservas.values()) {
			DTReserva dtr= r.getDTReserva();
			reservs.add(dtr);
			
		}
		return reservs;
	}
	
	public DTConsulta getDTConsulta() {
		DTConsulta res= new DTConsulta(nombre,fecha,numSala,nroDisp,costo, nroActual);
		return res;
	}
	
	public DTConsultaMedico getConsultaMedico() {
		String nombreMedico = medico.getNombre();
		List<DTReserva> listReservas = new ArrayList<>();
		for (Reserva r : reservas.values()) {
			listReservas.add(r.getDTReserva());
		}
		DTConsultaMedico res = new DTConsultaMedico(nombre,fecha,numSala,nroDisp,costo,nombreMedico,listReservas);
		return res;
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
	public Medico getMedico() {
		return medico;
	}
	public List<Reserva> getReservas(){
		List<Reserva> reservs= new ArrayList<>();
		for(Reserva r : reservas.values()) {
			reservs.add(r);
		}
		return reservs;
	}
	
	public void agregarReserva(Reserva r) {
		reservas.put(r.getNroPaciente(), r);
		r.setConsulta(this);
	}
	
	public void agregarConjuntoConsultas() {
		medico.agregarConsulta(this);
	}
	
	public boolean hayCupos() {
		return (nroDisp > 0);
	}
	
	public boolean yaReservado(String nicknamePaciente) {
		for (Reserva r : reservas.values()) {
			if (nicknamePaciente.equals(r.getNickPaciente())) {
				return true;
			}
		}
		return false;
	}
}

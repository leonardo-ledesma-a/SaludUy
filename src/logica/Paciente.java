package logica;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import datatypes.DTUsuario;
import datatypes.DTPaciente;
import datatypes.DTReserva;
import datatypes.DTBeneficioAnual;
import java.util.ArrayList;
import java.util.List;
import excepciones.PacienteYaTieneReservaException;

public class Paciente extends Usuario{
	private LocalDate fechaNacimiento;
	private LocalDate fechaIngreso;
	private String ci;
	private String antecedentes;
	
	private Map <Integer, BeneficioAnual> beneficiosPorAnio;
	private List<Reserva> reservas;
	
	public Paciente(String nickname, String nombre, String apellido, String correo, LocalDate fechaNacimiento, LocalDate fechaIngreso, String ci, String antecedentes) {
		super(nickname, nombre, apellido, correo);
		this.fechaNacimiento = fechaNacimiento;
		this.fechaIngreso = fechaIngreso;
		this.ci = ci;
		this.antecedentes = antecedentes;
		this.reservas = new ArrayList<>();
		this.beneficiosPorAnio = new HashMap<>();
	}
	

	public LocalDate getFechaNacimiento() { return fechaNacimiento; }
	
	/* public LocalDate getFechaIngreso() { return fechaIngreso; }
	
	public String getCi() { return ci; }

	public String getAntecedentes() { return antecedentes; } */
	
	public Map<Integer, BeneficioAnual> getBeneficiosPorAnio() { return beneficiosPorAnio; }
	
	
	@Override 
	public DTUsuario obtenerDTUsuario() {
		DTUsuario dtu = new DTPaciente(this.getNickname(), this.getNombre(), this.getApellido(), this.getCorreo(), this.fechaNacimiento, this.fechaIngreso, this.ci, this.antecedentes, this.obtenerReservas());
		return dtu;
	}
	
	public List<DTReserva> obtenerReservas() {
		List<DTReserva> resultado = new ArrayList<>();
		for (Reserva r: reservas) {
			DTReserva dtr = r.getDTReserva();
			resultado.add(dtr);
		}
		return resultado;
	}
	
	public List<DTBeneficioAnual> getBeneficiosAnual() {
		List<DTBeneficioAnual> res = new ArrayList<>();
		for (BeneficioAnual b : beneficiosPorAnio.values()) {
			DTBeneficioAnual dba = new DTBeneficioAnual(b.getAnio(), b.getCantidadOrdenes(), b.getCantidadOrdenes(), this.getNickname());
			res.add(dba);
		}
		return res;
	}
	
	
	public Reserva crearReserva(String nombreConsulta, LocalDate fecha, int nroPaciente, float costo, boolean usaBeneficio) throws PacienteYaTieneReservaException{
		Reserva re;
		for (Reserva r: reservas)
		{

		if (r.getNombreConsulta().equals(nombreConsulta)) {
			throw new PacienteYaTieneReservaException();
		}
	
	}
		re = new Reserva(fecha, nroPaciente, costo, usaBeneficio, this);
		reservas.add(re);
		return re;
	}
	
	public boolean tieneBeneficio(int anio) {
		return beneficiosPorAnio.containsKey(anio);
	}
	
	public void crearBeneficioAnual(int anio, int cantOrdenes, int cantTickets) {
		BeneficioAnual ba = new BeneficioAnual(anio, cantOrdenes, cantTickets, this);
		beneficiosPorAnio.put(anio, ba);
	}
	
	public void editarBeneficioAnual(int anio, int cantOrdenes, int cantTickets) {
		BeneficioAnual ba = beneficiosPorAnio.get(anio);
		if (ba != null) {
			ba.setCantidadOrdenes(cantOrdenes);
			ba.setCantidadTickets(cantTickets);
		}
	}
	
	public List<DTBeneficioAnual> listarBeneficiosAnual() {
		List<DTBeneficioAnual> resultado = new ArrayList<>();
		for (BeneficioAnual b : beneficiosPorAnio.values()) {
			DTBeneficioAnual dtba = new DTBeneficioAnual(b.getAnio(), b.getCantidadOrdenes(), b.getCantidadTickets(), this.getNickname());
			resultado.add(dtba);
		}
		return resultado;
	}

	/*public Map<Integer, BeneficioAnual> getBeneficiosPorAnio() {
		return beneficiosPorAnio;
	}


	public void setBeneficiosPorAnio(Map<Integer, BeneficioAnual> beneficiosPorAnio) {
		this.beneficiosPorAnio = beneficiosPorAnio;
	}


	public List<Reserva> getReservas() {
		return reservas;
	}


	public void setReservas(List<Reserva> reservas) {
		this.reservas = reservas;
	}*/


	public void setAntecedentes(String antecedentes) {
		this.antecedentes = antecedentes;
	}


	public void setFechaNacimiento(LocalDate fechaNacimiento) {
		this.fechaNacimiento = fechaNacimiento;
	}


	public void setFechaIngreso(LocalDate fechaIngreso) {
		this.fechaIngreso = fechaIngreso;
	}


	public void setCi(String ci) {
		this.ci = ci;
	}
	
	public void setBeneficiosPorAnio(Map<Integer,BeneficioAnual> beneficios) {
		this.beneficiosPorAnio = beneficios;
	}
	
	
}
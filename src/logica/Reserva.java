package logica;

import datatypes.DTReserva;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Reserva {
	private LocalDate fecha;
	private int nroPaciente;
	private float costo;
	private boolean usaBeneficio;
	private Paciente paciente;
	private Consulta consulta;

	public LocalDate getFecha() {
		return this.fecha;
	};

	public int getNroPaciente() {
		return this.nroPaciente;
	}

	public float getCosto() {
		return this.costo;
	}

	public boolean isUsaBeneficio() {
		return usaBeneficio;
	}
	
	public Paciente getPaciente() {
		return paciente;
	}
	
	public Consulta getConsulta() {
		return consulta;
	}

	public void setFecha(LocalDate fecha) {
		this.fecha = fecha;
	};

	public void setNroPaciente(int nroPaciente) {
		this.nroPaciente = nroPaciente;
	}

	public void setCosto(float costo) {
		this.costo = costo;
	}
	
	public void setUsaBeneficio(boolean usaBeneficio) {
		this.usaBeneficio = usaBeneficio;
	}
	
	public void setPaciente(Paciente paciente) {
		this.paciente = paciente;
	}
	
	public void setConsulta(Consulta consulta) {
		this.consulta = consulta;
	}

	public Reserva() {
	};

	public Reserva(LocalDate fecha, int nroPaciente, float costo, boolean usaBeneficio, Paciente paciente) {
		this.fecha = fecha;
		this.nroPaciente = nroPaciente;
		this.costo = costo;
		this.usaBeneficio = usaBeneficio; // agrego
		this.paciente = paciente;
	};

	Reserva(Reserva obj) {
		this.fecha = obj.fecha;
		this.nroPaciente = obj.nroPaciente;
		this.costo = obj.costo;
	};

	public DTReserva getDTReserva() {
		DTReserva DT = new DTReserva(this.fecha, this.nroPaciente, this.costo, this.usaBeneficio, this.paciente.getNickname(), this.consulta.getNombre());
		return DT;
	};

	public String getNickPaciente() {
		return (paciente.getNickname());
	}
	
	public String getNombreConsulta() {
		return (consulta.getNombre());
	}

};
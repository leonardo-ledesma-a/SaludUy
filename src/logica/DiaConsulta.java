package logica;

import datatypes.DiaSemana;
import datatypes.DTDiaConsulta;
import datatypes.DTConsulta;
import datatypes.DTDiaConsultaDetallado;
import datatypes.DTConsultaMedico;
import java.time.LocalDate;
import java.util.List;
import java.time.LocalTime;
import java.util.ArrayList;

public class DiaConsulta {

	
private String nombre;
private String descripcion;
private DiaSemana dia;
private LocalTime horaInicio;	
private float costo;

private Clinica clinica;
private Especialidad especialidad;
private List<Consulta> consultas;

DiaConsulta(String nombre, String descripcion, DiaSemana dia, LocalTime horaInicio, Clinica clinica, Especialidad especialidad){
	this.nombre = nombre;
	this.descripcion = descripcion;
	this.dia = dia;
	this.horaInicio = horaInicio;	
	this.clinica = clinica;	
	this.especialidad = especialidad;
	float costoC = clinica.getcostoConsulta();
	this.costo = (costoC + costoC * (especialidad.getCosto()/100));
	this.consultas = new ArrayList<>();
	
}

public void asociarDiaConsultaClinica() {
	clinica.add(this);
}
//getters
public void asociarDiaConsultaEspecialidad() {
	especialidad.add(this);
}

public String getNombre() {return nombre;}

public String getDescripcion() {return descripcion;}

public DiaSemana getDia() {return dia;}

public LocalTime getHoraInicio() {return horaInicio;}

public Especialidad getEspecialidad() {return especialidad;}

public float getCosto() {return costo;}

public DTDiaConsulta getDTDiaConsulta() {
	DTDiaConsulta dtc = new DTDiaConsulta(this.nombre, this.descripcion, this.dia, this.horaInicio, this.costo);
	return dtc;
}

//setters 

public void setNombre(String nombre) {this.nombre = nombre;}

public void setDescripcion(String descripcion) {this.descripcion = descripcion;}

public void setDia(DiaSemana dia) {this.dia = dia;}

public void setHoraInicio(LocalTime horaInicio) {this.horaInicio = horaInicio;}

public void setCosto(float costo) {this.costo = costo;}


public List<DTConsulta> getConsultas(){
	List<DTConsulta> res = new ArrayList<>();
	for (Consulta consulta : this.consultas) {
		res.add(consulta.getDTConsulta());
	}
	return res;
}

public boolean existeConsulta(Reserva reserva, String nombreConsulta) {
	
	int fin = this.consultas.size();
	int i = 0;
	boolean encontrado = false;
	
	while ((!encontrado) && (i < fin)){										//itera desde el inicio buscando la consulta con nombre nombreConsulta
		encontrado = consultas.get(i).getNombre().equals(nombreConsulta);
		i++;
	}
	
	if (encontrado) {														//Si la encontró agrega la reserva a esa consulta;
		consultas.get(i).agregarReserva(reserva);
	}
	
	return encontrado;
	
}

public boolean existeConsultaNombre(String nombre) {
	for(Consulta c : consultas) {
		if(c.getNombre().equals(nombre)) {
			return true;
		}
	}
	return false;
}

public void agregarConsulta(Consulta c) {
	consultas.add(c);
}

public Consulta crearConsulta(String nombre, LocalDate fecha, int numSala, int nroDisp, float costo, Medico m) {
	Consulta c = new Consulta(nombre,fecha,numSala,nroDisp,costo,m);
	consultas.add(c);
	return c;
}

public boolean existeMedicoEspecialidad(String nick) {
	return especialidad.existsMedico(nick);
}

public int disponibleReserva(String nicknamePaciente, String nombreConsulta) {
	int error = 0;
	for (Consulta c : consultas) {
		if (nombreConsulta.equals(c.getNombre())) {
			boolean hayC = c.hayCupos();
			if (hayC) {
				boolean yaR = c.yaReservado(nicknamePaciente);
				if (yaR) {
					error = 2;
				}
			} else {
				error = 1;
			}
		}
	}
	return error;
}

public DTDiaConsultaDetallado getDTDiaConsultaDetallado() {
	List<DTConsulta> resultado = new ArrayList<>();
	for (Consulta c : consultas) {
		resultado.add(c.getDTConsulta());
	}
	
	return (new DTDiaConsultaDetallado(nombre, descripcion, dia, horaInicio, costo, resultado));
}

public DTConsultaMedico getConsultaMedico(String nombreConsulta) {
	for (Consulta c :consultas) {
		if (nombreConsulta.equals(c.getNombre())) {
			return (c.getConsultaMedico());
		}
	}
	return null;
}

}

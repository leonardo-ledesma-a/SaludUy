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
import java.util.Map;
import java.util.HashMap;
import java.util.Iterator;

public class DiaConsulta {

	
private String nombre;
private String descripcion;
private DiaSemana dia;
private LocalTime horaInicio;	
private float costo;

private Clinica clinica;
private Especialidad especialidad;
private Map<String, Consulta> consultas;

DiaConsulta(String nombre, String descripcion, DiaSemana dia, LocalTime horaInicio, Clinica clinica, Especialidad especialidad){
	this.nombre = nombre;
	this.descripcion = descripcion;
	this.dia = dia;
	this.horaInicio = horaInicio;	
	this.clinica = clinica;	
	this.especialidad = especialidad;
	float costoC = clinica.getcostoConsulta();
	this.costo = (costoC + costoC * (especialidad.getCosto()/100));
	this.consultas = new HashMap<>();
	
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
	for (Consulta consulta : consultas.values()) {
		res.add(consulta.getDTConsulta());
	}
	return res;
}

public boolean existeConsulta(Reserva reserva, String nombreConsulta) {
	Consulta entry = null;
     Iterator<Consulta> it = consultas.values().iterator();
    boolean encontrado = false;

    while ((!encontrado) && it.hasNext()){
    	entry = it.next();
        encontrado = entry.getNombre().equals(nombreConsulta);
    }

    if (encontrado) {
        entry.agregarReserva(reserva);
    }

    return encontrado;
}

public boolean existeConsultaNombre(String nombre) {
	for(Consulta c : consultas.values()) {
		if(c.getNombre().equals(nombre)) {
			return true;
		}
	}
	return false;
}

public void agregarConsulta(Consulta c) {
	consultas.put(c.getNombre(), c);
}

public Consulta crearConsulta(String nombre, LocalDate fecha, int numSala, int nroDisp, float costo, Medico m) {
	Consulta c = new Consulta(nombre,fecha,numSala,nroDisp,costo,m);
	consultas.put(nombre, c);
	return c;
}

public boolean existeMedicoEspecialidad(String nick) {
	return especialidad.existsMedico(nick);
}

public int disponibleReserva(String nicknamePaciente, String nombreConsulta) {
	int error = 0;
	for (Consulta c : consultas.values()) {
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
	for (Consulta c : consultas.values()) {
		resultado.add(c.getDTConsulta());
	}
	
	return (new DTDiaConsultaDetallado(nombre, descripcion, dia, horaInicio, costo, resultado));
}

public DTConsultaMedico getConsultaMedico(String nombreConsulta) {
	for (Consulta c :consultas.values()) {
		if (nombreConsulta.equals(c.getNombre())) {
			return (c.getConsultaMedico());
		}
	}
	return null;
}

}

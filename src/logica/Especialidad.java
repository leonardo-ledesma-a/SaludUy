package logica;
import java.util.ArrayList;

import java.util.ArrayList;
import java.util.List;

public class Especialidad{
	private String nombre;
	private int costo;
	private List<Medico> medicos;
	private List<DiaConsulta> diasConsulta;
	
	public Especialidad(String nombre,int costo) {
		this.costo = costo;
		this.nombre = nombre;
		medicos = new ArrayList<>();
		diasConsulta = new ArrayList<>();
	}
	
	public Especialidad() {}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public int getCosto() {
		return costo;
	}

	public void setCosto(int costo) {
		this.costo = costo;
	}

	public List<Medico> getMedicos() {
		return medicos;
	}

	public void setMedicos(List<Medico> medicos) {
		this.medicos = medicos;
	}

	public List<DiaConsulta> getDiasConsulta() {
		return diasConsulta;
	}

	public void setDiasConsulta(List<DiaConsulta> diasConsulta) {
		this.diasConsulta = diasConsulta;
	}
	public void add(DiaConsulta dc) {
	    diasConsulta.add(dc);
	}
	
	public Medico existeMedico(String nick) {
		for(Medico m : medicos) {
			if(m.getNickname().equals(nick)) {
				return m;
			}
		}
		return null;
	}
}

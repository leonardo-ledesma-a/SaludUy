package logica;

import java.util.Map;
import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;
import java.time.LocalDate;
import datatypes.DTDiaConsulta;

public class HandlerDiaConsulta {
	private static HandlerDiaConsulta instance;
	private Map<String,DiaConsulta> diasConsulta;
	private HandlerDiaConsulta() {
		diasConsulta=new HashMap<>();
	}
	public static HandlerDiaConsulta getInstance() {
		if(instance==null) {
			instance= new HandlerDiaConsulta();
		}
		return instance;
	}
	
	public void agregarReservaConsulta(Reserva r, String nomConsulta){ 
		boolean existe=false;
		for(DiaConsulta d : diasConsulta.values()) {
			existe = d.existeConsulta(r, nomConsulta);
			if (existe) {
				break;
			}
		
		}
	}
	public List<DTDiaConsulta> obtenerDTDiasConsulta(){
		List<DTDiaConsulta> dias= new ArrayList<>();
		for(DiaConsulta d : diasConsulta.values()) {
			DTDiaConsulta dtc= d.getDTDiaConsulta();
			dias.add(dtc);
			
		}
		return dias;
		
	}
	
	public boolean existeNombreConsulta(String nom) {
		for(DiaConsulta d : diasConsulta.values()) {
			boolean encontrado= d.existeConsultaNombre(nom);
			if( encontrado==true) {
				return true;
			}
			
		}
		return false;
	}
	
	public DiaConsulta getDiaConsulta(String nombreDia) {
		return diasConsulta.get(nombreDia); //a traves de la clave el mapa devuelve el diaConsutla correspondiente
	}
	
	public void crearConsulta(String nombre, LocalDate fecha, int numSala, int nroDisp, float costo, Medico m, DiaConsulta dc) {
		Consulta c= new Consulta(nombre,fecha,numSala,nroDisp,costo,m);
		dc.agregarConsulta(c);
		m.agregarConsulta(c);
	}
}

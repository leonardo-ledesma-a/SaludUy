package logica;

import java.util.Map;
import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;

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
	
	public DiaConsulta obtenerDiaConsulta(String nombre) {
		return diasConsulta.get(nombre); //get(nombre) equivale a find(nombre)
	}
	public boolean existe(String nombreDC) {
		return diasConsulta.containsKey(nombreDC);
	}
}

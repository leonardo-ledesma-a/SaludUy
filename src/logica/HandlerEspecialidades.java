package logica;

import java.util.Map;
import java.util.HashMap;

public class HandlerEspecialidades{
	private static HandlerEspecialidades instance;
	private static Map<String, Especialidad> especialidades;
	
	private HandlerEspecialidades() {
		especialidades = new HashMap<>();
	}
	
	
	public static HandlerEspecialidades getInstance() {
		if (instance == null) {
			instance = new HandlerEspecialidades();
		}
		return instance;
	}
	
	public void add(Especialidad esp) {
		especialidades.put(esp.getNombre(),esp);
	}
	
	public Especialidad find(String nombre) {
		return especialidades.get(nombre);
	}
	
	public void crearEspecialidad(String nombre,int costo) {
		if (this.find(nombre) != null) {
			return;
		}
		Especialidad esp = new Especialidad(nombre,costo);
		especialidades.put(nombre, esp);
	}
	
	
}
package logica;

import java.util.HashMap;
import java.util.Map;

public class HandlerUsuario {
	private static HandlerUsuario instance;
	
	private Map<String, Usuario> users;
	
	private HandlerUsuario(){};
	
	
	public HandlerUsuario getInstance() {
		if (instance == null) {
			instance = new HandlerUsuario();
		}
		return instance;
	}
	
	//public HandlerUsuario
	
}

package logica;
import java.util.Map;
import java.util.HashMap;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;
import datatypes.DTClinica;
import datatypes.DiaSemana;

class HandlerClinica{

private	static HandlerClinica instance;
private	HashMap<String, Clinica> clinicas;


private HandlerClinica() {
    clinicas = new HashMap<>();
}
public static HandlerClinica getInstance() {
	if (instance == null) {
		instance = new HandlerClinica();
	}
 return instance;
};

public List<String> listarNombreClinicas(){
	
	Iterator<Map.Entry<String, Clinica>> it = clinicas.entrySet().iterator();
	List<String> conjunto = new ArrayList<String>();
	while (it.hasNext()) {	
		Map.Entry<String, Clinica> entry = it.next();
		conjunto.add(entry.getKey());
	};
return conjunto;
}

public boolean exists(String nombreClinica) {
	return clinicas.containsKey(nombreClinica);
}

public Clinica getClinica(String nombreClinica) {
		return clinicas.get(nombreClinica);
}

public void add(Clinica clinica) {
	clinicas.put(clinica.getNombre(),clinica);
}

public void limpiarInstancia() {
	instance = null;
}

}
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

private HandlerClinica() {};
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
};

public DTClinica seleccionarClinica(String nombreClinica) {
	
	Clinica c = clinicas.get(nombreClinica);
    return c.getDTClinica();
};

public boolean altaClinica(String nombreClinica, String descripcion, String direccion, float costoTicketMedicamento,
		float costoOrdenConsulta) {
		boolean Existe = clinicas.containsKey(nombreClinica);
		if (!Existe) {
			Clinica c = new Clinica(nombreClinica, descripcion,
					direccion, costoTicketMedicamento, costoOrdenConsulta);
			clinicas.put(nombreClinica, c);
			return true; //Alta dada con éxito
	
		}
	return false; // No se puede dar de alta porque ya existe un usuario con ese nombre
}

public Clinica buscarClinica(String nombreClinica) {
		return clinicas.get(nombreClinica);
}

}
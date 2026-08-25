package logica;
import java.util.Map;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import java.util.Iterator;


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
public Set<String> listarNombreClinicas(){
	Iterator<Map.Entry<String, Clinica>> it = clinicas.entrySet().iterator();
	HashSet<String> conjunto = new HashSet();
	while (it.hasNext()) {	
		Map.Entry<String, Clinica> entry = it.next();
		conjunto.add(entry.getKey());
	};
return conjunto;
};
	
	
}
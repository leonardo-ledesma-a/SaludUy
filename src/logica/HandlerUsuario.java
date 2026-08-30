package logica;

import java.util.Map;
import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;
import datatypes.DTPaciente;
import datatypes.DTUsuario;


public class HandlerUsuario {
private static HandlerUsuario instance;

private Map<String, Usuario> users;

private HandlerUsuario() {
    users = new HashMap<>();
}

public static HandlerUsuario getInstance() {
    if (instance == null) {
        instance = new HandlerUsuario();
    }
    return instance;
}

public int existeNicknameCorreo(String nickname, String correo) {	//0 = ok, 1 = nick repetido, 2 = correo repetido

    boolean existeNick = users.containsKey(nickname);
    boolean existeCorreo = false;

    for (Usuario u : users.values()) {
        if (u.getCorreo().equals(correo)) {
            existeCorreo = true;
        }
    }

    if (!existeNick && !existeCorreo)
        return 0;

    if (existeNick && !existeCorreo)
        return 1;

    if (!existeNick && existeCorreo)
        return 2;

    return 3;
}

public void agregarPaciente(Paciente p) {
    users.put(p.getNickname(), p);
}

public void agregarMedico(Medico m) {
    users.put(m.getNickname(), m);
}

public List<DTUsuario> listarPacientes() {

    List<DTUsuario> pacientes = new ArrayList<>();

    for (Usuario u : users.values()) {

        if (u instanceof Paciente) {

            Paciente p = (Paciente) u;

            DTUsuario dtp = p.obtenerDTUsuario();

            pacientes.add(dtp);
        }
    }

    return pacientes;
}

public List<DTUsuario> listarMedicos(){

    List<DTUsuario> medicos = new ArrayList<>();

    for (Usuario u : users.values()) {

        if (u instanceof Medico) {

            Medico m = (Medico) u;

            DTUsuario dtp = m.obtenerDTUsuario();

            medicos.add(dtp);
        }
    }

    return medicos;
}

public List<String> listarUsuarios(){
	List<String> usuarios = new ArrayList<>();
	for (Usuario u : users.values()) {
		usuarios.add(u.getNickname());
	}
	return usuarios;
}

public Usuario obtenerUsuario(String nickname) {
    return users.get(nickname);
}


public Usuario obtenerPaciente(String nickname) {
	Usuario p = users.get(nickname);
	if (p instanceof Paciente) {
		return p;
	}
	return null;
}


public Usuario obtenerMedico(String nickname) {
	Usuario m = users.get(nickname);
	if (m instanceof Medico) {
		return m;
	}
	return null;
}
public void limpiarInstancia() {
	instance = null;
}
}
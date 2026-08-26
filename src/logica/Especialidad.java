package logica;

public class Especialidad{
	private String nombre;
	private int costo;
	private ArrayList<Medico> medicos;
	private ArrayList<DiaConsulta> diasConsulta;
	
	public Especialidad(String nombre,int costo) {
		this.costo = costo;
		this.nombre = nombre;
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

	public ArrayList<Medico> getMedicos() {
		return medicos;
	}

	public void setMedicos(ArrayList<Medico> medicos) {
		this.medicos = medicos;
	}

	public ArrayList<DiaConsulta> getDiasConsulta() {
		return diasConsulta;
	}

	public void setDiasConsulta(ArrayList<DiaConsulta> diasConsulta) {
		this.diasConsulta = diasConsulta;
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

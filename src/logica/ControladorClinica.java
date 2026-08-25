package logica;

import java.util.List;
import datatypes.DTClinica;

public class ControladorClinica implements IControladorClinica{

	@Override
	public boolean altaClinica(String nombreClinica, String descripcion, String direccion, float costoTicketMedicamento,
			float costoOrdenConsulta) {
		HandlerClinica hc = HandlerClinica.getInstance();
		return hc.altaClinica(nombreClinica, descripcion, direccion, costoTicketMedicamento, costoOrdenConsulta);
	}

	@Override
	public List<String> listarNombreClinicas() {
		HandlerClinica hc = HandlerClinica.getInstance();
		return hc.listarNombreClinicas();
	}

	@Override
	public DTClinica seleccionarClinica(String nombreClinica) {
		// TODO Auto-generated method stub
		HandlerClinica hc = HandlerClinica.getInstance();
		return hc.seleccionarClinica(nombreClinica);
	}
	
};
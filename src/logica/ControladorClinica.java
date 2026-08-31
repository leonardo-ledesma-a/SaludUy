package logica;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import datatypes.DTClinica;
import excepciones.ClinicaRepetidaException;

public class ControladorClinica implements IControladorClinica{

	@Override
	public List<String> listarNombreClinicas(){
		HandlerClinica hc = HandlerClinica.getInstance();
		return hc.listarNombreClinicas();
	};

	@Override
	public DTClinica seleccionarClinica(String nombreClinica) {
		HandlerClinica hc = HandlerClinica.getInstance();
		Clinica clinica = hc.getClinica(nombreClinica);
		
		return clinica.getDTClinica();
	};
	
	@Override
	public void altaClinica(String nombreClinica, String descripcion, String direccion, float costoTicketMedicamento,
	        float costoOrdenConsulta, String sitioWeb) throws ClinicaRepetidaException {
	    HandlerClinica hc = HandlerClinica.getInstance();
	    if (hc.exists(nombreClinica)) {
	        throw new ClinicaRepetidaException();
	    }
	    Clinica clinica;
	    if (sitioWeb == null) {
	        clinica = new Clinica(nombreClinica, descripcion, direccion, costoTicketMedicamento, costoOrdenConsulta, sitioWeb);
	    } else {
	        clinica = new Clinica(nombreClinica, descripcion, direccion, costoTicketMedicamento, costoOrdenConsulta);
	    }
	    hc.add(clinica);
	}
}

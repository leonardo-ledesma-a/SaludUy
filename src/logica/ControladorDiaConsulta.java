package logica;

import java.time.LocalTime;

import java.time.LocalDate;
import java.util.List;

import excepciones.DiaConsultaRepetidoException;
import datatypes.DiaSemana;
import datatypes.DTConsulta;
import datatypes.DTDiaConsulta;

public class ControladorDiaConsulta implements IControladorDiaConsulta {
	
	@Override
	public List<DTDiaConsulta> listarDiasConsultas() {
		HandlerDiaConsulta hdc = HandlerDiaConsulta.getInstance();
		return (hdc.getDTDiasConsulta());
	}
	
	
	@Override
	public List<DTConsulta> listarConsultasDiaConsulta(String nombreDiaConsulta){
		HandlerDiaConsulta dtc = HandlerDiaConsulta.getInstance();
		DiaConsulta dc = dtc.getDiaConsulta(nombreDiaConsulta);
		return (dc.obtenerConsultas());
	}
	
	
	@Override
	public int seleccionarPacienteConsulta(String nicknameP,String nombreC,String nombreDC) {
		HandlerDiaConsulta hdc = HandlerDiaConsulta.getInstance();
		DiaConsulta dc = hdc.getDiaConsulta(nombreDC);
		return (dc.disponibleReserva(nicknameP, nombreC));
	}
	
	
	@Override
	public int altaConsulta(String nombre, LocalDate fecha, int numSala, int nroDisp, String nickMedico, String nomDiaConsulta) {
		HandlerDiaConsulta hd= HandlerDiaConsulta.getInstance();
		boolean uno= hd.existeNombreConsulta(nombre);
		if(uno==true) {
			return 1;
		}
		DiaConsulta dc= hd.getDiaConsulta(nomDiaConsulta);
		Medico m = dc.getEspecialidad().findMedico(nickMedico);
		boolean contieneMedico = dc.getEspecialidad().existsMedico(nickMedico);
		if(!contieneMedico) {
			return 2;
		}
		DiaSemana f = dc.getDia();
		if (f.ordinal() != fecha.getDayOfWeek().ordinal()){
			return 3;
		}
		float costoBase = dc.getCosto();
		float costoAdicional= m.getCostoAdicional();
		float costoConsulta= costoBase+(costoBase*costoAdicional / 100);
		Consulta c = dc.crearConsulta(nombre, fecha, numSala, nroDisp, costoConsulta, m);
		c.agregarConjuntoConsultas();
		return 0;
	}

	@Override
	public void altaDiaConsulta(String nombreDC, String descripcion, DiaSemana dia, LocalTime horaInicio, String clinica, String especialidad) 
									throws DiaConsultaRepetidoException {
		
		HandlerDiaConsulta hdc = HandlerDiaConsulta.getInstance();
		
		if (hdc.existe(nombreDC)) {
			throw new DiaConsultaRepetidoException();
		}
		
		HandlerClinica hc = HandlerClinica.getInstance();
		Clinica objClinica = hc.buscarClinica(clinica);
		
		HandlerEspecialidades he = HandlerEspecialidades.getInstance();
		Especialidad objEspecialidad = he.find(especialidad);
		
		DiaConsulta diaConsulta = new DiaConsulta(nombreDC, descripcion, dia, horaInicio, objClinica, objEspecialidad);
		objClinica.add(diaConsulta);
		objEspecialidad.add(diaConsulta);
		hdc.add(diaConsulta);
		
	}


	}


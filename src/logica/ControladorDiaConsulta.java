package logica;

import java.time.LocalTime;

import datatypes.DiaSemana;
import java.time.LocalDate;
import java.util.List;

import datatypes.DTConsulta;
import datatypes.DTDiaConsulta;

public class ControladorDiaConsulta implements IControladorDiaConsulta {
	
	@Override
	public List<DTDiaConsulta> listarDiasConsultas() {
		HandlerDiaConsulta hdc = HandlerDiaConsulta.getInstance();
		return (hdc.obtenerDTDiasConsulta());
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
		//aca deberiamos agarrar el dia de la fecha y comaprarlo con f
		if (f != diaFecha) {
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
	public boolean altaDiaConsulta(String nombreDC, String descripcion, DiaSemana dia, LocalTime horaInicio, Clinica c,
			 Especialidad e) {
		// TODO Auto-generated method stub
		HandlerDiaConsulta hc = HandlerDiaConsulta.getInstance();
		boolean existe = hc.existe(nombreDC);
		if (!existe) {
			DiaConsulta dc = new DiaConsulta(nombreDC, descripcion, dia, horaInicio, c, e);
			c.add(dc);
			e.add(dc);
			return true;
		}
		return false;
	}

	
		
		
		// HandlerDiaConsulta hdc = HandlerDiaConsulta.getInstance();
		//Clinica c = hc.buscarClinica(nombreClinica);
		//c.altaDiaConsulta(nombreDC, nombreClinica, descripcion, dia, horaInicio, especialidad);//
	}


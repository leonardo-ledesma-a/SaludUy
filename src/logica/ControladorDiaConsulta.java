package logica;

import java.time.LocalTime;

import java.time.LocalDate;
import java.util.List;

import excepciones.ConsultaRepetidaException;
import excepciones.DiaConsultaRepetidoException;
import excepciones.FechaNoCoincideException;
import excepciones.MedicoNoTieneEspecialidadException;
import datatypes.DiaSemana;
import datatypes.DTConsulta;
import datatypes.DTDiaConsulta;
import datatypes.DTDiaConsultaDetallado;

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
		if (dc != null) {
		return (dc.getDTConsultas());
		}
		return null;
	}
	
	@Override
	public List<DTConsulta> listarTodasConsultasAceptada() {
		HandlerDiaConsulta hdc = HandlerDiaConsulta.getInstance();
		return (hdc.getDTTodasConsultasAceptadas());
	}
	
	@Override
	public DTDiaConsultaDetallado getDTDiaConsultaDetalladoNombre(String nombreDia) {
		HandlerDiaConsulta hdc = HandlerDiaConsulta.getInstance();
		DiaConsulta dc = hdc.getDiaConsulta(nombreDia);
		if (dc != null) {
			DTDiaConsultaDetallado dtdc = dc.getDTDiaConsultaDetallado();
			return dtdc;
		}
		return null;
	}
	
	@Override
	public DTDiaConsultaDetallado getDTDiaConsultaDetalladoAceptadas(String nombreDia) {
		HandlerDiaConsulta hdc = HandlerDiaConsulta.getInstance();
		DiaConsulta dc = hdc.getDiaConsulta(nombreDia);
		if (dc != null) {
			DTDiaConsultaDetallado dtdc = dc.getDTDiaConsultaDetalladoConsultasAceptadas();
			return dtdc;
		}
		return null;
	}
	
	@Override
	public List<DTConsulta> listarConsultasDiaConsultaIngresadas(String nombreDiaConsulta){
		HandlerDiaConsulta dtc = HandlerDiaConsulta.getInstance();
		DiaConsulta dc = dtc.getDiaConsulta(nombreDiaConsulta);
		if (dc != null) {
		return (dc.getDTConsultasIngresadas());
	}
	return null;
	}
	
	@Override
	public List<DTConsulta> listarConsultasDiaConsultaAceptadas(String nombreDiaConsulta){
		HandlerDiaConsulta dtc = HandlerDiaConsulta.getInstance();
		DiaConsulta dc = dtc.getDiaConsulta(nombreDiaConsulta);
		if (dc != null) {
		return (dc.getDTConsultasAceptadas());
	}
	return null;
	}
	
	@Override
	public List<DTConsulta> listarConsultasDiaConsultaAceptadasConCupo(String nombreDiaConsulta){
		HandlerDiaConsulta dtc = HandlerDiaConsulta.getInstance();
		DiaConsulta dc = dtc.getDiaConsulta(nombreDiaConsulta);
		if (dc != null) {
		return (dc.getDTConsultasAceptadasConCupo());
	}
	return null;
	}
	
	/*@Override
	public int seleccionarPacienteConsulta(String nicknameP,String nombreC,String nombreDC) {
		HandlerDiaConsulta hdc = HandlerDiaConsulta.getInstance();
		DiaConsulta dc = hdc.getDiaConsulta(nombreDC);
		return (dc.disponibleReserva(nicknameP, nombreC));
	}*/
	
	
	@Override
	public void altaConsulta(String nombre, LocalDate fecha, int numSala, int nroDisp, String nickMedico, String nomDiaConsulta, String imagen) 
								throws FechaNoCoincideException, MedicoNoTieneEspecialidadException, ConsultaRepetidaException {
		
		HandlerDiaConsulta hd= HandlerDiaConsulta.getInstance();
		if (hd.existeNombreConsulta(nombre)) {throw new ConsultaRepetidaException();}
		
		DiaConsulta diaConsulta = hd.getDiaConsulta(nomDiaConsulta);
		HandlerUsuario hu = HandlerUsuario.getInstance();
		Medico medico = (Medico) hu.obtenerUsuario(nickMedico);
		Especialidad especialidadDC = diaConsulta.getEspecialidad();
		if (!medico.tieneEspecialidad(especialidadDC)){ throw new MedicoNoTieneEspecialidadException(especialidadDC.getNombre());}
		
		DiaSemana dia = diaConsulta.getDia();
		if (dia.ordinal() != fecha.getDayOfWeek().ordinal()){ throw new FechaNoCoincideException(dia);}

		
		float costoConsulta = diaConsulta.getCosto() * (1 + (medico.getCostoAdicional()/100)) ;
		Consulta c = diaConsulta.crearConsulta(nombre, fecha, numSala, nroDisp, costoConsulta, medico, imagen);
		c.agregarConjuntoConsultas();
	}

	@Override
	public void altaDiaConsulta(String nombreDC, String descripcion, DiaSemana dia, LocalTime horaInicio, String clinica, String especialidad, String imagen) 
									throws DiaConsultaRepetidoException {
		
		HandlerDiaConsulta hdc = HandlerDiaConsulta.getInstance();
		
		if (hdc.existe(nombreDC)) {
			throw new DiaConsultaRepetidoException();
		}
		
		HandlerClinica hc = HandlerClinica.getInstance();
		Clinica objClinica = hc.getClinica(clinica);
		
		HandlerEspecialidades he = HandlerEspecialidades.getInstance();
		Especialidad objEspecialidad = he.find(especialidad);
		
		DiaConsulta diaConsulta = new DiaConsulta(nombreDC, descripcion, dia, horaInicio, objClinica, objEspecialidad, imagen);
		objClinica.add(diaConsulta);
		objEspecialidad.add(diaConsulta);
		hdc.add(diaConsulta);
		
	}

	@Override
	public DTConsulta seleccionarConsultaMedico(String nombreDiaConsulta, String nombreConsulta) {
		HandlerDiaConsulta hdc = HandlerDiaConsulta.getInstance();
		DiaConsulta dc = hdc.getDiaConsulta(nombreDiaConsulta);
		DTConsulta dtcm = dc.seleccionarConsulta(nombreConsulta);
		return dtcm;
	}
	
	@Override
	public DTConsulta seleccionarConsulta(String nombreConsulta) {
		HandlerDiaConsulta hdc = HandlerDiaConsulta.getInstance();
		return hdc.seleccionarConsulta(nombreConsulta);
	}
	
	@Override
	public 	void aceptarConsulta(String nombreConsulta, String nombreDia) {
		HandlerDiaConsulta hdc = HandlerDiaConsulta.getInstance();
		DiaConsulta DC= hdc.getDiaConsulta(nombreDia);
		DC.aceptarConsulta(nombreConsulta);
	}
	
	@Override
	public void rechazarConsulta(String nombreConsulta, String nombreDia) {
		HandlerDiaConsulta hdc = HandlerDiaConsulta.getInstance();
		DiaConsulta DC= hdc.getDiaConsulta(nombreDia);
		DC.rechazarConsulta(nombreConsulta);
	}

	}


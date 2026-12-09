package logica;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import excepciones.EspecialidadRepetidaException;
import excepciones.UsuarioNoExisteException;

class CargaDatosTest {

	@BeforeEach
		void setUp() {
			HandlerUsuario.getInstance().limpiarInstancia();
			HandlerDiaConsulta.getInstance().limpiarInstancia();
			HandlerClinica.getInstance().limpiarInstancia();
			HandlerEspecialidades.getInstance().limpiarInstancia();
			CargaDatos.reiniciar();
		}
	
	@Test
	void cargaDatosTest() throws UsuarioNoExisteException {
		CargaDatos.cargar();
		IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
		IControladorEspecialidad ICE = Fabrica.getInstance().getIControladorEspecialidad();
		IControladorDiaConsulta ICD = Fabrica.getInstance().getIControladorDiaConsulta();
		
		assertEquals(10, ICE.getNombreEspecialidades().length);
		
		assertEquals(8, ICU.listarMedicos().size());
		assertEquals(8, ICU.listarPacientes().size());
		
		assertEquals(10, ICD.listarDiasConsultas().size());
		assertEquals(3, ICD.listarConsultasDiaConsulta("Cardiología - Lunes").size());
		assertEquals(2, ICD.listarConsultasDiaConsulta("Pediatría - Martes").size());
		assertEquals(2, ICD.listarConsultasDiaConsulta("Medicina General Central - Miércoles").size());
		assertEquals(2, ICD.listarConsultasDiaConsulta("Cardiología - Jueves").size());
		
		assertEquals(3, ICU.listarReservas("lgomez").size());
		assertEquals(3, ICU.listarReservas("mar.fernandez").size());
		assertEquals(2, ICU.listarReservas("s.lopez").size());
		
	}
	
	@Test 
		void cargaDatosTestDosVeces() {
			CargaDatos.cargar();
			CargaDatos.cargar();
			
			IControladorEspecialidad ICE = Fabrica.getInstance().getIControladorEspecialidad();
			IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
			
			assertEquals(10, ICE.getNombreEspecialidades().length);
			
			assertEquals(8, ICU.listarMedicos().size());
	}
	
	@Test
	void estanCargadosReflejaElEstado() {
	    assertFalse(CargaDatos.estanCargados());

	    CargaDatos.cargar();
	    assertTrue(CargaDatos.estanCargados());

	    CargaDatos.reiniciar();
	    assertFalse(CargaDatos.estanCargados());
	}
	
	@Test
	void cargarFallaSiYaExisteUnDato() throws Exception {
	    IControladorEspecialidad ICE = Fabrica.getInstance().getIControladorEspecialidad();
	    ICE.crearEspecialidad("Cardiología", 20);

	    RuntimeException exception = assertThrows(RuntimeException.class, () -> CargaDatos.cargar());

	    assertTrue(exception.getMessage().startsWith("No se pudieron cargar los datos de prueba"));
	    assertTrue(exception.getCause() instanceof EspecialidadRepetidaException);

	    assertFalse(CargaDatos.estanCargados());
	}
	@Test
	void consultaAsistidaPermiteListarYSolicitarMedicamento() throws Exception {
	    CargaDatos.cargar();

	    Medico medica = (Medico) HandlerUsuario.getInstance().obtenerMedico("ana.perez");
	    Consulta consulta = medica.obtenerConsulta("Cardiología 240826");


	    Reserva reserva = crearReservaParaTest();reserva.ingresarDetalles(true, "Control", "Sin hallazgos");

	    int cantidadAnterior = reserva.getDTMedicamentos().size();
	    Medicamento medicamento = reserva.getDetalleConsulta()
	            .recetarMedicamento("Medicamento de prueba", "Una unidad al día");

	    assertEquals(cantidadAnterior + 1, reserva.getDTMedicamentos().size());
	    assertTrue(reserva.solicitarMedicamento(
	            "Av. Italia 1000", LocalDate.now().plusDays(1), medicamento.getId(), 0));
	}

	@Test
	void reservaSinDetalleONoAsistida() throws Exception {
		Reserva reserva = crearReservaParaTest();
		Consulta consulta = reserva.getConsulta();
		Paciente paciente = reserva.getPaciente();
		LocalDate fecha = LocalDate.of(2026, 8, 20);
	    reserva.setFecha(fecha);
	    reserva.setNroPaciente(2);
	    reserva.setCosto(0);
	    reserva.setUsaBeneficio(true);
	    reserva.setPaciente(paciente);
	    reserva.setConsulta(consulta);

	    assertEquals(fecha, reserva.getFecha());
	    assertEquals(2, reserva.getNroPaciente());
	    assertEquals(0f, reserva.getCosto(), 0.01f);
	    assertTrue(reserva.isUsaBeneficio());
	    assertSame(consulta, reserva.getConsulta());

	    assertNull(reserva.getConsultaAsistida());
	    assertNull(reserva.getDTMedicamentos());
	    assertFalse(reserva.solicitarMedicamento(
	            "Av. Italia 1000", LocalDate.now().plusDays(1), 1, 0));

	    reserva.setDetalle(new DetalleConsulta(false, null, null, reserva));
	    assertNull(reserva.getConsultaAsistida());
	}
	@Test
	void devuelveLosDatosDeLaConsulta() {
	    Consulta consulta = crearReservaParaTest().getConsulta();

	    assertEquals(LocalDate.of(2026, 8, 24), consulta.getFecha());
	    assertEquals(101, consulta.getNumSala());
	    assertEquals(3, consulta.getNroDisp());
	    assertEquals(1200f, consulta.getCosto(), 0.01f);
	    assertEquals("medico.test", consulta.getMedico().getNickname());
	}
	@Test
	void devuelveElDetalleDeConsultaConSuMedicamento() throws Exception {
	    Reserva reserva = crearReservaParaTest();
	    reserva.ingresarDetalles(true, "Control", "Sin hallazgos");

	    DetalleConsulta detalle = reserva.getDetalleConsulta();
	    Medicamento medicamento = detalle.recetarMedicamento(
	            "Medicamento de prueba", "Una unidad al día");

	    assertEquals("Control", detalle.getMotivo());
	    assertEquals("Sin hallazgos", detalle.getDiagnostico());
	    assertSame(reserva, detalle.getReserva());
	    assertEquals(java.util.List.of(medicamento), detalle.getMedicamentos());
	    assertNotNull(detalle.getDTDetalleConsulta());
	}
	private Reserva crearReservaParaTest() {
	    LocalDate fechaConsulta = LocalDate.of(2026, 8, 24);
	    Especialidad especialidad = new Especialidad("Cardiología", 20);
	    Clinica clinica = new Clinica("Clínica de prueba", "", "Av. Italia 1000",
	            350, 1000);
	    DiaConsulta dia = new DiaConsulta("Cardiología - Lunes", "",
	            datatypes.DiaSemana.Lunes, java.time.LocalTime.of(10, 0),
	            clinica, especialidad, null);

	    Medico medico = new Medico("medico.test", "Ana", "Pérez",
	            "medico@example.com", "REGTEST", datatypes.Mes.values()[0],
	            0, null, java.util.List.of(especialidad), "prueba123", null);

	    Paciente paciente = new Paciente("paciente.test", "Mario", "Fernández",
	            "paciente@example.com", LocalDate.of(1990, 1, 1),
	            LocalDate.of(2024, 1, 1), "32145678", "", "prueba123", null);

	    Consulta consulta = dia.crearConsulta("Consulta de prueba", fechaConsulta,
	            101, 3, 1200, medico, null);
	    Reserva reserva = new Reserva(fechaConsulta.minusDays(1), 1, 1200, false, paciente);
	    reserva.setConsulta(consulta);
	    return reserva;
	}
}

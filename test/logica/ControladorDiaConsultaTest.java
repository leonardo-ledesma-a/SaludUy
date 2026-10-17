package logica;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Arrays;
import java.util.List;

import datatypes.DTDiaConsulta;
import datatypes.DTConsulta;
import datatypes.DiaSemana;
import datatypes.Mes;
import datatypes.EstadoConsulta;
import excepciones.DiaConsultaRepetidoException;
import excepciones.ConsultaRepetidaException;
import excepciones.MedicoNoTieneEspecialidadException;
import excepciones.FechaNoCoincideException;

class ControladorDiaConsultaTest {

	@BeforeEach
	void setUp() {
		HandlerUsuario.getInstance().limpiarInstancia();
		HandlerDiaConsulta.getInstance().limpiarInstancia();
		HandlerClinica.getInstance().limpiarInstancia();
		HandlerEspecialidades.getInstance().limpiarInstancia();
	}

	//ALTA DIA CONSULTA
	@Test
	void testAltaDiaConsulta() throws Exception {
		IControladorEspecialidad ICE = Fabrica.getInstance().getIControladorEspecialidad();
		ICE.crearEspecialidad("Cardiología", 20);

		IControladorClinica ICC = Fabrica.getInstance().getIControladorClinica();
		ICC.altaClinica("Hospital Británico", "Hospital general privado", "Av. Italia 2420", 350, 1200, "https://www.hospitalbritanico.org.uy/", null);

		IControladorDiaConsulta ICD = Fabrica.getInstance().getIControladorDiaConsulta();
		ICD.altaDiaConsulta("Cardiología - Lunes", "Atención cardiológica semanal", DiaSemana.Lunes, LocalTime.parse("09:00"), "Hospital Británico", "Cardiología", null);

		List<DTDiaConsulta> lista = ICD.listarDiasConsultas();
		assertNotNull(lista);
		assertEquals(1, lista.size());
		assertEquals("Cardiología - Lunes", lista.get(0).getNombre());
	}

	@Test
	void testAltaDiaConsultaNombreRepetido() throws Exception {
		IControladorEspecialidad ICE = Fabrica.getInstance().getIControladorEspecialidad();
		ICE.crearEspecialidad("Cardiología", 20);

		IControladorClinica ICC = Fabrica.getInstance().getIControladorClinica();
		ICC.altaClinica("Hospital Británico", "Hospital general privado", "Av. Italia 2420", 350, 1200, "https://www.hospitalbritanico.org.uy/", null);

		IControladorDiaConsulta ICD = Fabrica.getInstance().getIControladorDiaConsulta();
		ICD.altaDiaConsulta("Cardiología - Lunes", "Atención cardiológica semanal", DiaSemana.Lunes, LocalTime.parse("09:00"), "Hospital Británico", "Cardiología", null);

		assertThrows(DiaConsultaRepetidoException.class, () -> {
			ICD.altaDiaConsulta("Cardiología - Lunes", "Otra descripción", DiaSemana.Martes, LocalTime.parse("10:00"), "Hospital Británico", "Cardiología", null);
		});
	}

	//ALTA CONSULTA
	@Test
	void testAltaConsulta() throws Exception {
		IControladorEspecialidad ICE = Fabrica.getInstance().getIControladorEspecialidad();
		ICE.crearEspecialidad("Cardiología", 20);

		IControladorClinica ICC = Fabrica.getInstance().getIControladorClinica();
		ICC.altaClinica("Hospital Británico", "Hospital general privado", "Av. Italia 2420", 350, 1200, "https://www.hospitalbritanico.org.uy/", null);

		IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
		ICU.altaMedico("ana.perez", "Ana", "Pérez", "ana.perez@tuclinica.com", "REG1001", Mes.Enero, 15f, "https://www.hospitalbritanico.org.uy/", Arrays.asList("Cardiología"),"1234","1234");

		IControladorDiaConsulta ICD = Fabrica.getInstance().getIControladorDiaConsulta();
		ICD.altaDiaConsulta("Cardiología - Lunes", "Atención cardiológica semanal", DiaSemana.Lunes, LocalTime.parse("09:00"), "Hospital Británico", "Cardiología", null);

		ICD.altaConsulta("Cardiología 240826", LocalDate.of(2026, 8, 24), 101, 3, "ana.perez", "Cardiología - Lunes", null);

		List<DTConsulta> lista = ICD.listarConsultasDiaConsulta("Cardiología - Lunes");
		assertNotNull(lista);
		assertEquals(1, lista.size());
		assertEquals("Cardiología 240826", lista.get(0).getNombre());
	}

	@Test
	void testAltaConsultaNombreRepetido() throws Exception {
		IControladorEspecialidad ICE = Fabrica.getInstance().getIControladorEspecialidad();
		ICE.crearEspecialidad("Cardiología", 20);

		IControladorClinica ICC = Fabrica.getInstance().getIControladorClinica();
		ICC.altaClinica("Hospital Británico", "Hospital general privado", "Av. Italia 2420", 350, 1200, "https://www.hospitalbritanico.org.uy/", null);

		IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
		ICU.altaMedico("ana.perez", "Ana", "Pérez", "ana.perez@tuclinica.com", "REG1001", Mes.Enero, 15f, "https://www.hospitalbritanico.org.uy/", Arrays.asList("Cardiología"),"1234","1234");

		IControladorDiaConsulta ICD = Fabrica.getInstance().getIControladorDiaConsulta();
		ICD.altaDiaConsulta("Cardiología - Lunes", "Atención cardiológica semanal", DiaSemana.Lunes, LocalTime.parse("09:00"), "Hospital Británico", "Cardiología", null);
		ICD.altaConsulta("Cardiología 240826", LocalDate.of(2026, 8, 24), 101, 3, "ana.perez", "Cardiología - Lunes", null);

		assertThrows(ConsultaRepetidaException.class, () -> {
			ICD.altaConsulta("Cardiología 240826", LocalDate.of(2026, 9, 14), 101, 3, "ana.perez", "Cardiología - Lunes", null);
		});
	}

	@Test
	void testAltaConsultaMedicoNoTieneEspecialidad() throws Exception {
		IControladorEspecialidad ICE = Fabrica.getInstance().getIControladorEspecialidad();
		ICE.crearEspecialidad("Cardiología", 20);
		ICE.crearEspecialidad("Pediatría", 10);

		IControladorClinica ICC = Fabrica.getInstance().getIControladorClinica();
		ICC.altaClinica("Hospital Británico", "Hospital general privado", "Av. Italia 2420", 350, 1200, "https://www.hospitalbritanico.org.uy/", null);

		IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
		ICU.altaMedico("bsilva", "Bruno", "Silva", "bruno.silva@hospital.com", "REG1002", Mes.Julio, 5f, "", Arrays.asList("Pediatría"),"1234","1234");

		IControladorDiaConsulta ICD = Fabrica.getInstance().getIControladorDiaConsulta();
		ICD.altaDiaConsulta("Cardiología - Lunes", "Atención cardiológica semanal", DiaSemana.Lunes, LocalTime.parse("09:00"), "Hospital Británico", "Cardiología", null);

		assertThrows(MedicoNoTieneEspecialidadException.class, () -> {
			ICD.altaConsulta("Cardiología 240826", LocalDate.of(2026, 8, 24), 101, 3, "bsilva", "Cardiología - Lunes", null);
		});
	}

	@Test
	void testAltaConsultaFechaNoCoincide() throws Exception {
		IControladorEspecialidad ICE = Fabrica.getInstance().getIControladorEspecialidad();
		ICE.crearEspecialidad("Cardiología", 20);

		IControladorClinica ICC = Fabrica.getInstance().getIControladorClinica();
		ICC.altaClinica("Hospital Británico", "Hospital general privado", "Av. Italia 2420", 350, 1200, "https://www.hospitalbritanico.org.uy/", null);

		IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
		ICU.altaMedico("ana.perez", "Ana", "Pérez", "ana.perez@tuclinica.com", "REG1001", Mes.Enero, 15f, "https://www.hospitalbritanico.org.uy/", Arrays.asList("Cardiología"),"1234","1234");

		IControladorDiaConsulta ICD = Fabrica.getInstance().getIControladorDiaConsulta();
		//Día de consulta es Lunes
		ICD.altaDiaConsulta("Cardiología - Lunes", "Atención cardiológica semanal", DiaSemana.Lunes, LocalTime.parse("09:00"), "Hospital Británico", "Cardiología", null);

		assertThrows(FechaNoCoincideException.class, () -> {
			//25/08/2026 es un martes, no coincide con el día de consulta (Lunes)
			ICD.altaConsulta("Cardiología 250826", LocalDate.of(2026, 8, 25), 101, 3, "ana.perez", "Cardiología - Lunes", null);
		});
	}

	//LISTAR DIAS CONSULTA
	@Test
	void testListarDiasConsultas() throws Exception {
		IControladorEspecialidad ICE = Fabrica.getInstance().getIControladorEspecialidad();
		ICE.crearEspecialidad("Cardiología", 20);
		ICE.crearEspecialidad("Pediatría", 10);

		IControladorClinica ICC = Fabrica.getInstance().getIControladorClinica();
		ICC.altaClinica("Hospital Británico", "Hospital general privado", "Av. Italia 2420", 350, 1200, "https://www.hospitalbritanico.org.uy/", null);
		ICC.altaClinica("CASMU", "Institución de asistencia médica", "Av. 8 de Octubre 3310", 200, 950, "https://www.casmu.com.uy/", null);

		IControladorDiaConsulta ICD = Fabrica.getInstance().getIControladorDiaConsulta();
		ICD.altaDiaConsulta("Cardiología - Lunes", "Atención cardiológica semanal", DiaSemana.Lunes, LocalTime.parse("09:00"), "Hospital Británico", "Cardiología", null);
		ICD.altaDiaConsulta("Pediatría - Martes", "Atención pediátrica semanal", DiaSemana.Martes, LocalTime.parse("14:00"), "CASMU", "Pediatría", null);

		List<DTDiaConsulta> lista = ICD.listarDiasConsultas();
		assertNotNull(lista);
		assertEquals(2, lista.size());
	}

	@Test
	void testListarDiasConsultasVacio() {
		IControladorDiaConsulta ICD = Fabrica.getInstance().getIControladorDiaConsulta();
		List<DTDiaConsulta> lista = ICD.listarDiasConsultas();
		assertNotNull(lista);
		assertTrue(lista.isEmpty());
	}

	//LISTAR CONSULTAS DE UN DIA
	@Test
	void testListarConsultasDiaConsulta() throws Exception {
		IControladorEspecialidad ICE = Fabrica.getInstance().getIControladorEspecialidad();
		ICE.crearEspecialidad("Cardiología", 20);

		IControladorClinica ICC = Fabrica.getInstance().getIControladorClinica();
		ICC.altaClinica("Hospital Británico", "Hospital general privado", "Av. Italia 2420", 350, 1200, "https://www.hospitalbritanico.org.uy/", null);

		IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
		ICU.altaMedico("ana.perez", "Ana", "Pérez", "ana.perez@tuclinica.com", "REG1001", Mes.Enero, 15f, "https://www.hospitalbritanico.org.uy/", Arrays.asList("Cardiología"),"1234","1234");

		IControladorDiaConsulta ICD = Fabrica.getInstance().getIControladorDiaConsulta();
		ICD.altaDiaConsulta("Cardiología - Lunes", "Atención cardiológica semanal", DiaSemana.Lunes, LocalTime.parse("09:00"), "Hospital Británico", "Cardiología", null);
		ICD.altaConsulta("Cardiología 240826", LocalDate.of(2026, 8, 24), 101, 3, "ana.perez", "Cardiología - Lunes", null);
		ICD.altaConsulta("Cardiología 140926", LocalDate.of(2026, 9, 14), 101, 3, "ana.perez", "Cardiología - Lunes", null);

		List<DTConsulta> lista = ICD.listarConsultasDiaConsulta("Cardiología - Lunes");
		assertNotNull(lista);
		assertEquals(2, lista.size());
	}

	@Test
	void testListarConsultasDiaConsultaVacio() throws Exception {
		IControladorEspecialidad ICE = Fabrica.getInstance().getIControladorEspecialidad();
		ICE.crearEspecialidad("Cardiología", 20);

		IControladorClinica ICC = Fabrica.getInstance().getIControladorClinica();
		ICC.altaClinica("Hospital Británico", "Hospital general privado", "Av. Italia 2420", 350, 1200, "https://www.hospitalbritanico.org.uy/", null);

		IControladorDiaConsulta ICD = Fabrica.getInstance().getIControladorDiaConsulta();

		List<DTConsulta> lista = ICD.listarConsultasDiaConsulta("Cardiología - Lunes");
		assertNull(lista);
	}

	//SELECCIONAR CONSULTA MEDICO
	@Test
	void testSeleccionarConsultaMedico() throws Exception {
		IControladorEspecialidad ICE = Fabrica.getInstance().getIControladorEspecialidad();
		ICE.crearEspecialidad("Cardiología", 20);

		IControladorClinica ICC = Fabrica.getInstance().getIControladorClinica();
		ICC.altaClinica("Hospital Británico", "Hospital general privado", "Av. Italia 2420", 350, 1200, "https://www.hospitalbritanico.org.uy/", null);

		IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
		ICU.altaMedico("ana.perez", "Ana", "Pérez", "ana.perez@tuclinica.com", "REG1001", Mes.Enero, 15f, "https://www.hospitalbritanico.org.uy/", Arrays.asList("Cardiología"),"1234","1234");

		IControladorDiaConsulta ICD = Fabrica.getInstance().getIControladorDiaConsulta();
		ICD.altaDiaConsulta("Cardiología - Lunes", "Atención cardiológica semanal", DiaSemana.Lunes, LocalTime.parse("09:00"), "Hospital Británico", "Cardiología", null);
		ICD.altaConsulta("Cardiología 240826", LocalDate.of(2026, 8, 24), 101, 3, "ana.perez", "Cardiología - Lunes", null);

		DTConsulta dtc = ICD.seleccionarConsultaMedico("Cardiología - Lunes", "Cardiología 240826");
		assertNotNull(dtc);
		assertEquals("Cardiología 240826", dtc.getNombre());
		assertEquals("Ana", dtc.getNombreMedico());
	}

	@Test
	void testSeleccionarConsultaMedicoInexistente() throws Exception {
		IControladorEspecialidad ICE = Fabrica.getInstance().getIControladorEspecialidad();
		ICE.crearEspecialidad("Cardiología", 20);

		IControladorClinica ICC = Fabrica.getInstance().getIControladorClinica();
		ICC.altaClinica("Hospital Británico", "Hospital general privado", "Av. Italia 2420", 350, 1200, "https://www.hospitalbritanico.org.uy/", null);

		IControladorDiaConsulta ICD = Fabrica.getInstance().getIControladorDiaConsulta();
		ICD.altaDiaConsulta("Cardiología - Lunes", "Atención cardiológica semanal", DiaSemana.Lunes, LocalTime.parse("09:00"), "Hospital Británico", "Cardiología", null);

		DTConsulta dtc = ICD.seleccionarConsultaMedico("Cardiología - Lunes", "No Existe");
		assertNull(dtc);
	}
	
	//Tests tarea2 estacion de trabajo:
	@Test
	void testConsultaIniciadaComoIngresada()throws Exception {
		IControladorEspecialidad ICE = Fabrica.getInstance().getIControladorEspecialidad();
		ICE.crearEspecialidad("Cardiología", 20);

		IControladorClinica ICC = Fabrica.getInstance().getIControladorClinica();
		ICC.altaClinica("Hospital Británico", "Hospital general privado", "Av. Italia 2420", 350, 1200, "https://www.hospitalbritanico.org.uy/", null);

		IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
		ICU.altaMedico("ana.perez", "Ana", "Pérez", "ana.perez@tuclinica.com", "REG1001", Mes.Enero, 15f, "https://www.hospitalbritanico.org.uy/", Arrays.asList("Cardiología"),"1234","1234");

		IControladorDiaConsulta ICD = Fabrica.getInstance().getIControladorDiaConsulta();
		ICD.altaDiaConsulta("Cardiología - Lunes", "Atención cardiológica semanal", DiaSemana.Lunes, LocalTime.parse("09:00"), "Hospital Británico", "Cardiología", null);
		ICD.altaConsulta("Cardiología 240826", LocalDate.of(2026, 8, 24), 101, 3, "ana.perez", "Cardiología - Lunes", null);
		DTConsulta consulta= ICD.seleccionarConsultaMedico("Cardiología - Lunes", "Cardiología 240826");
		assertEquals(consulta.getEstadoActual(),EstadoConsulta.Ingresada);
		
	}
	@Test
	void testAceptarConsulta()throws Exception{
		IControladorEspecialidad ICE = Fabrica.getInstance().getIControladorEspecialidad();
		ICE.crearEspecialidad("Cardiología", 20);

		IControladorClinica ICC = Fabrica.getInstance().getIControladorClinica();
		ICC.altaClinica("Hospital Británico", "Hospital general privado", "Av. Italia 2420", 350, 1200, "https://www.hospitalbritanico.org.uy/", null);

		IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
		ICU.altaMedico("ana.perez", "Ana", "Pérez", "ana.perez@tuclinica.com", "REG1001", Mes.Enero, 15f, "https://www.hospitalbritanico.org.uy/", Arrays.asList("Cardiología"),"1234","1234");

		IControladorDiaConsulta ICD = Fabrica.getInstance().getIControladorDiaConsulta();
		ICD.altaDiaConsulta("Cardiología - Lunes", "Atención cardiológica semanal", DiaSemana.Lunes, LocalTime.parse("09:00"), "Hospital Británico", "Cardiología", null);
		ICD.altaConsulta("Cardiología 240826", LocalDate.of(2026, 8, 24), 101, 3, "ana.perez", "Cardiología - Lunes", null);
		DTConsulta consulta= ICD.seleccionarConsultaMedico("Cardiología - Lunes", "Cardiología 240826");
		ICD.aceptarConsulta(consulta.getNombre(), "Cardiología - Lunes");
		assertEquals(EstadoConsulta.Aceptada,consulta.getEstadoActual());
	}
	@Test
	void testRechazarConsulta()throws Exception{
		IControladorEspecialidad ICE = Fabrica.getInstance().getIControladorEspecialidad();
		ICE.crearEspecialidad("Cardiología", 20);

		IControladorClinica ICC = Fabrica.getInstance().getIControladorClinica();
		ICC.altaClinica("Hospital Británico", "Hospital general privado", "Av. Italia 2420", 350, 1200, "https://www.hospitalbritanico.org.uy/", null);

		IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
		ICU.altaMedico("ana.perez", "Ana", "Pérez", "ana.perez@tuclinica.com", "REG1001", Mes.Enero, 15f, "https://www.hospitalbritanico.org.uy/", Arrays.asList("Cardiología"),"1234","1234");

		IControladorDiaConsulta ICD = Fabrica.getInstance().getIControladorDiaConsulta();
		ICD.altaDiaConsulta("Cardiología - Lunes", "Atención cardiológica semanal", DiaSemana.Lunes, LocalTime.parse("09:00"), "Hospital Británico", "Cardiología", null);
		ICD.altaConsulta("Cardiología 240826", LocalDate.of(2026, 8, 24), 101, 3, "ana.perez", "Cardiología - Lunes", null);
		DTConsulta consulta= ICD.seleccionarConsultaMedico("Cardiología - Lunes", "Cardiología 240826");
		ICD.rechazarConsulta(consulta.getNombre(), "Cardiología - Lunes");
		assertEquals(EstadoConsulta.Rechazada,consulta.getEstadoActual());
	}
	@Test
	void consultasListadasSoloIngresadas()throws Exception{
		IControladorEspecialidad ICE = Fabrica.getInstance().getIControladorEspecialidad();
		ICE.crearEspecialidad("Cardiología", 20);

		IControladorClinica ICC = Fabrica.getInstance().getIControladorClinica();
		ICC.altaClinica("Hospital Británico", "Hospital general privado", "Av. Italia 2420", 350, 1200, "https://www.hospitalbritanico.org.uy/", null);

		IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
		ICU.altaMedico("ana.perez", "Ana", "Pérez", "ana.perez@tuclinica.com", "REG1001", Mes.Enero, 15f, "https://www.hospitalbritanico.org.uy/", Arrays.asList("Cardiología"),"1234","1234");

		IControladorDiaConsulta ICD = Fabrica.getInstance().getIControladorDiaConsulta();
		ICD.altaDiaConsulta("Cardiología - Lunes", "Atención cardiológica semanal", DiaSemana.Lunes, LocalTime.parse("09:00"), "Hospital Británico", "Cardiología", null);
		ICD.altaConsulta("Cardiología 240826", LocalDate.of(2026, 8, 24), 101, 3, "ana.perez", "Cardiología - Lunes", null);
		ICD.altaConsulta("Cardiología 140926", LocalDate.of(2026, 9, 14), 101, 3, "ana.perez", "Cardiología - Lunes", null);
		ICD.altaConsulta("Cardiología 140925", LocalDate.of(2026, 9, 14), 101, 3, "ana.perez", "Cardiología - Lunes", null);
		ICD.altaConsulta("Cardiología 140924", LocalDate.of(2026, 9, 14), 101, 3, "ana.perez", "Cardiología - Lunes", null);
		ICD.aceptarConsulta("Cardiología 240826", "Cardiología - Lunes");
		ICD.aceptarConsulta("Cardiología 140926", "Cardiología - Lunes");
		List<DTConsulta> consultasIngresadas = ICD.listarConsultasDiaConsultaIngresadas("Cardiología - Lunes");
		assertEquals(2, consultasIngresadas.size());
		for(DTConsulta c : consultasIngresadas) {
			assertEquals(EstadoConsulta.Ingresada,c.getEstadoActual());
		}
	}
	@Test
	void consultasListadasSoloAceptadas()throws Exception{
		IControladorEspecialidad ICE = Fabrica.getInstance().getIControladorEspecialidad();
		ICE.crearEspecialidad("Cardiología", 20);

		IControladorClinica ICC = Fabrica.getInstance().getIControladorClinica();
		ICC.altaClinica("Hospital Británico", "Hospital general privado", "Av. Italia 2420", 350, 1200, "https://www.hospitalbritanico.org.uy/", null);

		IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
		ICU.altaMedico("ana.perez", "Ana", "Pérez", "ana.perez@tuclinica.com", "REG1001", Mes.Enero, 15f, "https://www.hospitalbritanico.org.uy/", Arrays.asList("Cardiología"),"1234","1234");

		IControladorDiaConsulta ICD = Fabrica.getInstance().getIControladorDiaConsulta();
		ICD.altaDiaConsulta("Cardiología - Lunes", "Atención cardiológica semanal", DiaSemana.Lunes, LocalTime.parse("09:00"), "Hospital Británico", "Cardiología", null);
		ICD.altaConsulta("Cardiología 240826", LocalDate.of(2026, 8, 24), 101, 3, "ana.perez", "Cardiología - Lunes", null);
		ICD.altaConsulta("Cardiología 140926", LocalDate.of(2026, 9, 14), 101, 3, "ana.perez", "Cardiología - Lunes", null);
		ICD.altaConsulta("Cardiología 140925", LocalDate.of(2026, 9, 14), 101, 3, "ana.perez", "Cardiología - Lunes", null);
		ICD.altaConsulta("Cardiología 140924", LocalDate.of(2026, 9, 14), 101, 3, "ana.perez", "Cardiología - Lunes", null);
		ICD.aceptarConsulta("Cardiología 240826", "Cardiología - Lunes");
		ICD.aceptarConsulta("Cardiología 140926", "Cardiología - Lunes");
		List<DTConsulta> consultasAceptadas = ICD.listarConsultasDiaConsultaAceptadas("Cardiología - Lunes");
		assertEquals(2, consultasAceptadas.size());
		for(DTConsulta c : consultasAceptadas) {
			assertEquals(EstadoConsulta.Aceptada,c.getEstadoActual());
		}
	}
	@Test
	void testListarConsultasIngresadasDiaInexistente() {
		IControladorDiaConsulta ICD =Fabrica.getInstance().getIControladorDiaConsulta();
		List<DTConsulta> lista =ICD.listarConsultasDiaConsultaIngresadas("DiaQueNoExiste");
		assertNull(lista);
	}
	@Test
	void testListarConsultasAceptadasDiaInexistente() {
		IControladorDiaConsulta ICD =Fabrica.getInstance().getIControladorDiaConsulta();
		List<DTConsulta> lista =ICD.listarConsultasDiaConsultaAceptadas("DiaQueNoExiste");
		assertNull(lista);
	}
}

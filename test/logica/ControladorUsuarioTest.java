package logica;

import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import datatypes.*;
import excepciones.*;


class ControladorUsuarioTest {
	
	@BeforeEach
	void setUp() {
		Fabrica.getInstance().limpiarInstancia();
		HandlerUsuario.getInstance().limpiarInstancia();
		HandlerDiaConsulta.getInstance().limpiarInstancia();
		HandlerClinica.getInstance().limpiarInstancia();
		HandlerEspecialidades.getInstance().limpiarInstancia();
		Medicamento.reiniciarIds();
	}
	
	//ALTA PACIENTE
	@Test
		void testAltaPaciente() throws UsuarioRepetidoException, UsuarioNoExisteException {
			IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
			ICU.altaPaciente("lgomez", "Laura", "Gómez", "laura.gomez@gmail.com", LocalDate.of(1990, 4, 12), "45678901", LocalDate.of(2024, 3, 1), "Sin antecedentes relevantes.", "1234", "US04.jpeg");
			DTPaciente dtu = (DTPaciente) ICU.seleccionarUsuario("lgomez");
			assertNotNull(dtu);
			assertEquals("lgomez", dtu.getNickname());
			assertEquals("Laura", dtu.getNombre());
			assertEquals("Gómez", dtu.getApellido());
			assertEquals("laura.gomez@gmail.com", dtu.getCorreo());
			assertEquals(LocalDate.of(1990, 4, 12), dtu.getFechaNacimiento());
			assertEquals("45678901", dtu.getCi());
			assertEquals(LocalDate.of(2024,  3, 1), dtu.getFechaIngreso());
			assertEquals("Sin antecedentes relevantes.", dtu.getAntecedentes());
			assertEquals("US04.jpeg", dtu.getFoto());
		}
	
	@Test
		void testAltaPacienteNicknameRepetido() throws UsuarioRepetidoException  {
		IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
		ICU.altaPaciente("lgomez", "Laura", "Gómez", "laura.gomez@gmail.com", LocalDate.of(1990, 4, 12), "45678901", LocalDate.of(2024, 3, 1), "Sin antecedentes relevantes.", "1234", "US04.jpeg");
		assertThrows(UsuarioRepetidoException.class, () -> {
			ICU.altaPaciente("lgomez", "Lucia", "Gómez", "lucia.gomez@gmail.com", LocalDate.of(1990, 4, 12), "45688901", LocalDate.of(2024, 3, 1), "Sin antecedentes relevantes.", "1234", "US04.jpeg");
		});
	}
	
	@Test
	void testAltaPacienteCorreoRepetido() throws UsuarioRepetidoException {
		IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
		ICU.altaPaciente("lgonzalez", "Laura", "Gonzalez", "laura.gomez@gmail.com", LocalDate.of(1990, 4, 12), "45678901", LocalDate.of(2024, 3, 1), "Sin antecedentes relevantes.", "1234", "US04.jpeg");
		assertThrows(UsuarioRepetidoException.class, () -> {
			ICU.altaPaciente("lgomez", "Laura", "Gómez", "laura.gomez@gmail.com", LocalDate.of(1990, 4, 12), "45678901", LocalDate.of(2024, 3, 1), "Sin antecedentes relevantes.", "1234", "US04.jpeg");
		});
	}
	
	@Test
	void testAltaPacienteNicknameYCorreoRepetido() throws UsuarioRepetidoException {
		IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
		ICU.altaPaciente("lgomez", "Laura", "Gómez", "laura.gomez@gmail.com", LocalDate.of(1990, 4, 12), "45678901", LocalDate.of(2024, 3, 1), "Sin antecedentes relevantes.", "1234", "US04.jpeg");
		assertThrows(UsuarioRepetidoException.class, () -> {
			ICU.altaPaciente("lgomez", "Laura", "Gómez", "laura.gomez@gmail.com", LocalDate.of(1990, 4, 12), "45678901", LocalDate.of(2024, 3, 1), "Sin antecedentes relevantes.", "1234", "US04.jpeg");
		});
	}
	
	@Test
	void testAltaPacienteNicknameYCorreoRepetidos() throws Exception {
		IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
		ICU.altaPaciente("lgomez", "Laura", "Gómez", "laura.gomez@gmail.com", LocalDate.of(1990, 4, 12), "45678901", LocalDate.of(2024, 3, 1), "Sin antecedentes.", "1234", "US04.jpeg");
		UsuarioRepetidoException ex = assertThrows(UsuarioRepetidoException.class, () -> {
			ICU.altaPaciente("lgomez", "Otra", "Persona", "laura.gomez@gmail.com", LocalDate.of(1985, 1, 1), "11111111", LocalDate.of(2024, 1, 1), "", "1234", "US04.jpeg");
		});
		assertTrue(ex.getMessage().contains("nickname") && ex.getMessage().contains("correo"));
	}
	
	//ALTA MEDICO
	@Test
		void testAltaMedico() throws UsuarioRepetidoException, EspecialidadRepetidaException, UsuarioNoExisteException {
			IControladorEspecialidad ICE = Fabrica.getInstance().getIControladorEspecialidad();
			ICE.crearEspecialidad("Cardiología", 20);
			ICE.crearEspecialidad("Medicina General", 0);
			
			IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
			ICU.altaMedico("ana.perez", "Ana", "Pérez", "ana.perez@tuclinica.com", "REG1001", Mes.Enero, 15f, "https://www.hospitalbritanico.org.uy/", Arrays.asList("Cardiología", "Medicina General"),"1234", "US01.jpeg");
			DTMedico dtu = (DTMedico) ICU.seleccionarUsuario("ana.perez");
			assertNotNull(dtu);
			assertEquals("ana.perez", dtu.getNickname());
			assertEquals("Ana", dtu.getNombre());
			assertEquals("Pérez", dtu.getApellido());
			assertEquals("ana.perez@tuclinica.com", dtu.getCorreo());
			assertEquals("REG1001", dtu.getNroRegistro());
			assertEquals(Mes.Enero, dtu.getLicencia());
			assertEquals(15f, dtu.getCostoAdicional());
			assertEquals("https://www.hospitalbritanico.org.uy/", dtu.getSitioWeb());
			assertEquals(Arrays.asList("Cardiología", "Medicina General"), dtu.getEspecialidades());
			assertEquals("US01.jpeg", dtu.getFoto());
		}
	
	@Test
		void testAltaMedicoNicknameRepetido() throws UsuarioRepetidoException, EspecialidadRepetidaException {
			IControladorEspecialidad ICE = Fabrica.getInstance().getIControladorEspecialidad();
			ICE.crearEspecialidad("Cardiología", 20);
			ICE.crearEspecialidad("Medicina General", 0);
		
			IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
			ICU.altaMedico("ana.perez", "Ana", "Pérez", "ana.perez@tuclinica.com", "REG1001", Mes.Enero, 15f, "https://www.hospitalbritanico.org.uy/", Arrays.asList("Cardiología", "Medicina General"), "1234", "US01.jpeg");
			assertThrows(UsuarioRepetidoException.class, () -> {
				ICU.altaMedico("ana.perez", "Ana", "Peralta", "ana.perez@gmail.com", "REG1001", Mes.Enero, 15f, "https://www.hospitalbritanico.org.uy/", Arrays.asList("Cardiología", "Medicina General"), "1234", "US01.jpeg");
			});
		}
	
	@Test
		void testAltaMedicoCorreoRepetido() throws UsuarioRepetidoException, EspecialidadRepetidaException {
			IControladorEspecialidad ICE = Fabrica.getInstance().getIControladorEspecialidad();
			ICE.crearEspecialidad("Cardiología", 20);
			ICE.crearEspecialidad("Medicina General", 0);
			
			IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
			ICU.altaMedico("ana.perez", "Ana", "Pérez", "ana.perez@tuclinica.com", "REG1001", Mes.Enero, 15f, "https://www.hospitalbritanico.org.uy/", Arrays.asList("Cardiología", "Medicina General"), "1234", "US01.jpeg");
			assertThrows(UsuarioRepetidoException.class, () -> {
				ICU.altaMedico("juancito.gomes", "Ana", "Peralta", "ana.perez@tuclinica.com", "REG1001", Mes.Enero, 15f, "https://www.hospitalbritanico.org.uy/", Arrays.asList("Cardiología", "Medicina General"), "1234", "US01.jpeg");
			});
		}
	
	@Test
		void testAltaMedicoNicknameYCorreoRepetido() throws UsuarioRepetidoException, EspecialidadRepetidaException {
			IControladorEspecialidad ICE = Fabrica.getInstance().getIControladorEspecialidad();
			ICE.crearEspecialidad("Cardiología", 20);
			ICE.crearEspecialidad("Medicina General", 0);
			
			IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
			ICU.altaMedico("ana.perez", "Ana", "Pérez", "ana.perez@tuclinica.com", "REG1001", Mes.Enero, 15f, "https://www.hospitalbritanico.org.uy/", Arrays.asList("Cardiología", "Medicina General"), "1234", "US01.jpeg");
			assertThrows(UsuarioRepetidoException.class, () -> {
				ICU.altaMedico("ana.perez", "Ana", "Peralta", "ana.perez@tuclinica.com", "REG1001", Mes.Enero, 15f, "https://www.hospitalbritanico.org.uy/", Arrays.asList("Cardiología", "Medicina General"), "1234", "US01.jpeg");
			});
		}
	
	@Test
	void testAltaMedicoEspecialidadInexistente() throws Exception {
		IControladorEspecialidad ICE = Fabrica.getInstance().getIControladorEspecialidad();
		ICE.crearEspecialidad("Cardiología", 20);
 
		IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
		ICU.altaMedico("ana.perez", "Ana", "Pérez", "ana.perez@tuclinica.com", "REG1001", Mes.Enero, 15f, "",
				Arrays.asList("Cardiología", "EspecialidadQueNoExiste"), "1234", "US01.jpeg");
		DTMedico dtm = (DTMedico) ICU.seleccionarUsuario("ana.perez");
		assertEquals(1, dtm.getEspecialidades().size());
		assertEquals("Cardiología", dtm.getEspecialidades().get(0));
	}
	
	//LISTAR USUARIOS
	@Test 
		void testListarUsuarios() throws UsuarioRepetidoException {
			IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
			ICU.altaPaciente("lgomez", "Laura", "Gómez", "laura.gomez@gmail.com", LocalDate.of(1990, 4, 12), "45678901", LocalDate.of(2024, 3, 1), "Sin antecedentes relevantes.", "1234", "US04.jpeg");
			ICU.altaPaciente("mar.fernandez", "Mario", "Fernández", "mario.fernandez@hotmail.com", LocalDate.of(1955, 11, 8), "32145678", LocalDate.of(2022, 6, 15), "Hipertensión arterial diagnosticada en 2018, "
					+ "actualmente controlada con tratamiento farmacológico. Antecedentes de colesterol elevado y episodios ocasionales de migraña. En 2022 fue intervenido quirúrgicamente por una hernia inguinal, sin complicaciones posteriores.", "1234", "US05.jpeg");
			ICU.altaPaciente("s.lopez", "Sofía", "López", "sofia.lopez@gmail.com", LocalDate.of(2014, 9, 20), "58963214", LocalDate.of(2025, 2, 10), "Alergia a penicilina.", "1234", "defaultMedico.jpg");
			List<DTUsuario> lista = ICU.listarUsuarios();
			assertNotNull(lista);
			assertEquals(3, lista.size());
		}
	
	@Test
		void testListarUsuariosVacio() {
			IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
			List<DTUsuario> lista = ICU.listarUsuarios();
			assertNotNull(lista);
			assertTrue(lista.isEmpty());
		}
	
	
	
	//LISTAR PACIENTES
	@Test 
		void testListarPacientes() throws UsuarioRepetidoException {
			IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
			ICU.altaPaciente("lgomez", "Laura", "Gómez", "laura.gomez@gmail.com", LocalDate.of(1990, 4, 12), "45678901", LocalDate.of(2024, 3, 1), "Sin antecedentes relevantes.", "1234", "1234");
			ICU.altaPaciente("mar.fernandez", "Mario", "Fernández", "mario.fernandez@hotmail.com", LocalDate.of(1955, 11, 8), "32145678", LocalDate.of(2022, 6, 15), "Hipertensión arterial diagnosticada en 2018, "
					+ "actualmente controlada con tratamiento farmacológico. Antecedentes de colesterol elevado y episodios ocasionales de migraña. En 2022 fue intervenido quirúrgicamente por una hernia inguinal, sin complicaciones posteriores.", "1234", "1234");
			ICU.altaPaciente("s.lopez", "Sofía", "López", "sofia.lopez@gmail.com", LocalDate.of(2014, 9, 20), "58963214", LocalDate.of(2025, 2, 10), "Alergia a penicilina.", "1234", "1234");
			List<DTPaciente> lista = ICU.listarPacientes();
			assertNotNull(lista);
			assertEquals(3, lista.size());
	}
	
	@Test
		void testListarPacientesVacio() {
			IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
			List<DTPaciente> lista = ICU.listarPacientes();
			assertNotNull(lista);
			assertTrue(lista.isEmpty());
	}
	
	//LISTAR MEDICOS
	@Test 
		void testListarMedicos() throws UsuarioRepetidoException, EspecialidadRepetidaException {
			IControladorEspecialidad ICE = Fabrica.getInstance().getIControladorEspecialidad();
			ICE.crearEspecialidad("Cardiología", 20);
			ICE.crearEspecialidad("Medicina General", 0);
			
			IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
			ICU.altaMedico("ana.perez", "Ana", "Pérez", "ana.perez@tuclinica.com", "REG1001", Mes.Enero, 15f, "https://www.hospitalbritanico.org.uy/", Arrays.asList("Cardiología", "Medicina General"), "1234", "US01.jpeg");
			ICU.altaMedico("bsilva", "Bruno", "Silva", "bruno.silva@hospital.com", "REG1002", Mes.Julio, 5f, "", Arrays.asList("Pediatría"), "1234", "US02.jpeg");
			ICU.altaMedico("carla.rodriguez", "Carla", "Rodríguez", "carla.rodriguez@hospital.com", "REG1003", Mes.Febrero, 10f, "https://www.hospitalbritanico.org.uy/", Arrays.asList("Cardiología", "Medicina General"), "1234", "US03.jpeg");
			List<DTMedico> lista = ICU.listarMedicos();
			assertNotNull(lista);
			assertEquals(3, lista.size());
		}
	
	@Test
		void testListarMedicosVacio() {
			IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
			List<DTMedico> lista = ICU.listarMedicos();
			assertNotNull(lista);
			assertTrue(lista.isEmpty());
		}
	
	//EDITAR PACIENTE
	@Test
		void testEditarPaciente() throws UsuarioRepetidoException, UsuarioNoExisteException {
		IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
		ICU.altaPaciente("lgomez", "Laura", "Gómez", "laura.gomez@gmail.com", LocalDate.of(1990, 4, 12), "45678901", LocalDate.of(2024, 3, 1), "Sin antecedentes relevantes.", "1234", "US04.jpeg");
		HandlerUsuario hu = HandlerUsuario.getInstance();
		hu.obtenerPaciente("lgomez");
		ICU.editarPaciente("lgomez", "Lucia", "Rodriguez", LocalDate.of(2000, 2, 7), LocalDate.of(2020, 2, 12), "12345678",  "Obeso", "US04.jpeg");
	}
	
	@Test
	void testEditarPacienteCheck() throws Exception {
		IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
		ICU.altaPaciente("lgomez", "Laura", "Gómez", "laura.gomez@gmail.com", LocalDate.of(1990, 4, 12), "45678901", LocalDate.of(2024, 3, 1), "Sin antecedentes.", "1234", "US04.jpeg");
		ICU.editarPaciente("lgomez", "Laura Nueva", "Gómez Nueva", LocalDate.of(1991, 5, 20), LocalDate.of(2024, 4, 1), "99999999", "Antecedentes actualizados.", "US04.jpeg");
		DTPaciente dtp = (DTPaciente) ICU.seleccionarUsuario("lgomez");
		assertEquals("Laura Nueva", dtp.getNombre());
		assertEquals("Gómez Nueva", dtp.getApellido());
		assertEquals(LocalDate.of(1991, 5, 20), dtp.getFechaNacimiento());
		assertEquals(LocalDate.of(2024, 4, 1), dtp.getFechaIngreso());
		assertEquals("99999999", dtp.getCi());
		assertEquals("Antecedentes actualizados.", dtp.getAntecedentes());
		assertEquals("lgomez", dtp.getNickname());
		assertEquals("laura.gomez@gmail.com", dtp.getCorreo());
	}
	
	//EDITAR MEDICO
		@Test
		void testEditarMedico() throws Exception {
			IControladorEspecialidad ICE = Fabrica.getInstance().getIControladorEspecialidad();
			ICE.crearEspecialidad("Cardiología", 20);
	 
			IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
			ICU.altaMedico("ana.perez", "Ana", "Pérez", "ana.perez@tuclinica.com", "REG1001", Mes.Enero, 15f, "", Arrays.asList("Cardiología"), "1234", "US01.jpeg");
	 
			ICU.editarMedico("ana.perez", "Ana Nueva", "Pérez Nueva", "REG2002", Mes.Julio, 25f, "https://nuevaweb.com", Arrays.asList("Cardiología"), "US01.jpeg");
	 
			DTMedico dtm = (DTMedico) ICU.seleccionarUsuario("ana.perez");
			assertEquals("Ana Nueva", dtm.getNombre());
			assertEquals("Pérez Nueva", dtm.getApellido());
			assertEquals("REG2002", dtm.getNroRegistro());
			assertEquals(Mes.Julio, dtm.getLicencia());
			assertEquals(25f, dtm.getCostoAdicional());
			assertEquals("https://nuevaweb.com", dtm.getSitioWeb());
			assertEquals("ana.perez", dtm.getNickname());
			assertEquals("ana.perez@tuclinica.com", dtm.getCorreo());
		}
	 
		@Test
		void testEditarMedicoAgregarEspecialidadNueva() throws Exception {
			IControladorEspecialidad ICE = Fabrica.getInstance().getIControladorEspecialidad();
			ICE.crearEspecialidad("Cardiología", 20);
			ICE.crearEspecialidad("Pediatría", 10);
	 
			IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
			ICU.altaMedico("ana.perez", "Ana", "Pérez", "ana.perez@tuclinica.com", "REG1001", Mes.Enero, 15f, "", Arrays.asList("Cardiología"), "1234", "US01.jpeg");
	 
			ICU.editarMedico("ana.perez", "Ana", "Pérez", "REG1001", Mes.Enero, 15f, "", Arrays.asList("Cardiología", "Pediatría"), "US01.jpeg");
	 
			DTMedico dtm = (DTMedico) ICU.seleccionarUsuario("ana.perez");
			assertEquals(2, dtm.getEspecialidades().size());
			assertTrue(dtm.getEspecialidades().contains("Pediatría"));
		}
	 
		@Test
		void testEditarMedicoQuitarEspecialidadSinUso() throws Exception {
			IControladorEspecialidad ICE = Fabrica.getInstance().getIControladorEspecialidad();
			ICE.crearEspecialidad("Cardiología", 20);
			ICE.crearEspecialidad("Pediatría", 10);
	 
			IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
			ICU.altaMedico("ana.perez", "Ana", "Pérez", "ana.perez@tuclinica.com", "REG1001", Mes.Enero, 15f, "", Arrays.asList("Cardiología", "Pediatría"), "1234","US01.jpeg");
	 
			ICU.editarMedico("ana.perez", "Ana", "Pérez", "REG1001", Mes.Enero, 15f, "", Arrays.asList("Cardiología"), "US01.jpeg");
	 
			DTMedico dtm = (DTMedico) ICU.seleccionarUsuario("ana.perez");
			assertEquals(1, dtm.getEspecialidades().size());
			assertFalse(dtm.getEspecialidades().contains("Pediatría"));
		}
	 
		@Test
		void testEditarMedicoQuitarEspecialidadEnUso() throws Exception {
			IControladorEspecialidad ICE = Fabrica.getInstance().getIControladorEspecialidad();
			ICE.crearEspecialidad("Cardiología", 20);
	 
			IControladorClinica ICC = Fabrica.getInstance().getIControladorClinica();
			ICC.altaClinica("Hospital Británico", "Hospital general privado", "Av. Italia 2420", 350, 1200, "https://www.hospitalbritanico.org.uy/", "CL01.jpg");
	 
			IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
			ICU.altaMedico("ana.perez", "Ana", "Pérez", "ana.perez@tuclinica.com", "REG1001", Mes.Enero, 15f, "", Arrays.asList("Cardiología"), "1234", "US01.jpeg");
	 
			IControladorDiaConsulta ICD = Fabrica.getInstance().getIControladorDiaConsulta();
			ICD.altaDiaConsulta("Cardiología - Lunes", "Atención cardiológica semanal", DiaSemana.Lunes, LocalTime.parse("09:00"), "Hospital Británico", "Cardiología", "DC01.jpeg");
			ICD.altaConsulta("Cardiología 240826", LocalDate.of(2026, 8, 24), 101, 3, "ana.perez", "Cardiología - Lunes", "CO01.jpeg");
	 
			assertThrows(EspecialidadEnUsoException.class, () -> {
				ICU.editarMedico("ana.perez", "Ana", "Pérez", "REG1001", Mes.Enero, 15f, "", Arrays.asList(), "DC01.jpg");
			});
			DTMedico dtm = (DTMedico) ICU.seleccionarUsuario("ana.perez");
			assertEquals(1, dtm.getEspecialidades().size());
			assertTrue(dtm.getEspecialidades().contains("Cardiología"));
		}
		
		@Test
		void editarContrasenaMedicoTest() throws Exception {
			IControladorEspecialidad ICE = Fabrica.getInstance().getIControladorEspecialidad();
			HandlerUsuario hu = HandlerUsuario.getInstance();
			ICE.crearEspecialidad("Cardiología", 20);
	 
			IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
			ICU.altaMedico("ana.perez", "Ana", "Pérez", "ana.perez@tuclinica.com", "REG1001", Mes.Enero, 15f, "", Arrays.asList("Cardiología"), "1234", "US01.jpeg");
	 
			ICU.modificarContrasena("ana.perez", "1234", "1234");
			
			assertEquals("1234", hu.obtenerMedico("ana.perez").getContrasena());
			assertEquals("1234", hu.obtenerUsuario("ana.perez").getContrasena());
		}
		
		@Test
		void editarContraseniaMedicoMalTest() throws Exception {
			IControladorEspecialidad ICE = Fabrica.getInstance().getIControladorEspecialidad();
			ICE.crearEspecialidad("Cardiología", 20);
	 
			IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
			ICU.altaMedico("ana.perez", "Ana", "Pérez", "ana.perez@tuclinica.com", "REG1001", Mes.Enero, 15f, "", Arrays.asList("Cardiología"), "1234", "US01.jpeg");
	 
			assertThrows(ContrasenaConfirmarException.class, () -> {
		    	ICU.modificarContrasena("ana.perez", "1234", "123456");
			});
		}
	 
	
	//ALTA RESERVA
	@Test
		void testAltaReserva() throws SinCuposDisponiblesException, EspecialidadRepetidaException, DiaConsultaRepetidoException, ConsultaRepetidaException, UsuarioRepetidoException, ClinicaRepetidaException, MedicoNoTieneEspecialidadException, FechaNoCoincideException, PacienteYaTieneReservaException, UsuarioNoExisteException {
			IControladorEspecialidad ICE = Fabrica.getInstance().getIControladorEspecialidad();
			ICE.crearEspecialidad("Cardiología", 20);
			ICE.crearEspecialidad("Medicina General", 0);
			
			IControladorClinica ICC = Fabrica.getInstance().getIControladorClinica();
			ICC.altaClinica("Hospital Británico", "Hospital general privado", "Av. Italia 2420", 350, 1200, "https://www.hospitalbritanico.org.uy/", "CL01.jpg");
			
			IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
			ICU.altaMedico("ana.perez", "Ana", "Pérez", "ana.perez@tuclinica.com", "REG1001", Mes.Enero, 15f, "https://www.hospitalbritanico.org.uy/", Arrays.asList("Cardiología", "Medicina General"),"1234","US01.jpeg");
			ICU.altaPaciente("lgomez", "Laura", "Gómez", "laura.gomez@gmail.com", LocalDate.of(1990, 4, 12), "45678901", LocalDate.of(2024, 3, 1), "Sin antecedentes relevantes.", "1234", "US04.jpeg");
			
			IControladorDiaConsulta ICD = Fabrica.getInstance().getIControladorDiaConsulta();
			ICD.altaDiaConsulta("Cardiología - Lunes", "Atención cardiológica semanal", DiaSemana.Lunes, LocalTime.parse("09:00"), "Hospital Británico", "Cardiología", "DC01.jpeg");
			ICD.altaConsulta("Cardiología 240826", LocalDate.of(2026, 8, 24), 101, 3, "ana.perez", "Cardiología - Lunes", "CO01.jpeg");
			
			boolean b = ICU.altaReserva("lgomez", "Cardiología 240826", LocalDate.of(2026, 8, 1),  1656f, 0);
			assertTrue(b);
	}
	
	@Test
		void testAltaReservaSinCuposDisponibles() throws SinCuposDisponiblesException, EspecialidadRepetidaException, DiaConsultaRepetidoException, ConsultaRepetidaException, UsuarioRepetidoException, ClinicaRepetidaException, MedicoNoTieneEspecialidadException, FechaNoCoincideException, PacienteYaTieneReservaException, UsuarioNoExisteException {
			IControladorEspecialidad ICE = Fabrica.getInstance().getIControladorEspecialidad();
			ICE.crearEspecialidad("Cardiología", 20);
			ICE.crearEspecialidad("Medicina General", 0);
			
			IControladorClinica ICC = Fabrica.getInstance().getIControladorClinica();
			ICC.altaClinica("Hospital Británico", "Hospital general privado", "Av. Italia 2420", 350, 1200, "https://www.hospitalbritanico.org.uy/", "CL01.jpg");
			
			IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
			ICU.altaMedico("ana.perez", "Ana", "Pérez", "ana.perez@tuclinica.com", "REG1001", Mes.Enero, 15f, "https://www.hospitalbritanico.org.uy/", Arrays.asList("Cardiología", "Medicina General"), "1234", "US01.jpeg");
			ICU.altaPaciente("lgomez", "Laura", "Gómez", "laura.gomez@gmail.com", LocalDate.of(1990, 4, 12), "45678901", LocalDate.of(2024, 3, 1), "Sin antecedentes relevantes.", "1234", "US04.jpeg");
			
			IControladorDiaConsulta ICD = Fabrica.getInstance().getIControladorDiaConsulta();
			ICD.altaDiaConsulta("Cardiología - Lunes", "Atención cardiológica semanal", DiaSemana.Lunes, LocalTime.parse("09:00"), "Hospital Británico", "Cardiología", "DC01.jpeg");
			ICD.altaConsulta("Cardiología 240826", LocalDate.of(2026, 8, 24), 101, 0, "ana.perez", "Cardiología - Lunes", "CO01.jpeg");
			
			assertThrows(SinCuposDisponiblesException.class, () -> {
				ICU.altaReserva("lgomez", "Cardiología 240826", LocalDate.of(2026, 8, 1), 1656f, 0);
			});
		}
	
	@Test
	void testHayCuposConsultaInexistente() {
	    HandlerDiaConsulta hdc = HandlerDiaConsulta.getInstance();

	    assertFalse(hdc.hayCuposConsulta("noExiste"));
	}
	
	@Test
	void testGetNroActualConsultaInexistente() {
	    HandlerDiaConsulta hdc = HandlerDiaConsulta.getInstance();

	    assertEquals(0, hdc.getNroActualConsulta("consultaNoExiste"));
	}
	
	@Test
	void testAgregarReservaConsultaInexistente() throws UsuarioRepetidoException, UsuarioNoExisteException {
		IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
	    ICU.altaPaciente("lgomez", "Laura", "Gómez", "laura.gomez@gmail.com", LocalDate.of(1990, 4, 12), "45678901", LocalDate.of(2024, 3, 1), "Sin antecedentes relevantes.", "1234", "US04.jpeg");
	    HandlerUsuario hu = HandlerUsuario.getInstance();
	    Paciente paci = (Paciente) hu.obtenerPaciente("lgomez");
	    Reserva reser = new Reserva(LocalDate.of(2026, 8, 1), 1, 1000f, false, paci);
	    HandlerDiaConsulta hdc = HandlerDiaConsulta.getInstance();
	    assertFalse(hdc.agregarReservaConsulta(reser, "consultaQueNoExiste"));	    
	}
	
	@Test
		void testAltaReservaConsultaRepetida() throws SinCuposDisponiblesException, EspecialidadRepetidaException, DiaConsultaRepetidoException, ConsultaRepetidaException, UsuarioRepetidoException, ClinicaRepetidaException, MedicoNoTieneEspecialidadException, FechaNoCoincideException, PacienteYaTieneReservaException, UsuarioNoExisteException {
			IControladorEspecialidad ICE = Fabrica.getInstance().getIControladorEspecialidad();
			ICE.crearEspecialidad("Cardiología", 20);
			ICE.crearEspecialidad("Medicina General", 0);
			
			IControladorClinica ICC = Fabrica.getInstance().getIControladorClinica();
			ICC.altaClinica("Hospital Británico", "Hospital general privado", "Av. Italia 2420", 350, 1200, "https://www.hospitalbritanico.org.uy/", "CL01.jpg");
			
			IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
			ICU.altaMedico("ana.perez", "Ana", "Pérez", "ana.perez@tuclinica.com", "REG1001", Mes.Enero, 15f, "https://www.hospitalbritanico.org.uy/", Arrays.asList("Cardiología", "Medicina General"), "1234", "US01.jpeg");
			ICU.altaPaciente("lgomez", "Laura", "Gómez", "laura.gomez@gmail.com", LocalDate.of(1990, 4, 12), "45678901", LocalDate.of(2024, 3, 1), "Sin antecedentes relevantes.", "1234", "US04.jpeg");
			
			IControladorDiaConsulta ICD = Fabrica.getInstance().getIControladorDiaConsulta();
			ICD.altaDiaConsulta("Cardiología - Lunes", "Atención cardiológica semanal", DiaSemana.Lunes, LocalTime.parse("09:00"), "Hospital Británico", "Cardiología", "DC01.jpeg");
			ICD.altaConsulta("Cardiología 240826", LocalDate.of(2026, 8, 24), 101, 3, "ana.perez", "Cardiología - Lunes", "CO01.jpeg");
			

			ICU.altaReserva("lgomez", "Cardiología 240826", LocalDate.of(2026, 8, 1),  1656f, 0);
			assertThrows(PacienteYaTieneReservaException.class, () -> {
				ICU.altaReserva("lgomez", "Cardiología 240826", LocalDate.of(2026, 8, 1),  1656f, 0); 
			});
		}
	
	//SELECCIONAR USUARIO
	@Test
		void testSeleccionarUsuario() throws UsuarioRepetidoException, UsuarioNoExisteException {
			IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
			ICU.altaPaciente("lgomez", "Laura", "Gómez", "laura.gomez@gmail.com", LocalDate.of(1990, 4, 12), "45678901", LocalDate.of(2024, 3, 1), "Sin antecedentes relevantes.", "1234", "US04.jpeg");
			DTUsuario dtu = ICU.seleccionarUsuario("lgomez");
			assertNotNull(dtu);
	}
	
	@Test
		void testSeleccionarUsuarioVacio() throws UsuarioRepetidoException, UsuarioNoExisteException {
			IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
			assertThrows(UsuarioNoExisteException.class, () -> {
				ICU.seleccionarUsuario("hdahf");
			});
		}
	
	//LISTAR RESERVAS
	@Test
		void listarReservas() throws SinCuposDisponiblesException, EspecialidadRepetidaException, DiaConsultaRepetidoException, ConsultaRepetidaException, UsuarioRepetidoException, ClinicaRepetidaException, MedicoNoTieneEspecialidadException, FechaNoCoincideException, PacienteYaTieneReservaException, UsuarioNoExisteException {
		IControladorEspecialidad ICE = Fabrica.getInstance().getIControladorEspecialidad();
		ICE.crearEspecialidad("Cardiología", 20);
		ICE.crearEspecialidad("Medicina General", 0);
		
		IControladorClinica ICC = Fabrica.getInstance().getIControladorClinica();
		ICC.altaClinica("Hospital Británico", "Hospital general privado", "Av. Italia 2420", 350, 1200, "https://www.hospitalbritanico.org.uy/", "CL01.jpg");
		
		IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
		ICU.altaMedico("ana.perez", "Ana", "Pérez", "ana.perez@tuclinica.com", "REG1001", Mes.Enero, 15f, "https://www.hospitalbritanico.org.uy/", Arrays.asList("Cardiología", "Medicina General"), "1234", "US01.jpeg");
		ICU.altaPaciente("lgomez", "Laura", "Gómez", "laura.gomez@gmail.com", LocalDate.of(1990, 4, 12), "45678901", LocalDate.of(2024, 3, 1), "Sin antecedentes relevantes.", "1234", "US04.jpeg");
		
		IControladorDiaConsulta ICD = Fabrica.getInstance().getIControladorDiaConsulta();
		ICD.altaDiaConsulta("Cardiología - Lunes", "Atención cardiológica semanal", DiaSemana.Lunes, LocalTime.parse("09:00"), "Hospital Británico", "Cardiología", "DC01.jpeg");
		ICD.altaConsulta("Cardiología 240826", LocalDate.of(2026, 8, 24), 101, 3, "ana.perez", "Cardiología - Lunes", "CO01.jpeg");
		
		ICU.altaReserva("lgomez", "Cardiología 240826", LocalDate.of(2026, 8, 1),  1656f, 0);
		List<DTReserva> list = ICU.listarReservas("lgomez");
		assertNotNull(list);
		
	}
	@Test
	     void testSinConsultas() throws SinCuposDisponiblesException, DiaConsultaRepetidoException, FechaNoCoincideException, MedicoNoTieneEspecialidadException, ConsultaRepetidaException, ClinicaRepetidaException, UsuarioRepetidoException, EspecialidadRepetidaException, UsuarioNoExisteException {
		 IControladorClinica ICC = Fabrica.getInstance().getIControladorClinica();
		 IControladorEspecialidad ICE = Fabrica.getInstance().getIControladorEspecialidad();
		 
		 ICC.altaClinica("Hospital Británico", "Hospital general privado", "Av. Italia 2420", 350, 1200, "https://www.hospitalbritanico.org.uy/", "CL01.jpg");
		 ICE.crearEspecialidad("Cardiología", 20);
		 
		 
		 IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
		 ICU.altaMedico("ana.perez", "Ana", "Pérez", "ana.perez@tuclinica.com", "REG1001", Mes.Enero, 15f, "https://www.hospitalbritanico.org.uy/", Arrays.asList("Cardiología", "Medicina General"), "1234", "US01.jpeg");
		 ICU.altaPaciente("lgomez", "Laura", "Gómez", "laura.gomez@gmail.com", LocalDate.of(1990, 4, 12), "45678901", LocalDate.of(2024, 3, 1), "Sin antecedentes relevantes.", "1234", "US04.jpeg");
			
		 IControladorDiaConsulta ICD = Fabrica.getInstance().getIControladorDiaConsulta();
		 ICD.altaDiaConsulta("Cardiología - Lunes", "Atención cardiológica semanal", DiaSemana.Lunes, LocalTime.parse("09:00"), "Hospital Británico", "Cardiología", "DC01.jpeg");
		 ICD.altaConsulta("Cardiología 240826", LocalDate.of(2026, 8, 24), 101, 0, "ana.perez", "Cardiología - Lunes", "CO01.jpeg");
			

		 assertThrows(SinCuposDisponiblesException.class, () -> {
			 ICU.altaReserva("lgomez", "Cardiología 240826", LocalDate.of(2026, 8, 31),  1656f, 0);
		 });
	}
	
	//ALTABENEFICIOANUAL
		@Test
			void altaBeneficioAnualTest() throws UsuarioRepetidoException, BeneficioAnualRepetidoException, BeneficioAnualAnioPosteriorException, UsuarioNoExisteException  {
			    IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
			    ICU.altaPaciente("lgomez", "Laura", "Gómez", "laura.gomez@gmail.com",
			            LocalDate.of(1990, 4, 12), "45678901", LocalDate.of(2024, 3, 1), "Sin antecedentes relevantes.", "1234", "US04.jpeg");
			    
			    ICU.altaBeneficioAnual("lgomez", 2026, 3, 4);
			    
			    List<DTBeneficioAnual> lista = ICU.listarBeneficioAnuales("lgomez");
			    assertEquals(1, lista.size());
			    assertEquals(2026, lista.get(0).getAnio());
			    assertEquals(3, lista.get(0).getCantidadOrdenes());
			    assertEquals(4, lista.get(0).getCantidadTickets());
			    assertEquals("lgomez", lista.get(0).getNicknamePaciente());
			}

		@Test
			void altaBeneficioAnualRepetidoTest() throws UsuarioRepetidoException, BeneficioAnualRepetidoException, BeneficioAnualAnioPosteriorException, UsuarioNoExisteException {
			    IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
			    ICU.altaPaciente("lgomez", "Laura", "Gómez", "laura.gomez@gmail.com",
			            LocalDate.of(1990, 4, 12), "45678901", LocalDate.of(2024, 3, 1), "Sin antecedentes relevantes.", "1234", "US04.jpeg");
			    ICU.altaBeneficioAnual("lgomez", 2026, 3, 4);
			    
			    assertThrows(BeneficioAnualRepetidoException.class, () -> {
			        ICU.altaBeneficioAnual("lgomez", 2026, 5, 6);
			    });
			}

		@Test
			void altaBeneficioAnualDosAniosTest() throws UsuarioRepetidoException, BeneficioAnualRepetidoException, BeneficioAnualAnioPosteriorException, UsuarioNoExisteException  {
			    IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
			    ICU.altaPaciente("lgomez", "Laura", "Gómez", "laura.gomez@gmail.com",
			            LocalDate.of(1990, 4, 12), "45678901", LocalDate.of(2024, 3, 1), "Sin antecedentes relevantes.", "1234", "US04.jpeg");
			    
			    ICU.altaBeneficioAnual("lgomez", 2025, 2, 3);
			    ICU.altaBeneficioAnual("lgomez", 2026, 3, 4);
			    
			    assertEquals(2, ICU.listarBeneficioAnuales("lgomez").size());
			}

		//EDITAR BENEFICIO ANUAL
		@Test
			void editarBeneficioAnualTest() throws UsuarioRepetidoException, BeneficioAnualRepetidoException, BeneficioAnualAnioPosteriorException, UsuarioNoExisteException {
			    IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
			    ICU.altaPaciente("lgomez", "Laura", "Gómez", "laura.gomez@gmail.com",
			            LocalDate.of(1990, 4, 12), "45678901", LocalDate.of(2024, 3, 1), "Sin antecedentes relevantes.", "1234", "US04.jpeg");
			    ICU.altaBeneficioAnual("lgomez", 2026, 3, 4);
			    
			    ICU.editarBeneficioAnual("lgomez", 2026, 7, 8);
			    
			    List<DTBeneficioAnual> lista = ICU.listarBeneficioAnuales("lgomez");
			    assertEquals(1, lista.size());
			    assertEquals(7, lista.get(0).getCantidadOrdenes());
			    assertEquals(8, lista.get(0).getCantidadTickets());
			}

		//LISTARBENEFICIOSANUALES
		@Test
			void listarBeneficiosAnualesVacioTest() throws UsuarioRepetidoException, UsuarioNoExisteException {
			    IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
			    ICU.altaPaciente("lgomez", "Laura", "Gómez", "laura.gomez@gmail.com",
			            LocalDate.of(1990, 4, 12), "45678901", LocalDate.of(2024, 3, 1), "Sin antecedentes relevantes.", "1234", "US04.jpeg");
			    
			    List<DTBeneficioAnual> lista = ICU.listarBeneficioAnuales("lgomez");
			    assertNotNull(lista);
			    assertTrue(lista.isEmpty());
			}
				
		@Test
		void listarBeneficiosAnualesConOrdenesDisponiblesTest() throws UsuarioRepetidoException, BeneficioAnualRepetidoException, BeneficioAnualAnioPosteriorException, UsuarioNoExisteException {
			IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
		    ICU.altaPaciente("lgomez", "Laura", "Gómez", "laura.gomez@gmail.com",
		            LocalDate.of(1990, 4, 12), "45678901", LocalDate.of(2024, 3, 1), "Sin antecedentes relevantes.", "1234", "US04.jpeg");
		    
		    ICU.altaBeneficioAnual("lgomez", 2026, 10, 20);
		    ICU.altaBeneficioAnual("lgomez", 2025, 0, 0);
		    List<DTBeneficioAnual> lista = ICU.listarBeneficioAnualesConOrdenesDisponibles("lgomez");
		    assertEquals(1, lista.size());
		}
		
		@Test
		void beneficioAnualAnioPosteriorTest() throws UsuarioRepetidoException, BeneficioAnualRepetidoException, BeneficioAnualAnioPosteriorException {
			IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
		    ICU.altaPaciente("lgomez", "Laura", "Gómez", "laura.gomez@gmail.com",
		            LocalDate.of(1990, 4, 12), "45678901", LocalDate.of(2024, 3, 1), "Sin antecedentes relevantes.", "1234", "US04.jpeg");
		    assertThrows(BeneficioAnualAnioPosteriorException.class, () -> {
		    	ICU.altaBeneficioAnual("lgomez", 2027, 1, 0);
			});
		}
	//CONSULTAR BENEFICIO ANUAL:
		@Test
			void consultarBeneficioAnualTest() throws UsuarioRepetidoException, BeneficioAnualRepetidoException, BeneficioAnualAnioPosteriorException, UsuarioNoExisteException {
			 	IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
			 	ICU.altaPaciente("lgomez", "Laura", "Gómez", "laura.gomez@gmail.com",
			            LocalDate.of(1990, 4, 12), "45678901", LocalDate.of(2024, 3, 1), "Sin antecedentes relevantes.", "1234", "US04.jpeg");
			 	ICU.altaBeneficioAnual("lgomez", 2026, 7, 8);
			    DTBeneficioAnual beneficio =ICU.getDTBeneficioAnualPacienteAnio("lgomez", 2026);

			    assertNotNull(beneficio);
			    assertEquals(2026, beneficio.getAnio());
			    assertEquals(7, beneficio.getCantidadOrdenes());
			    assertEquals(8, beneficio.getCantidadTickets());
			    assertEquals("lgomez", beneficio.getNicknamePaciente()); 
		}
		
		//Verificación de contraseña
		@Test
			void testVerificarCredencialesPaciente() throws UsuarioRepetidoException, UsuarioContrasenaInvalidaException, UsuarioNoExisteException {
			IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
			ICU.altaPaciente("lgomez", "Laura", "Gómez", "laura.gomez@gmail.com", LocalDate.of(1990, 4, 12), "45678901", LocalDate.of(2024, 3, 1), "Sin antecedentes relevantes.", "1234", "US04.jpeg");
			assertEquals(ICU.verificarCredenciales("lgomez", "1234"), "paciente");
		}
		
		@Test
			void testVerificarCredencialesContrasenaPaciente() throws UsuarioRepetidoException, UsuarioContrasenaInvalidaException {
			IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
			ICU.altaPaciente("lgomez", "Laura", "Gómez", "laura.gomez@gmail.com", LocalDate.of(1990, 4, 12), "45678901", LocalDate.of(2024, 3, 1), "Sin antecedentes relevantes.", "1234", "US04.jpeg");
			assertThrows(UsuarioContrasenaInvalidaException.class, () -> {
				ICU.verificarCredenciales("lgomez", "5678");
			});
		}
		
		@Test
			void testVerificarCredencialesMedico() throws UsuarioRepetidoException, UsuarioContrasenaInvalidaException, UsuarioNoExisteException {
			IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
			ICU.altaMedico("ana.perez", "Ana", "Pérez", "ana.perez@tuclinica.com", "REG1001", Mes.Enero, 15f, "https://www.hospitalbritanico.org.uy/", Arrays.asList("Cardiología", "Medicina General"), "1234", "US01.jpeg");
			assertEquals(ICU.verificarCredenciales("ana.perez", "1234"), "medico");
		}
		
		@Test
			void testVerificarCredencialesContrasenaIncorrecta() throws UsuarioRepetidoException, UsuarioContrasenaInvalidaException {
			IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
			ICU.altaMedico("ana.perez", "Ana", "Pérez", "ana.perez@tuclinica.com", "REG1001", Mes.Enero, 15f, "https://www.hospitalbritanico.org.uy/", Arrays.asList("Cardiología", "Medicina General"), "1234", "US01.jpeg");
			assertThrows(UsuarioContrasenaInvalidaException.class, () -> {
				ICU.verificarCredenciales("ana.perez", "5678");
			});
		}
		
		//ListarConsultasMedico
		@Test
			void testListarConsultasMedicoSinConsultas() throws UsuarioRepetidoException, UsuarioNoExisteException {
			IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
			ICU.altaMedico("ana.perez", "Ana", "Pérez", "ana.perez@tuclinica.com", "REG1001", Mes.Enero, 15f, "https://www.hospitalbritanico.org.uy/", Arrays.asList("Cardiología", "Medicina General"), "1234", "US01.jpeg");
			List<DTConsulta> consultas = ICU.listarConsultasMedico("ana.perez");
			assertNotNull(consultas);
			assertTrue(consultas.isEmpty());
		}
		
		@Test
			void testListarConsultasMedicoConConsultas() throws UsuarioRepetidoException, EspecialidadRepetidaException, DiaConsultaRepetidoException, ClinicaRepetidaException, UsuarioNoExisteException, ConsultaRepetidaException, MedicoNoTieneEspecialidadException, FechaNoCoincideException {
			IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
			IControladorClinica ICC = Fabrica.getInstance().getIControladorClinica();
			IControladorEspecialidad ICE = Fabrica.getInstance().getIControladorEspecialidad();
			IControladorDiaConsulta ICD = Fabrica.getInstance().getIControladorDiaConsulta();
			ICE.crearEspecialidad("Cardiología", 20);
	        ICE.crearEspecialidad("Medicina General", 0);
			ICU.altaMedico("ana.perez", "Ana", "Pérez", "ana.perez@tuclinica.com", "REG1001", Mes.Enero, 15f, "https://www.hospitalbritanico.org.uy/", Arrays.asList("Cardiología", "Medicina General"), "1234", "US01.jpeg");
			ICC.altaClinica("Hospital Británico", "Hospital general privado", "Av. Italia 2420", 350, 1200, "https://www.hospitalbritanico.org.uy/", "CL01.jpg");
			ICD.altaDiaConsulta("Cardiología - Lunes", "Atención cardiológica semanal", DiaSemana.Lunes, LocalTime.parse("09:00"), "Hospital Británico", "Cardiología", "DC01.jpeg");
			ICD.altaConsulta("Cardiología 240826", LocalDate.of(2026, 8, 24), 101, 3, "ana.perez", "Cardiología - Lunes", "CO01.jpeg");
			List<DTConsulta> consultas = ICU.listarConsultasMedico("ana.perez");
			assertEquals(1, consultas.size());
			assertEquals("Cardiología 240826", consultas.get(0).getNombre());
		}
	
		@Test
			void testListarConsultasMedicoNoExiste() throws UsuarioRepetidoException {
			IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
			assertThrows(UsuarioNoExisteException.class, () -> {
				ICU.listarConsultasMedico("ana.perez");
			});
		}
		
		//SeleccionarReserva
		@Test
			void testSeleccionarReserva() throws Exception {
			IControladorEspecialidad ICE = Fabrica.getInstance().getIControladorEspecialidad();
			ICE.crearEspecialidad("Cardiología", 20);
			ICE.crearEspecialidad("Medicina General", 0);
			
			IControladorClinica ICC = Fabrica.getInstance().getIControladorClinica();
			ICC.altaClinica("Hospital Británico", "Hospital general privado", "Av. Italia 2420", 350, 1200, "https://www.hospitalbritanico.org.uy/", "CL01.jpg");
			
			IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
			ICU.altaMedico("ana.perez", "Ana", "Pérez", "ana.perez@tuclinica.com", "REG1001", Mes.Enero, 15f, "https://www.hospitalbritanico.org.uy/", Arrays.asList("Cardiología", "Medicina General"),"1234","US01.jpeg");
			ICU.altaPaciente("lgomez", "Laura", "Gómez", "laura.gomez@gmail.com", LocalDate.of(1990, 4, 12), "45678901", LocalDate.of(2024, 3, 1), "Sin antecedentes relevantes.", "1234", "US04.jpeg");
			
			IControladorDiaConsulta ICD = Fabrica.getInstance().getIControladorDiaConsulta();
			ICD.altaDiaConsulta("Cardiología - Lunes", "Atención cardiológica semanal", DiaSemana.Lunes, LocalTime.parse("09:00"), "Hospital Británico", "Cardiología", "DC01.jpeg");
			ICD.altaConsulta("Cardiología 240826", LocalDate.of(2026, 8, 24), 101, 3, "ana.perez", "Cardiología - Lunes", "CO01.jpeg");
			
			ICU.altaReserva("lgomez", "Cardiología 240826", LocalDate.of(2026, 8, 1),  1656f, 0);
			
			DTReserva reserva = ICU.seleccionarReserva("lgomez", "Cardiología 240826");
			assertNotNull(reserva);
			assertEquals("lgomez", reserva.getNicknamePaciente());
			assertEquals("Cardiología 240826", reserva.getNombreConsulta());
			
		}
		
		@Test
			void testSeleccionarReservaSinReservas() throws Exception {
			IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
			ICU.altaPaciente("lgomez", "Laura", "Gómez", "laura.gomez@gmail.com", LocalDate.of(1990, 4, 12), "45678901", LocalDate.of(2024, 3, 1), "Sin antecedentes relevantes.", "1234", "US04.jpeg");
			
			assertNull(ICU.seleccionarReserva("lgomez", "test"));
		}
		
		@Test
			void testSeleccionarReservaConsultaInexistente() throws Exception {
			IControladorEspecialidad ICE = Fabrica.getInstance().getIControladorEspecialidad();
			ICE.crearEspecialidad("Cardiología", 20);
			ICE.crearEspecialidad("Medicina General", 0);
			
			IControladorClinica ICC = Fabrica.getInstance().getIControladorClinica();
			ICC.altaClinica("Hospital Británico", "Hospital general privado", "Av. Italia 2420", 350, 1200, "https://www.hospitalbritanico.org.uy/", "CL01.jpg");
			
			IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
			ICU.altaMedico("ana.perez", "Ana", "Pérez", "ana.perez@tuclinica.com", "REG1001", Mes.Enero, 15f, "https://www.hospitalbritanico.org.uy/", Arrays.asList("Cardiología", "Medicina General"),"1234","US01.jpeg");
			ICU.altaPaciente("lgomez", "Laura", "Gómez", "laura.gomez@gmail.com", LocalDate.of(1990, 4, 12), "45678901", LocalDate.of(2024, 3, 1), "Sin antecedentes relevantes.", "1234", "US04.jpeg");
			
			IControladorDiaConsulta ICD = Fabrica.getInstance().getIControladorDiaConsulta();
			ICD.altaDiaConsulta("Cardiología - Lunes", "Atención cardiológica semanal", DiaSemana.Lunes, LocalTime.parse("09:00"), "Hospital Británico", "Cardiología", "DC01.jpeg");
			ICD.altaConsulta("Cardiología 240826", LocalDate.of(2026, 8, 24), 101, 3, "ana.perez", "Cardiología - Lunes", "CO01.jpeg");
			
			ICU.altaReserva("lgomez", "Cardiología 240826", LocalDate.of(2026, 8, 1),  1656f, 0);
			
			assertNull(ICU.seleccionarReserva("lgomez", "test"));
		}
		
		@Test
			void testSeleccionarReservaPacienteNoExiste() throws Exception {
			IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
			assertThrows(UsuarioNoExisteException.class, () -> {
				ICU.seleccionarReserva("lgomez", "test");
			});
		}
		
		//ConsultarDetalleConsulta
		@Test
			void testConsultarDetalleConsulta() throws Exception {
			IControladorEspecialidad ICE = Fabrica.getInstance().getIControladorEspecialidad();
			ICE.crearEspecialidad("Cardiología", 20);
			ICE.crearEspecialidad("Medicina General", 0);
			
			IControladorClinica ICC = Fabrica.getInstance().getIControladorClinica();
			ICC.altaClinica("Hospital Británico", "Hospital general privado", "Av. Italia 2420", 350, 1200, "https://www.hospitalbritanico.org.uy/", "CL01.jpg");
			
			IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
			ICU.altaMedico("ana.perez", "Ana", "Pérez", "ana.perez@tuclinica.com", "REG1001", Mes.Enero, 15f, "https://www.hospitalbritanico.org.uy/", Arrays.asList("Cardiología", "Medicina General"),"1234","US01.jpeg");
			ICU.altaPaciente("lgomez", "Laura", "Gómez", "laura.gomez@gmail.com", LocalDate.of(1990, 4, 12), "45678901", LocalDate.of(2024, 3, 1), "Sin antecedentes relevantes.", "1234", "US04.jpeg");
			
			IControladorDiaConsulta ICD = Fabrica.getInstance().getIControladorDiaConsulta();
			ICD.altaDiaConsulta("Cardiología - Lunes", "Atención cardiológica semanal", DiaSemana.Lunes, LocalTime.parse("09:00"), "Hospital Británico", "Cardiología", "DC01.jpeg");
			ICD.altaConsulta("Cardiología 240826", LocalDate.of(2026, 8, 24), 101, 3, "ana.perez", "Cardiología - Lunes", "CO01.jpeg");
			
			ICU.altaReserva("lgomez", "Cardiología 240826", LocalDate.of(2026, 8, 1),  1656f, 0);
			ICU.altaDetallesConsulta("ana.perez", "lgomez", "Cardiología 240826", true, "Control cardiológico preventivo", "Sin hallazgos relevantes");
			
			DTReserva reserva = ICU.seleccionarReserva("lgomez", "Cardiología 240826");
			
			DTDetalleConsulta detalle = ICU.consultarDetalleConsulta(reserva);
			assertNotNull(detalle);
			assertEquals(detalle.getDiagnostico(), "Sin hallazgos relevantes");
			assertEquals(detalle.getMotivo(), "Control cardiológico preventivo");
		}
		
		@Test
		void testConsultarDetalleSinDetalle() throws Exception {
			IControladorEspecialidad ICE = Fabrica.getInstance().getIControladorEspecialidad();
			ICE.crearEspecialidad("Cardiología", 20);
			ICE.crearEspecialidad("Medicina General", 0);
			
			IControladorClinica ICC = Fabrica.getInstance().getIControladorClinica();
			ICC.altaClinica("Hospital Británico", "Hospital general privado", "Av. Italia 2420", 350, 1200, "https://www.hospitalbritanico.org.uy/", "CL01.jpg");
			
			IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
			ICU.altaMedico("ana.perez", "Ana", "Pérez", "ana.perez@tuclinica.com", "REG1001", Mes.Enero, 15f, "https://www.hospitalbritanico.org.uy/", Arrays.asList("Cardiología", "Medicina General"),"1234","US01.jpeg");
			ICU.altaPaciente("lgomez", "Laura", "Gómez", "laura.gomez@gmail.com", LocalDate.of(1990, 4, 12), "45678901", LocalDate.of(2024, 3, 1), "Sin antecedentes relevantes.", "1234", "US04.jpeg");
			
			IControladorDiaConsulta ICD = Fabrica.getInstance().getIControladorDiaConsulta();
			ICD.altaDiaConsulta("Cardiología - Lunes", "Atención cardiológica semanal", DiaSemana.Lunes, LocalTime.parse("09:00"), "Hospital Británico", "Cardiología", "DC01.jpeg");
			ICD.altaConsulta("Cardiología 240826", LocalDate.of(2026, 8, 24), 101, 3, "ana.perez", "Cardiología - Lunes", "CO01.jpeg");
			ICU.altaReserva("lgomez", "Cardiología 240826", LocalDate.of(2026, 8, 1),  1656f, 0);
			
			DTReserva reserva = ICU.seleccionarReserva("lgomez", "Cardiología 240826");
			
			assertThrows(NoExisteDetalleConsultaException.class, () -> {
				ICU.consultarDetalleConsulta(reserva);
			});
		}
		
		@Test
			void testConsultarDetalleConsultaReservaNoEncontrada() throws Exception {
			IControladorEspecialidad ICE = Fabrica.getInstance().getIControladorEspecialidad();
			ICE.crearEspecialidad("Cardiología", 20);
			ICE.crearEspecialidad("Medicina General", 0);
			
			IControladorClinica ICC = Fabrica.getInstance().getIControladorClinica();
			ICC.altaClinica("Hospital Británico", "Hospital general privado", "Av. Italia 2420", 350, 1200, "https://www.hospitalbritanico.org.uy/", "CL01.jpg");
			
			IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
			ICU.altaMedico("ana.perez", "Ana", "Pérez", "ana.perez@tuclinica.com", "REG1001", Mes.Enero, 15f, "https://www.hospitalbritanico.org.uy/", Arrays.asList("Cardiología", "Medicina General"),"1234","US01.jpeg");
			ICU.altaPaciente("lgomez", "Laura", "Gómez", "laura.gomez@gmail.com", LocalDate.of(1990, 4, 12), "45678901", LocalDate.of(2024, 3, 1), "Sin antecedentes relevantes.", "1234", "US04.jpeg");
			
			IControladorDiaConsulta ICD = Fabrica.getInstance().getIControladorDiaConsulta();
			ICD.altaDiaConsulta("Cardiología - Lunes", "Atención cardiológica semanal", DiaSemana.Lunes, LocalTime.parse("09:00"), "Hospital Británico", "Cardiología", "DC01.jpeg");
			ICD.altaDiaConsulta("Cardiología - Lunes - Turno 1", "Atención de cardiología en Hospital Británico", DiaSemana.Lunes, LocalTime.parse("08:00"), "Hospital Británico", "Cardiología", "defaultDiaConsulta.jpg");
			
			ICD.altaConsulta("Cardiología 240826", LocalDate.of(2026, 8, 24), 101, 3, "ana.perez", "Cardiología - Lunes", "CO01.jpeg");
			ICD.altaConsulta("Cardiología 121026 10", LocalDate.of(2026, 10, 12), 104, 7, "ana.perez", "Cardiología - Lunes - Turno 1", "CO10.jpeg");
			
			ICU.altaReserva("lgomez", "Cardiología 240826", LocalDate.of(2026, 8, 1),  1656f, 0);
			ICU.altaReserva("lgomez", "Cardiología 121026 10", LocalDate.of(2026, 10, 9), 0f, 2026);
			
			DTReserva reservaFalsa = ICU.seleccionarReserva("lgomez", "Cardiología 121026 6");
			assertThrows(NoExisteDetalleConsultaException.class, () -> {
					ICU.consultarDetalleConsulta(reservaFalsa);
			});
		}
		
		@Test
			void testConsultarDetalleConsultaReservaNoEncontradaNull() throws Exception {
			IControladorEspecialidad ICE = Fabrica.getInstance().getIControladorEspecialidad();
			ICE.crearEspecialidad("Cardiología", 20);
			ICE.crearEspecialidad("Medicina General", 0);
			
			IControladorClinica ICC = Fabrica.getInstance().getIControladorClinica();
			ICC.altaClinica("Hospital Británico", "Hospital general privado", "Av. Italia 2420", 350, 1200, "https://www.hospitalbritanico.org.uy/", "CL01.jpg");
			
			IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
			ICU.altaMedico("ana.perez", "Ana", "Pérez", "ana.perez@tuclinica.com", "REG1001", Mes.Enero, 15f, "https://www.hospitalbritanico.org.uy/", Arrays.asList("Cardiología", "Medicina General"),"1234","US01.jpeg");
			ICU.altaPaciente("lgomez", "Laura", "Gómez", "laura.gomez@gmail.com", LocalDate.of(1990, 4, 12), "45678901", LocalDate.of(2024, 3, 1), "Sin antecedentes relevantes.", "1234", "US04.jpeg");
			
			IControladorDiaConsulta ICD = Fabrica.getInstance().getIControladorDiaConsulta();
			ICD.altaDiaConsulta("Cardiología - Lunes", "Atención cardiológica semanal", DiaSemana.Lunes, LocalTime.parse("09:00"), "Hospital Británico", "Cardiología", "DC01.jpeg");
			ICD.altaConsulta("Cardiología 240826", LocalDate.of(2026, 8, 24), 101, 3, "ana.perez", "Cardiología - Lunes", "CO01.jpeg");
			ICU.altaReserva("lgomez", "Cardiología 240826", LocalDate.of(2026, 8, 1),  1656f, 0);
			
			DTReserva reservaFalsa = null;
			assertThrows(NoExisteDetalleConsultaException.class, () -> {
					ICU.consultarDetalleConsulta(reservaFalsa);
			});
		}
		
		//ListarConsultasAsistidas
		@Test
			void testListarConsultasAsistidasSinConsultas() throws Exception {
			IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
			ICU.altaPaciente("lgomez", "Laura", "Gómez", "laura.gomez@gmail.com", LocalDate.of(1990, 4, 12), "45678901", LocalDate.of(2024, 3, 1), "Sin antecedentes relevantes.", "1234", "US04.jpeg");
			
			List<DTConsulta> consultas = ICU.listarConsultasAsistidas("lgomez");
			
			assertNotNull(consultas);
			assertTrue(consultas.isEmpty());
		}
		
		@Test
		void testListarConsultasAsistidasConAsistencia() throws Exception {
			IControladorEspecialidad ICE = Fabrica.getInstance().getIControladorEspecialidad();
			ICE.crearEspecialidad("Cardiología", 20);
			ICE.crearEspecialidad("Medicina General", 0);
			
			IControladorClinica ICC = Fabrica.getInstance().getIControladorClinica();
			ICC.altaClinica("Hospital Británico", "Hospital general privado", "Av. Italia 2420", 350, 1200, "https://www.hospitalbritanico.org.uy/", "CL01.jpg");
			
			IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
			ICU.altaMedico("ana.perez", "Ana", "Pérez", "ana.perez@tuclinica.com", "REG1001", Mes.Enero, 15f, "https://www.hospitalbritanico.org.uy/", Arrays.asList("Cardiología", "Medicina General"),"1234","US01.jpeg");
			ICU.altaPaciente("lgomez", "Laura", "Gómez", "laura.gomez@gmail.com", LocalDate.of(1990, 4, 12), "45678901", LocalDate.of(2024, 3, 1), "Sin antecedentes relevantes.", "1234", "US04.jpeg");
			
			IControladorDiaConsulta ICD = Fabrica.getInstance().getIControladorDiaConsulta();
			ICD.altaDiaConsulta("Cardiología - Lunes", "Atención cardiológica semanal", DiaSemana.Lunes, LocalTime.parse("09:00"), "Hospital Británico", "Cardiología", "DC01.jpeg");
			ICD.altaConsulta("Cardiología 240826", LocalDate.of(2026, 8, 24), 101, 3, "ana.perez", "Cardiología - Lunes", "CO01.jpeg");
			ICU.altaReserva("lgomez", "Cardiología 240826", LocalDate.of(2026, 8, 1),  1656f, 0);
			
			ICU.altaDetallesConsulta("ana.perez", "lgomez", "Cardiología 240826", true, "Control", "Fuerte como un toro");
			
			List<DTConsulta> consultas = ICU.listarConsultasAsistidas("lgomez");
			assertEquals(1, consultas.size());
			assertEquals("Cardiología 240826", consultas.get(0).getNombre());
		}
		
		@Test
			void testListarConsultasAsistidasNoAsistio() throws Exception {
			IControladorEspecialidad ICE = Fabrica.getInstance().getIControladorEspecialidad();
			ICE.crearEspecialidad("Cardiología", 20);
			ICE.crearEspecialidad("Medicina General", 0);
			
			IControladorClinica ICC = Fabrica.getInstance().getIControladorClinica();
			ICC.altaClinica("Hospital Británico", "Hospital general privado", "Av. Italia 2420", 350, 1200, "https://www.hospitalbritanico.org.uy/", "CL01.jpg");
			
			IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
			ICU.altaMedico("ana.perez", "Ana", "Pérez", "ana.perez@tuclinica.com", "REG1001", Mes.Enero, 15f, "https://www.hospitalbritanico.org.uy/", Arrays.asList("Cardiología", "Medicina General"),"1234","US01.jpeg");
			ICU.altaPaciente("lgomez", "Laura", "Gómez", "laura.gomez@gmail.com", LocalDate.of(1990, 4, 12), "45678901", LocalDate.of(2024, 3, 1), "Sin antecedentes relevantes.", "1234", "US04.jpeg");
			
			IControladorDiaConsulta ICD = Fabrica.getInstance().getIControladorDiaConsulta();
			ICD.altaDiaConsulta("Cardiología - Lunes", "Atención cardiológica semanal", DiaSemana.Lunes, LocalTime.parse("09:00"), "Hospital Británico", "Cardiología", "DC01.jpeg");
			ICD.altaConsulta("Cardiología 240826", LocalDate.of(2026, 8, 24), 101, 3, "ana.perez", "Cardiología - Lunes", "CO01.jpeg");
			ICU.altaReserva("lgomez", "Cardiología 240826", LocalDate.of(2026, 8, 1),  1656f, 0);
			
			ICU.altaDetallesConsulta("ana.perez", "lgomez", "Cardiología 240826", false, "Control", "Fuerte como un toro");
			
			List<DTConsulta> consultas = ICU.listarConsultasAsistidas("lgomez");
			
			assertTrue(consultas.isEmpty());
		}
		
		@Test
			void testListarConsultasPacienteNoExiste() throws Exception {
			IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
			assertThrows(UsuarioNoExisteException.class, () -> {
				ICU.listarConsultasAsistidas("lgomez");
			});
		}
		
		//SeleccionarConsultasAsistida
		@Test
			void testSeleccionarConsultaAsistida() throws Exception {
			IControladorEspecialidad ICE = Fabrica.getInstance().getIControladorEspecialidad();
			ICE.crearEspecialidad("Cardiología", 20);
			ICE.crearEspecialidad("Medicina General", 0);
			
			IControladorClinica ICC = Fabrica.getInstance().getIControladorClinica();
			ICC.altaClinica("Hospital Británico", "Hospital general privado", "Av. Italia 2420", 350, 1200, "https://www.hospitalbritanico.org.uy/", "CL01.jpg");
			
			IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
			ICU.altaMedico("ana.perez", "Ana", "Pérez", "ana.perez@tuclinica.com", "REG1001", Mes.Enero, 15f, "https://www.hospitalbritanico.org.uy/", Arrays.asList("Cardiología", "Medicina General"),"1234","US01.jpeg");
			ICU.altaPaciente("lgomez", "Laura", "Gómez", "laura.gomez@gmail.com", LocalDate.of(1990, 4, 12), "45678901", LocalDate.of(2024, 3, 1), "Sin antecedentes relevantes.", "1234", "US04.jpeg");
			
			IControladorDiaConsulta ICD = Fabrica.getInstance().getIControladorDiaConsulta();
			ICD.altaDiaConsulta("Cardiología - Lunes", "Atención cardiológica semanal", DiaSemana.Lunes, LocalTime.parse("09:00"), "Hospital Británico", "Cardiología", "DC01.jpeg");
			ICD.altaConsulta("Cardiología 240826", LocalDate.of(2026, 8, 24), 101, 3, "ana.perez", "Cardiología - Lunes", "CO01.jpeg");
			ICU.altaReserva("lgomez", "Cardiología 240826", LocalDate.of(2026, 8, 1),  1656f, 0);
			
			ICU.altaDetallesConsulta("ana.perez", "lgomez", "Cardiología 240826", true, "Control", "Fuerte como un toro");
			
			DTConsulta consulta = ICU.seleccionarConsultaAsistida("lgomez", "Cardiología 240826");
			
			assertNotNull(consulta);
			assertEquals("Cardiología 240826", consulta.getNombre());
		}
		
		@Test
			void testSeleccionarConsultaAsistidaNoAsisito() throws Exception {
			IControladorEspecialidad ICE = Fabrica.getInstance().getIControladorEspecialidad();
			ICE.crearEspecialidad("Cardiología", 20);
			ICE.crearEspecialidad("Medicina General", 0);
			
			IControladorClinica ICC = Fabrica.getInstance().getIControladorClinica();
			ICC.altaClinica("Hospital Británico", "Hospital general privado", "Av. Italia 2420", 350, 1200, "https://www.hospitalbritanico.org.uy/", "CL01.jpg");
			
			IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
			ICU.altaMedico("ana.perez", "Ana", "Pérez", "ana.perez@tuclinica.com", "REG1001", Mes.Enero, 15f, "https://www.hospitalbritanico.org.uy/", Arrays.asList("Cardiología", "Medicina General"),"1234","US01.jpeg");
			ICU.altaPaciente("lgomez", "Laura", "Gómez", "laura.gomez@gmail.com", LocalDate.of(1990, 4, 12), "45678901", LocalDate.of(2024, 3, 1), "Sin antecedentes relevantes.", "1234", "US04.jpeg");
			
			IControladorDiaConsulta ICD = Fabrica.getInstance().getIControladorDiaConsulta();
			ICD.altaDiaConsulta("Cardiología - Lunes", "Atención cardiológica semanal", DiaSemana.Lunes, LocalTime.parse("09:00"), "Hospital Británico", "Cardiología", "DC01.jpeg");
			ICD.altaConsulta("Cardiología 240826", LocalDate.of(2026, 8, 24), 101, 3, "ana.perez", "Cardiología - Lunes", "CO01.jpeg");
			ICU.altaReserva("lgomez", "Cardiología 240826", LocalDate.of(2026, 8, 1),  1656f, 0);
			
			ICU.altaDetallesConsulta("ana.perez", "lgomez", "Cardiología 240826", false, "Control", "Fuerte como un toro");
			
			DTConsulta consulta = ICU.seleccionarConsultaAsistida("lgomez", "Cardiología 240826");
			
			assertNull(consulta);
		}
		
		@Test
			void testSeleccionarConsultaPacienteNoExiste() throws Exception {
			IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
			assertThrows(UsuarioNoExisteException.class, () -> {
				ICU.seleccionarConsultaAsistida("lgomez", "Cardiología 240826");
			});
		}
		
		//ListarMedicamentos
		@Test
			void testListarMedicamentosSinMedicamentos() throws Exception {
			IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
			ICU.altaPaciente("lgomez", "Laura", "Gómez", "laura.gomez@gmail.com", LocalDate.of(1990, 4, 12), "45678901", LocalDate.of(2024, 3, 1), "Sin antecedentes relevantes.", "1234", "US04.jpeg");
			List<DTMedicamento> medicamentos = ICU.listarMedicamentos("lgomez");
			
			assertNotNull(medicamentos);
			assertTrue(medicamentos.isEmpty());
		}
		
		@Test
			void testListarMedicamentosConReceta() throws Exception {
			IControladorEspecialidad ICE = Fabrica.getInstance().getIControladorEspecialidad();
			ICE.crearEspecialidad("Cardiología", 20);
			ICE.crearEspecialidad("Medicina General", 0);
			
			IControladorClinica ICC = Fabrica.getInstance().getIControladorClinica();
			ICC.altaClinica("Hospital Británico", "Hospital general privado", "Av. Italia 2420", 350, 1200, "https://www.hospitalbritanico.org.uy/", "CL01.jpg");
			
			IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
			ICU.altaMedico("ana.perez", "Ana", "Pérez", "ana.perez@tuclinica.com", "REG1001", Mes.Enero, 15f, "https://www.hospitalbritanico.org.uy/", Arrays.asList("Cardiología", "Medicina General"),"1234","US01.jpeg");
			ICU.altaPaciente("lgomez", "Laura", "Gómez", "laura.gomez@gmail.com", LocalDate.of(1990, 4, 12), "45678901", LocalDate.of(2024, 3, 1), "Sin antecedentes relevantes.", "1234", "US04.jpeg");
			
			IControladorDiaConsulta ICD = Fabrica.getInstance().getIControladorDiaConsulta();
			ICD.altaDiaConsulta("Cardiología - Lunes", "Atención cardiológica semanal", DiaSemana.Lunes, LocalTime.parse("09:00"), "Hospital Británico", "Cardiología", "DC01.jpeg");
			ICD.altaConsulta("Cardiología 240826", LocalDate.of(2026, 8, 24), 101, 3, "ana.perez", "Cardiología - Lunes", "CO01.jpeg");
			ICU.altaReserva("lgomez", "Cardiología 240826", LocalDate.of(2026, 8, 1),  1656f, 0);
			
			ICU.altaDetallesConsulta("ana.perez", "lgomez", "Cardiología 240826", true, "Control", "Fuerte como un toro");
			
			ICU.recetarMedicamento("ana.perez", "lgomez", "Cardiología 240826", "Perifar", "Cada 24 horas");
			
			List<DTMedicamento> medicamentos = ICU.listarMedicamentos("lgomez");
			
			assertEquals(1, medicamentos.size());
			assertEquals("Perifar", medicamentos.get(0).getNombre());
		}
		
		@Test
			void testListarMedicamentosPacienteNoExiste() throws Exception {
			IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
			assertThrows(UsuarioNoExisteException.class, () -> {
				ICU.listarMedicamentos("lgomez");
			});
		}
		
		//ListarBeneficiosAnualesConTickets
		@Test
			void testListarBeneficiosConTickets() throws Exception {
			IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
		    ICU.altaPaciente("lgomez", "Laura", "Gómez", "laura.gomez@gmail.com", LocalDate.of(1990, 4, 12), "45678901", LocalDate.of(2024, 3, 1), "Sin antecedentes relevantes.", "1234", "US04.jpeg");
		    
		    ICU.altaBeneficioAnual("lgomez", 2026, 3, 4);
		    
		    List<DTBeneficioAnual> beneficios = ICU.listarBeneficiosConTickets("lgomez");
		    
		    assertEquals(1, beneficios.size());
		    assertEquals(2026, beneficios.get(0).getAnio());
		}
			
			
		@Test
			void testListarBeneficiosConTicketsSinTickets() throws Exception {
			IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
		    ICU.altaPaciente("lgomez", "Laura", "Gómez", "laura.gomez@gmail.com", LocalDate.of(1990, 4, 12), "45678901", LocalDate.of(2024, 3, 1), "Sin antecedentes relevantes.", "1234", "US04.jpeg");
		    
		    ICU.altaBeneficioAnual("lgomez", 2026, 3, 0);
		    
		    assertTrue(ICU.listarBeneficiosConTickets("lgomez").isEmpty());
		}
		
		
		@Test
		void testListarBeneficiosConTicketsSinBeneficios() throws Exception {
			IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
		    ICU.altaPaciente("lgomez", "Laura", "Gómez", "laura.gomez@gmail.com", LocalDate.of(1990, 4, 12), "45678901", LocalDate.of(2024, 3, 1), "Sin antecedentes relevantes.", "1234", "US04.jpeg");
		    
		    assertTrue(ICU.listarBeneficiosConTickets("lgomez").isEmpty());
		}
		
		@Test
			void testListarBeneficiosConTicketsPacienteNoExiste() throws Exception {
			IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
			assertThrows(UsuarioNoExisteException.class, () -> {
				ICU.listarBeneficiosConTickets("lgomez");
			});
		}
		
		//RecetarMedicamento
		@Test
			void testRecetarMedicamentoMedicoNoExiste() throws Exception {
			IControladorEspecialidad ICE = Fabrica.getInstance().getIControladorEspecialidad();
			ICE.crearEspecialidad("Cardiología", 20);
			ICE.crearEspecialidad("Medicina General", 0);
			
			IControladorClinica ICC = Fabrica.getInstance().getIControladorClinica();
			ICC.altaClinica("Hospital Británico", "Hospital general privado", "Av. Italia 2420", 350, 1200, "https://www.hospitalbritanico.org.uy/", "CL01.jpg");
			
			IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
			ICU.altaPaciente("lgomez", "Laura", "Gómez", "laura.gomez@gmail.com", LocalDate.of(1990, 4, 12), "45678901", LocalDate.of(2024, 3, 1), "Sin antecedentes relevantes.", "1234", "US04.jpeg");
			ICU.altaMedico("ana.perez", "Ana", "Pérez", "ana.perez@tuclinica.com", "REG1001", Mes.Enero, 15f, "https://www.hospitalbritanico.org.uy/", Arrays.asList("Cardiología", "Medicina General"),"1234","US01.jpeg");
			
			IControladorDiaConsulta ICD = Fabrica.getInstance().getIControladorDiaConsulta();
			ICD.altaDiaConsulta("Cardiología - Lunes", "Atención cardiológica semanal", DiaSemana.Lunes, LocalTime.parse("09:00"), "Hospital Británico", "Cardiología", "DC01.jpeg");
			ICD.altaConsulta("Cardiología 240826", LocalDate.of(2026, 8, 24), 101, 3, "ana.perez", "Cardiología - Lunes", "CO01.jpeg");
			ICU.altaReserva("lgomez", "Cardiología 240826", LocalDate.of(2026, 8, 1),  1656f, 0);
			
			ICU.altaDetallesConsulta("ana.perez", "lgomez", "Cardiología 240826", true, "Control", "Fuerte como un toro");
		
			assertThrows(UsuarioNoExisteException.class, () -> {
				ICU.recetarMedicamento("noExiste", "lgomez", "Cardiología 240826", "Perifar", "Cada 24 horas");	
			});			
		}
		
		@Test
			void testecetarMedicamentoSinDetalle() throws Exception {
			IControladorEspecialidad ICE = Fabrica.getInstance().getIControladorEspecialidad();
			ICE.crearEspecialidad("Cardiología", 20);
			ICE.crearEspecialidad("Medicina General", 0);
			
			IControladorClinica ICC = Fabrica.getInstance().getIControladorClinica();
			ICC.altaClinica("Hospital Británico", "Hospital general privado", "Av. Italia 2420", 350, 1200, "https://www.hospitalbritanico.org.uy/", "CL01.jpg");
			
			IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
			ICU.altaPaciente("lgomez", "Laura", "Gómez", "laura.gomez@gmail.com", LocalDate.of(1990, 4, 12), "45678901", LocalDate.of(2024, 3, 1), "Sin antecedentes relevantes.", "1234", "US04.jpeg");
			ICU.altaMedico("ana.perez", "Ana", "Pérez", "ana.perez@tuclinica.com", "REG1001", Mes.Enero, 15f, "https://www.hospitalbritanico.org.uy/", Arrays.asList("Cardiología", "Medicina General"),"1234","US01.jpeg");
			
			IControladorDiaConsulta ICD = Fabrica.getInstance().getIControladorDiaConsulta();
			ICD.altaDiaConsulta("Cardiología - Lunes", "Atención cardiológica semanal", DiaSemana.Lunes, LocalTime.parse("09:00"), "Hospital Británico", "Cardiología", "DC01.jpeg");
			ICD.altaConsulta("Cardiología 240826", LocalDate.of(2026, 8, 24), 101, 3, "ana.perez", "Cardiología - Lunes", "CO01.jpeg");
			ICU.altaReserva("lgomez", "Cardiología 240826", LocalDate.of(2026, 8, 1),  1656f, 0);
			
			assertThrows(NoExisteDetalleConsultaException.class, () -> {
				ICU.recetarMedicamento("ana.perez", "lgomez", "Cardiología 240826", "Perifar", "Cada 24 horas");
			});
		}
		
		@Test
			void testRecetarMedicamentoNoAsistio() throws Exception {
			IControladorEspecialidad ICE = Fabrica.getInstance().getIControladorEspecialidad();
			ICE.crearEspecialidad("Cardiología", 20);
			ICE.crearEspecialidad("Medicina General", 0);
			
			IControladorClinica ICC = Fabrica.getInstance().getIControladorClinica();
			ICC.altaClinica("Hospital Británico", "Hospital general privado", "Av. Italia 2420", 350, 1200, "https://www.hospitalbritanico.org.uy/", "CL01.jpg");
			
			IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
			ICU.altaPaciente("lgomez", "Laura", "Gómez", "laura.gomez@gmail.com", LocalDate.of(1990, 4, 12), "45678901", LocalDate.of(2024, 3, 1), "Sin antecedentes relevantes.", "1234", "US04.jpeg");
			ICU.altaMedico("ana.perez", "Ana", "Pérez", "ana.perez@tuclinica.com", "REG1001", Mes.Enero, 15f, "https://www.hospitalbritanico.org.uy/", Arrays.asList("Cardiología", "Medicina General"),"1234","US01.jpeg");
			
			IControladorDiaConsulta ICD = Fabrica.getInstance().getIControladorDiaConsulta();
			ICD.altaDiaConsulta("Cardiología - Lunes", "Atención cardiológica semanal", DiaSemana.Lunes, LocalTime.parse("09:00"), "Hospital Británico", "Cardiología", "DC01.jpeg");
			ICD.altaConsulta("Cardiología 240826", LocalDate.of(2026, 8, 24), 101, 3, "ana.perez", "Cardiología - Lunes", "CO01.jpeg");
			ICU.altaReserva("lgomez", "Cardiología 240826", LocalDate.of(2026, 8, 1),  1656f, 0);
			
			ICU.altaDetallesConsulta("ana.perez", "lgomez", "Cardiología 240826", false, "Control", "Fuerte como un toro");
			
			assertThrows(ElPacienteNoAsistioException.class, () -> {
				ICU.recetarMedicamento("ana.perez", "lgomez", "Cardiología 240826", "Perifar", "Cada 24 horas");
			});
		}
		
		@Test
			void testRecetarMedicamentoOk() throws Exception {
			IControladorEspecialidad ICE = Fabrica.getInstance().getIControladorEspecialidad();
			ICE.crearEspecialidad("Cardiología", 20);
			ICE.crearEspecialidad("Medicina General", 0);
			
			IControladorClinica ICC = Fabrica.getInstance().getIControladorClinica();
			ICC.altaClinica("Hospital Británico", "Hospital general privado", "Av. Italia 2420", 350, 1200, "https://www.hospitalbritanico.org.uy/", "CL01.jpg");
			
			IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
			ICU.altaPaciente("lgomez", "Laura", "Gómez", "laura.gomez@gmail.com", LocalDate.of(1990, 4, 12), "45678901", LocalDate.of(2024, 3, 1), "Sin antecedentes relevantes.", "1234", "US04.jpeg");
			ICU.altaMedico("ana.perez", "Ana", "Pérez", "ana.perez@tuclinica.com", "REG1001", Mes.Enero, 15f, "https://www.hospitalbritanico.org.uy/", Arrays.asList("Cardiología", "Medicina General"),"1234","US01.jpeg");
			
			IControladorDiaConsulta ICD = Fabrica.getInstance().getIControladorDiaConsulta();
			ICD.altaDiaConsulta("Cardiología - Lunes", "Atención cardiológica semanal", DiaSemana.Lunes, LocalTime.parse("09:00"), "Hospital Británico", "Cardiología", "DC01.jpeg");
			ICD.altaConsulta("Cardiología 240826", LocalDate.of(2026, 8, 24), 101, 3, "ana.perez", "Cardiología - Lunes", "CO01.jpeg");
			ICU.altaReserva("lgomez", "Cardiología 240826", LocalDate.of(2026, 8, 1),  1656f, 0);
			
			ICU.altaDetallesConsulta("ana.perez", "lgomez", "Cardiología 240826", true, "Control", "Fuerte como un toro");
			
			ICU.recetarMedicamento("ana.perez", "lgomez", "Cardiología 240826", "Perifar", "Cada 24 horas");
			
			assertEquals(1, ICU.listarMedicamentos("lgomez").size());
		}
		
		//SolicitarMedicamentosADomicilio
		@Test
			void testSolicitarMedicamentosADomicilioFechaPasada() throws Exception {
			IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
			assertThrows(FechaDebeSerPosteriorException.class, () -> {
				ICU.solicitarMedicamentoADomicilio("lgomez", 1, LocalDate.now().minusDays(1), "Mi casa", 0);
			});
		}
		
		@Test
		void testSolicitarMedicamentosADomicilioPacienteNoExiste() throws Exception {
			IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
			assertThrows(UsuarioNoExisteException.class, () -> {
				ICU.solicitarMedicamentoADomicilio("lgomez", 1, LocalDate.now(), "Mi casa", 0);
			});
		}
		
		@Test
		void testSolicitarMedicamentosADomicilioSinBeneficio() throws Exception {
			IControladorEspecialidad ICE = Fabrica.getInstance().getIControladorEspecialidad();
			ICE.crearEspecialidad("Cardiología", 20);
			ICE.crearEspecialidad("Medicina General", 0);
			
			IControladorClinica ICC = Fabrica.getInstance().getIControladorClinica();
			ICC.altaClinica("Hospital Británico", "Hospital general privado", "Av. Italia 2420", 350, 1200, "https://www.hospitalbritanico.org.uy/", "CL01.jpg");
			
			IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
			ICU.altaMedico("ana.perez", "Ana", "Pérez", "ana.perez@tuclinica.com", "REG1001", Mes.Enero, 15f, "https://www.hospitalbritanico.org.uy/", Arrays.asList("Cardiología", "Medicina General"),"1234","US01.jpeg");
			ICU.altaPaciente("lgomez", "Laura", "Gómez", "laura.gomez@gmail.com", LocalDate.of(1990, 4, 12), "45678901", LocalDate.of(2024, 3, 1), "Sin antecedentes relevantes.", "1234", "US04.jpeg");
			
			IControladorDiaConsulta ICD = Fabrica.getInstance().getIControladorDiaConsulta();
			ICD.altaDiaConsulta("Cardiología - Lunes", "Atención cardiológica semanal", DiaSemana.Lunes, LocalTime.parse("09:00"), "Hospital Británico", "Cardiología", "DC01.jpeg");
			ICD.altaConsulta("Cardiología 240826", LocalDate.of(2026, 8, 24), 101, 3, "ana.perez", "Cardiología - Lunes", "CO01.jpeg");
			ICU.altaReserva("lgomez", "Cardiología 240826", LocalDate.of(2026, 8, 1),  1656f, 0);
			
			ICU.altaDetallesConsulta("ana.perez", "lgomez", "Cardiología 240826", true, "Control", "Fuerte como un toro");
			ICU.recetarMedicamento("ana.perez", "lgomez", "Cardiología 240826", "Perifar", "Cada 24 horas");
			
			assertThrows(SinBeneficioAnualException.class, () -> {
				ICU.solicitarMedicamentoADomicilio("lgomez", 0, LocalDate.now(), "Mi casa", 2026);
			});
		}
		
		@Test
		void testSolicitarMedicamentosADomicilioUsandoBeneficio() throws Exception {
			IControladorEspecialidad ICE = Fabrica.getInstance().getIControladorEspecialidad();
			ICE.crearEspecialidad("Cardiología", 20);
			ICE.crearEspecialidad("Medicina General", 0);
			
			IControladorClinica ICC = Fabrica.getInstance().getIControladorClinica();
			ICC.altaClinica("Hospital Británico", "Hospital general privado", "Av. Italia 2420", 350, 1200, "https://www.hospitalbritanico.org.uy/", "CL01.jpg");
			
			IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
			ICU.altaMedico("ana.perez", "Ana", "Pérez", "ana.perez@tuclinica.com", "REG1001", Mes.Enero, 15f, "https://www.hospitalbritanico.org.uy/", Arrays.asList("Cardiología", "Medicina General"),"1234","US01.jpeg");
			ICU.altaPaciente("lgomez", "Laura", "Gómez", "laura.gomez@gmail.com", LocalDate.of(1990, 4, 12), "45678901", LocalDate.of(2024, 3, 1), "Sin antecedentes relevantes.", "1234", "US04.jpeg");
			ICU.altaBeneficioAnual("lgomez", 2026, 3, 4);
			
			IControladorDiaConsulta ICD = Fabrica.getInstance().getIControladorDiaConsulta();
			ICD.altaDiaConsulta("Cardiología - Lunes", "Atención cardiológica semanal", DiaSemana.Lunes, LocalTime.parse("09:00"), "Hospital Británico", "Cardiología", "DC01.jpeg");
			ICD.altaConsulta("Cardiología 240826", LocalDate.of(2026, 8, 24), 101, 3, "ana.perez", "Cardiología - Lunes", "CO01.jpeg");
			ICU.altaReserva("lgomez", "Cardiología 240826", LocalDate.of(2026, 8, 1),  1656f, 0);
			
			ICU.altaDetallesConsulta("ana.perez", "lgomez", "Cardiología 240826", true, "Control", "Fuerte como un toro");
			ICU.recetarMedicamento("ana.perez", "lgomez", "Cardiología 240826", "Perifar", "Cada 24 horas");
			
			assertDoesNotThrow(() -> 
				ICU.solicitarMedicamentoADomicilio("lgomez", 0, LocalDate.now(), "Mi casa", 2026));
		}
		
		//GetDatosCertificado
		@Test
			void testGetDatosCertificado() throws Exception {
			IControladorEspecialidad ICE = Fabrica.getInstance().getIControladorEspecialidad();
			ICE.crearEspecialidad("Cardiología", 20);
			ICE.crearEspecialidad("Medicina General", 0);
			
			IControladorClinica ICC = Fabrica.getInstance().getIControladorClinica();
			ICC.altaClinica("Hospital Británico", "Hospital general privado", "Av. Italia 2420", 350, 1200, "https://www.hospitalbritanico.org.uy/", "CL01.jpg");
			
			IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
			ICU.altaMedico("ana.perez", "Ana", "Pérez", "ana.perez@tuclinica.com", "REG1001", Mes.Enero, 15f, "https://www.hospitalbritanico.org.uy/", Arrays.asList("Cardiología", "Medicina General"),"1234","US01.jpeg");
			ICU.altaPaciente("lgomez", "Laura", "Gómez", "laura.gomez@gmail.com", LocalDate.of(1990, 4, 12), "45678901", LocalDate.of(2024, 3, 1), "Sin antecedentes relevantes.", "1234", "US04.jpeg");
			
			IControladorDiaConsulta ICD = Fabrica.getInstance().getIControladorDiaConsulta();
			ICD.altaDiaConsulta("Cardiología - Lunes", "Atención cardiológica semanal", DiaSemana.Lunes, LocalTime.parse("09:00"), "Hospital Británico", "Cardiología", "DC01.jpeg");
			ICD.altaConsulta("Cardiología 240826", LocalDate.of(2026, 8, 24), 101, 3, "ana.perez", "Cardiología - Lunes", "CO01.jpeg");
			ICU.altaReserva("lgomez", "Cardiología 240826", LocalDate.of(2026, 8, 1),  1656f, 0);
			
			ICU.altaDetallesConsulta("ana.perez", "lgomez", "Cardiología 240826", true, "Control", "Fuerte como un toro");
			
			DTCertificado certificado = ICU.getDatosCertificado("lgomez", "Cardiología 240826");
			
			assertNotNull(certificado);
			assertEquals("Laura Gómez", certificado.getNombrePaciente());
			assertEquals("2026-08-24", certificado.getFecha());
			assertEquals("09:00", certificado.getHora());
			assertEquals("Hospital Británico", certificado.getClinica());
		}
		
		@Test
		void testGetDatosCertificadoPacienteNoExiste() throws Exception {
			IControladorEspecialidad ICE = Fabrica.getInstance().getIControladorEspecialidad();
			ICE.crearEspecialidad("Cardiología", 20);
			ICE.crearEspecialidad("Medicina General", 0);
			
			IControladorClinica ICC = Fabrica.getInstance().getIControladorClinica();
			ICC.altaClinica("Hospital Británico", "Hospital general privado", "Av. Italia 2420", 350, 1200, "https://www.hospitalbritanico.org.uy/", "CL01.jpg");
			
			IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
			ICU.altaMedico("ana.perez", "Ana", "Pérez", "ana.perez@tuclinica.com", "REG1001", Mes.Enero, 15f, "https://www.hospitalbritanico.org.uy/", Arrays.asList("Cardiología", "Medicina General"),"1234","US01.jpeg");
			
			IControladorDiaConsulta ICD = Fabrica.getInstance().getIControladorDiaConsulta();
			ICD.altaDiaConsulta("Cardiología - Lunes", "Atención cardiológica semanal", DiaSemana.Lunes, LocalTime.parse("09:00"), "Hospital Británico", "Cardiología", "DC01.jpeg");
			ICD.altaConsulta("Cardiología 240826", LocalDate.of(2026, 8, 24), 101, 3, "ana.perez", "Cardiología - Lunes", "CO01.jpeg");
			assertThrows(UsuarioNoExisteException.class, () -> {
				ICU.getDatosCertificado("lgomez", "Cardiología 240826");
			});
		}
		@Test
		void devuelveRegistroLicenciaYSitioWebDelMedico() {
		    datatypes.Mes licencia = datatypes.Mes.values()[0];

		    Medico medico = new Medico(
		            "medico.test", "Ana", "Pérez", "medico@example.com",
		            "REGTEST", licencia, 0, "https://example.com",
		            java.util.List.of(), "prueba123", null);

		    assertEquals("REGTEST", medico.getNroRegistro());
		    assertEquals(licencia, medico.getLicencia());
		    assertEquals("https://example.com", medico.getSitioWeb());
		}
}



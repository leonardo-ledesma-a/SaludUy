package logica;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Arrays;
import java.util.List;

import datatypes.DTUsuario;
import datatypes.DiaSemana;
import datatypes.DTMedico;
import datatypes.DTReserva;
import datatypes.Mes;
import excepciones.UsuarioRepetidoException;
import excepciones.EspecialidadRepetidaException;
import excepciones.PacienteYaTieneReservaException;
import excepciones.DiaConsultaRepetidoException;
import excepciones.ConsultaRepetidaException;
import excepciones.ClinicaRepetidaException;
import excepciones.MedicoNoTieneEspecialidadException;
import excepciones.FechaNoCoincideException;
import excepciones.PacienteYaTieneReservaException;
import excepciones.SinCuposDisponiblesException;

class ControladorUsuarioTest {
	
	@BeforeEach
	void setUp() {
		HandlerUsuario.getInstance().limpiarInstancia();
		HandlerDiaConsulta.getInstance().limpiarInstancia();
		HandlerClinica.getInstance().limpiarInstancia();
		HandlerEspecialidades.getInstance().limpiarInstancia();
	}
	
	//ALTA PACIENTE
	@Test
		void testAltaPaciente() throws UsuarioRepetidoException {
			IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
			ICU.altaPaciente("lgomez", "Laura", "Gómez", "laura.gomez@gmail.com", LocalDate.of(1990, 4, 12), "45678901", LocalDate.of(2024, 3, 1), "Sin antecedentes relevantes.");
			DTUsuario dtu = ICU.seleccionarUsuario("lgomez");
			assertNotNull(dtu);
			assertEquals("lgomez", dtu.getNickname());
			assertEquals("Laura", dtu.getNombre());
			assertEquals("Gómez", dtu.getApellido());
			assertEquals("laura.gomez@gmail.com", dtu.getCorreo());
		}
	
	@Test
		void testAltaPacienteNicknameRepetido() throws UsuarioRepetidoException {
		IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
		ICU.altaPaciente("lgomez", "Laura", "Gómez", "laura.gomez@gmail.com", LocalDate.of(1990, 4, 12), "45678901", LocalDate.of(2024, 3, 1), "Sin antecedentes relevantes.");
		assertThrows(UsuarioRepetidoException.class, () -> {
			ICU.altaPaciente("lgomez", "Lucia", "Gómez", "lucia.gomez@gmail.com", LocalDate.of(1990, 4, 12), "45688901", LocalDate.of(2024, 3, 1), "Sin antecedentes relevantes.");
		});
	}
	
	@Test
	void testAltaPacienteCorreoRepetido() throws UsuarioRepetidoException {
		IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
		ICU.altaPaciente("lgonzalez", "Laura", "Gonzalez", "laura.gomez@gmail.com", LocalDate.of(1990, 4, 12), "45678901", LocalDate.of(2024, 3, 1), "Sin antecedentes relevantes.");
		assertThrows(UsuarioRepetidoException.class, () -> {
			ICU.altaPaciente("lgomez", "Laura", "Gómez", "laura.gomez@gmail.com", LocalDate.of(1990, 4, 12), "45678901", LocalDate.of(2024, 3, 1), "Sin antecedentes relevantes.");
		});
	}
	
	@Test
	void testAltaPacienteNicknameYCorreoRepetido() throws UsuarioRepetidoException {
		IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
		ICU.altaPaciente("lgomez", "Laura", "Gómez", "laura.gomez@gmail.com", LocalDate.of(1990, 4, 12), "45678901", LocalDate.of(2024, 3, 1), "Sin antecedentes relevantes.");
		assertThrows(UsuarioRepetidoException.class, () -> {
			ICU.altaPaciente("lgomez", "Laura", "Gómez", "laura.gomez@gmail.com", LocalDate.of(1990, 4, 12), "45678901", LocalDate.of(2024, 3, 1), "Sin antecedentes relevantes.");
		});
	}
	
	//ALTA MEDICO
	@Test
		void testAltaMedico() throws UsuarioRepetidoException, EspecialidadRepetidaException {
			IControladorEspecialidad ICE = Fabrica.getInstance().getIControladorEspecialidad();
			ICE.crearEspecialidad("Cardiología", 20);
			ICE.crearEspecialidad("Medicina General", 0);
			
			IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
			ICU.altaMedico("ana.perez", "Ana", "Pérez", "ana.perez@tuclinica.com", "REG1001", Mes.Enero, 15f, "https://www.hospitalbritanico.org.uy/", Arrays.asList("Cardiología", "Medicina General"));
			DTUsuario dtu = ICU.seleccionarUsuario("ana.perez");
			assertNotNull(dtu);
			assertEquals("ana.perez", dtu.getNickname());
			assertEquals("Ana", dtu.getNombre());
			assertEquals("Pérez", dtu.getApellido());
			assertEquals("ana.perez@tuclinica.com", dtu.getCorreo());
		}
	
	@Test
		void testAltaMedicoNicknameRepetido() throws UsuarioRepetidoException, EspecialidadRepetidaException {
			IControladorEspecialidad ICE = Fabrica.getInstance().getIControladorEspecialidad();
			ICE.crearEspecialidad("Cardiología", 20);
			ICE.crearEspecialidad("Medicina General", 0);
		
			IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
			ICU.altaMedico("ana.perez", "Ana", "Pérez", "ana.perez@tuclinica.com", "REG1001", Mes.Enero, 15f, "https://www.hospitalbritanico.org.uy/", Arrays.asList("Cardiología", "Medicina General"));
			assertThrows(UsuarioRepetidoException.class, () -> {
				ICU.altaMedico("ana.perez", "Ana", "Peralta", "ana.perez@gmail.com", "REG1001", Mes.Enero, 15f, "https://www.hospitalbritanico.org.uy/", Arrays.asList("Cardiología", "Medicina General"));
			});
		}
	
	@Test
		void testAltaMedicoCorreoRepetido() throws UsuarioRepetidoException, EspecialidadRepetidaException {
			IControladorEspecialidad ICE = Fabrica.getInstance().getIControladorEspecialidad();
			ICE.crearEspecialidad("Cardiología", 20);
			ICE.crearEspecialidad("Medicina General", 0);
			
			IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
			ICU.altaMedico("ana.perez", "Ana", "Pérez", "ana.perez@tuclinica.com", "REG1001", Mes.Enero, 15f, "https://www.hospitalbritanico.org.uy/", Arrays.asList("Cardiología", "Medicina General"));
			assertThrows(UsuarioRepetidoException.class, () -> {
				ICU.altaMedico("juancito.gomes", "Ana", "Peralta", "ana.perez@tuclinica.com", "REG1001", Mes.Enero, 15f, "https://www.hospitalbritanico.org.uy/", Arrays.asList("Cardiología", "Medicina General"));
			});
		}
	
	@Test
		void testAltaMedicoNicknameYCorreoRepetido() throws UsuarioRepetidoException, EspecialidadRepetidaException {
			IControladorEspecialidad ICE = Fabrica.getInstance().getIControladorEspecialidad();
			ICE.crearEspecialidad("Cardiología", 20);
			ICE.crearEspecialidad("Medicina General", 0);
			
			IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
			ICU.altaMedico("ana.perez", "Ana", "Pérez", "ana.perez@tuclinica.com", "REG1001", Mes.Enero, 15f, "https://www.hospitalbritanico.org.uy/", Arrays.asList("Cardiología", "Medicina General"));
			assertThrows(UsuarioRepetidoException.class, () -> {
				ICU.altaMedico("ana.perez", "Ana", "Peralta", "ana.perez@tuclinica.com", "REG1001", Mes.Enero, 15f, "https://www.hospitalbritanico.org.uy/", Arrays.asList("Cardiología", "Medicina General"));
			});
		}
	
	@Test
		void testAltaMedicoEspecialidadInexistente() throws UsuarioRepetidoException {
			IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
			ICU.altaMedico("ana.perez", "Ana", "Pérez", "ana.perez@tuclinica.com", "REG1001", Mes.Enero, 15f, "https://www.hospitalbritanico.org.uy/", Arrays.asList("Cardiología", "Medicina General"));
			DTMedico dtu = (DTMedico) ICU.seleccionarUsuario("ana.perez");
			assertEquals(0, dtu.getEspecialidades().size());
		}
	
	//LISTAR USUARIOS
	@Test 
		void testListarUsuarios() throws UsuarioRepetidoException {
			IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
			ICU.altaPaciente("lgomez", "Laura", "Gómez", "laura.gomez@gmail.com", LocalDate.of(1990, 4, 12), "45678901", LocalDate.of(2024, 3, 1), "Sin antecedentes relevantes.");
			ICU.altaPaciente("mar.fernandez", "Mario", "Fernández", "mario.fernandez@hotmail.com", LocalDate.of(1955, 11, 8), "32145678", LocalDate.of(2022, 6, 15), "Hipertensión arterial diagnosticada en 2018, "
					+ "actualmente controlada con tratamiento farmacológico. Antecedentes de colesterol elevado y episodios ocasionales de migraña. En 2022 fue intervenido quirúrgicamente por una hernia inguinal, sin complicaciones posteriores.");
			ICU.altaPaciente("s.lopez", "Sofía", "López", "sofia.lopez@gmail.com", LocalDate.of(2014, 9, 20), "58963214", LocalDate.of(2025, 2, 10), "Alergia a penicilina.");
			List<String> lista = ICU.listarUsuarios();
			assertNotNull(lista);
			assertEquals(3, lista.size());
		}
	
	@Test
		void testListarUsuariosVacio() {
			IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
			List<String> lista = ICU.listarUsuarios();
			assertNotNull(lista);
			assertTrue(lista.isEmpty());
		}
	
	
	
	//LISTAR PACIENTES
	@Test 
		void testListarPacientes() throws UsuarioRepetidoException {
			IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
			ICU.altaPaciente("lgomez", "Laura", "Gómez", "laura.gomez@gmail.com", LocalDate.of(1990, 4, 12), "45678901", LocalDate.of(2024, 3, 1), "Sin antecedentes relevantes.");
			ICU.altaPaciente("mar.fernandez", "Mario", "Fernández", "mario.fernandez@hotmail.com", LocalDate.of(1955, 11, 8), "32145678", LocalDate.of(2022, 6, 15), "Hipertensión arterial diagnosticada en 2018, "
					+ "actualmente controlada con tratamiento farmacológico. Antecedentes de colesterol elevado y episodios ocasionales de migraña. En 2022 fue intervenido quirúrgicamente por una hernia inguinal, sin complicaciones posteriores.");
			ICU.altaPaciente("s.lopez", "Sofía", "López", "sofia.lopez@gmail.com", LocalDate.of(2014, 9, 20), "58963214", LocalDate.of(2025, 2, 10), "Alergia a penicilina.");
			List<DTUsuario> lista = ICU.listarPacientes();
			assertNotNull(lista);
			assertEquals(3, lista.size());
	}
	
	@Test
		void testListarPacientesVacio() {
			IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
			List<DTUsuario> lista = ICU.listarPacientes();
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
			ICU.altaMedico("ana.perez", "Ana", "Pérez", "ana.perez@tuclinica.com", "REG1001", Mes.Enero, 15f, "https://www.hospitalbritanico.org.uy/", Arrays.asList("Cardiología", "Medicina General"));
			ICU.altaMedico("bsilva", "Bruno", "Silva", "bruno.silva@hospital.com", "REG1002", Mes.Julio, 5f, "", Arrays.asList("Pediatría"));
			ICU.altaMedico("carla.rodriguez", "Carla", "Rodríguez", "carla.rodriguez@hospital.com", "REG1003", Mes.Febrero, 10f, "https://www.hospitalbritanico.org.uy/", Arrays.asList("Cardiología", "Medicina General"));
			List<DTUsuario> lista = ICU.listarMedicos();
			assertNotNull(lista);
			assertEquals(3, lista.size());
		}
	
	@Test
		void testListarMedicosVacio() {
			IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
			List<DTUsuario> lista = ICU.listarMedicos();
			assertNotNull(lista);
			assertTrue(lista.isEmpty());
		}
	
	/*//EDITAR PACIENTE
	@Test
		void testEditarPaciente() throws UsuarioRepetidoException {
		IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
		ICU.altaPaciente("lgomez", "Laura", "Gómez", "laura.gomez@gmail.com", LocalDate.of(1990, 4, 12), "45678901", LocalDate.of(2024, 3, 1), "Sin antecedentes relevantes.");
		HandlerUsuario hu = HandlerUsuario.getInstance();
		Paciente p = (Paciente) hu.obtenerPaciente("lgomez");
		ICU.editarPaciente(p, "Lucia", "Rodriguez", LocalDate.of(2000, 2, 7), "12345678", LocalDate.of(2020, 2, 12), "Obeso");
	}*/
	
	//ALTA RESERVA
	@Test
		void testAltaReserva() throws SinCuposDisponiblesException, EspecialidadRepetidaException, DiaConsultaRepetidoException, ConsultaRepetidaException, UsuarioRepetidoException, ClinicaRepetidaException, MedicoNoTieneEspecialidadException, FechaNoCoincideException, PacienteYaTieneReservaException {
			IControladorEspecialidad ICE = Fabrica.getInstance().getIControladorEspecialidad();
			ICE.crearEspecialidad("Cardiología", 20);
			ICE.crearEspecialidad("Medicina General", 0);
			
			IControladorClinica ICC = Fabrica.getInstance().getIControladorClinica();
			ICC.altaClinica("Hospital Británico", "Hospital general privado", "Av. Italia 2420", 350, 1200, "https://www.hospitalbritanico.org.uy/");
			
			IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
			ICU.altaMedico("ana.perez", "Ana", "Pérez", "ana.perez@tuclinica.com", "REG1001", Mes.Enero, 15f, "https://www.hospitalbritanico.org.uy/", Arrays.asList("Cardiología", "Medicina General"));
			ICU.altaPaciente("lgomez", "Laura", "Gómez", "laura.gomez@gmail.com", LocalDate.of(1990, 4, 12), "45678901", LocalDate.of(2024, 3, 1), "Sin antecedentes relevantes.");
			
			IControladorDiaConsulta ICD = Fabrica.getInstance().getIControladorDiaConsulta();
			ICD.altaDiaConsulta("Cardiología - Lunes", "Atención cardiológica semanal", DiaSemana.Lunes, LocalTime.parse("09:00"), "Hospital Británico", "Cardiología");
			ICD.altaConsulta("Cardiología 240826", LocalDate.of(2026, 8, 24), 101, 3, "ana.perez", "Cardiología - Lunes");
			
			boolean b = ICU.altaReserva("lgomez", "Cardiología 240826", LocalDate.of(2026, 8, 1),  1656f);
			assertTrue(b);
	}
	
	@Test
		void testAltaReservaSinCuposDisponibles() throws SinCuposDisponiblesException, EspecialidadRepetidaException, DiaConsultaRepetidoException, ConsultaRepetidaException, UsuarioRepetidoException, ClinicaRepetidaException, MedicoNoTieneEspecialidadException, FechaNoCoincideException, PacienteYaTieneReservaException {
			IControladorEspecialidad ICE = Fabrica.getInstance().getIControladorEspecialidad();
			ICE.crearEspecialidad("Cardiología", 20);
			ICE.crearEspecialidad("Medicina General", 0);
			
			IControladorClinica ICC = Fabrica.getInstance().getIControladorClinica();
			ICC.altaClinica("Hospital Británico", "Hospital general privado", "Av. Italia 2420", 350, 1200, "https://www.hospitalbritanico.org.uy/");
			
			IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
			ICU.altaMedico("ana.perez", "Ana", "Pérez", "ana.perez@tuclinica.com", "REG1001", Mes.Enero, 15f, "https://www.hospitalbritanico.org.uy/", Arrays.asList("Cardiología", "Medicina General"));
			ICU.altaPaciente("lgomez", "Laura", "Gómez", "laura.gomez@gmail.com", LocalDate.of(1990, 4, 12), "45678901", LocalDate.of(2024, 3, 1), "Sin antecedentes relevantes.");
			
			IControladorDiaConsulta ICD = Fabrica.getInstance().getIControladorDiaConsulta();
			ICD.altaDiaConsulta("Cardiología - Lunes", "Atención cardiológica semanal", DiaSemana.Lunes, LocalTime.parse("09:00"), "Hospital Británico", "Cardiología");
			ICD.altaConsulta("Cardiología 240826", LocalDate.of(2026, 8, 24), 101, 0, "ana.perez", "Cardiología - Lunes");
			
			assertThrows(SinCuposDisponiblesException.class, () -> {
				ICU.altaReserva("lgomez", "Cardiología 240826", LocalDate.of(2026, 8, 1), 1656f);
			});
		}
	
	@Test
		void testAltaReservaConsultaRepetida() throws SinCuposDisponiblesException, EspecialidadRepetidaException, DiaConsultaRepetidoException, ConsultaRepetidaException, UsuarioRepetidoException, ClinicaRepetidaException, MedicoNoTieneEspecialidadException, FechaNoCoincideException, PacienteYaTieneReservaException {
			IControladorEspecialidad ICE = Fabrica.getInstance().getIControladorEspecialidad();
			ICE.crearEspecialidad("Cardiología", 20);
			ICE.crearEspecialidad("Medicina General", 0);
			
			IControladorClinica ICC = Fabrica.getInstance().getIControladorClinica();
			ICC.altaClinica("Hospital Británico", "Hospital general privado", "Av. Italia 2420", 350, 1200, "https://www.hospitalbritanico.org.uy/");
			
			IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
			ICU.altaMedico("ana.perez", "Ana", "Pérez", "ana.perez@tuclinica.com", "REG1001", Mes.Enero, 15f, "https://www.hospitalbritanico.org.uy/", Arrays.asList("Cardiología", "Medicina General"));
			ICU.altaPaciente("lgomez", "Laura", "Gómez", "laura.gomez@gmail.com", LocalDate.of(1990, 4, 12), "45678901", LocalDate.of(2024, 3, 1), "Sin antecedentes relevantes.");
			
			IControladorDiaConsulta ICD = Fabrica.getInstance().getIControladorDiaConsulta();
			ICD.altaDiaConsulta("Cardiología - Lunes", "Atención cardiológica semanal", DiaSemana.Lunes, LocalTime.parse("09:00"), "Hospital Británico", "Cardiología");
			ICD.altaConsulta("Cardiología 240826", LocalDate.of(2026, 8, 24), 101, 3, "ana.perez", "Cardiología - Lunes");
			

			boolean b = ICU.altaReserva("lgomez", "Cardiología 240826", LocalDate.of(2026, 8, 1),  1656f);
			assertThrows(PacienteYaTieneReservaException.class, () -> {
				ICU.altaReserva("lgomez", "Cardiología 240826", LocalDate.of(2026, 8, 1),  1656f);
			});
		}
	
	//SELECCIONAR USUARIO
	@Test
		void testSeleccionarUsuario() throws UsuarioRepetidoException {
			IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
			ICU.altaPaciente("lgomez", "Laura", "Gómez", "laura.gomez@gmail.com", LocalDate.of(1990, 4, 12), "45678901", LocalDate.of(2024, 3, 1), "Sin antecedentes relevantes.");
			DTUsuario dtu = ICU.seleccionarUsuario("lgomez");
			assertNotNull(dtu);
	}
	
	@Test
		void testSeleccionarUsuarioVacio() throws UsuarioRepetidoException {
			IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
			DTUsuario dtu = ICU.seleccionarUsuario("hdahf");
			assertNull(dtu);
		}
	
	//LISTAR RESERVAS
	@Test
		void listarReservas() throws SinCuposDisponiblesException, EspecialidadRepetidaException, DiaConsultaRepetidoException, ConsultaRepetidaException, UsuarioRepetidoException, ClinicaRepetidaException, MedicoNoTieneEspecialidadException, FechaNoCoincideException, PacienteYaTieneReservaException {
		IControladorEspecialidad ICE = Fabrica.getInstance().getIControladorEspecialidad();
		ICE.crearEspecialidad("Cardiología", 20);
		ICE.crearEspecialidad("Medicina General", 0);
		
		IControladorClinica ICC = Fabrica.getInstance().getIControladorClinica();
		ICC.altaClinica("Hospital Británico", "Hospital general privado", "Av. Italia 2420", 350, 1200, "https://www.hospitalbritanico.org.uy/");
		
		IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
		ICU.altaMedico("ana.perez", "Ana", "Pérez", "ana.perez@tuclinica.com", "REG1001", Mes.Enero, 15f, "https://www.hospitalbritanico.org.uy/", Arrays.asList("Cardiología", "Medicina General"));
		ICU.altaPaciente("lgomez", "Laura", "Gómez", "laura.gomez@gmail.com", LocalDate.of(1990, 4, 12), "45678901", LocalDate.of(2024, 3, 1), "Sin antecedentes relevantes.");
		
		IControladorDiaConsulta ICD = Fabrica.getInstance().getIControladorDiaConsulta();
		ICD.altaDiaConsulta("Cardiología - Lunes", "Atención cardiológica semanal", DiaSemana.Lunes, LocalTime.parse("09:00"), "Hospital Británico", "Cardiología");
		ICD.altaConsulta("Cardiología 240826", LocalDate.of(2026, 8, 24), 101, 3, "ana.perez", "Cardiología - Lunes");
		
		boolean b = ICU.altaReserva("lgomez", "Cardiología 240826", LocalDate.of(2026, 8, 1),  1656f);
		List<DTReserva> list = ICU.listarReservas("lgomez");
		assertNotNull(list);
		
	}
	@Test
	     void TestSinConsultas() throws SinCuposDisponiblesException, DiaConsultaRepetidoException, FechaNoCoincideException, MedicoNoTieneEspecialidadException, ConsultaRepetidaException, ClinicaRepetidaException, UsuarioRepetidoException, EspecialidadRepetidaException {
		 IControladorClinica ICC = Fabrica.getInstance().getIControladorClinica();
		 IControladorEspecialidad ICE = Fabrica.getInstance().getIControladorEspecialidad();
		 
		 ICC.altaClinica("Hospital Británico", "Hospital general privado", "Av. Italia 2420", 350, 1200, "https://www.hospitalbritanico.org.uy/");
		 ICE.crearEspecialidad("Cardiología", 20);
		 
		 
		 IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
		 ICU.altaMedico("ana.perez", "Ana", "Pérez", "ana.perez@tuclinica.com", "REG1001", Mes.Enero, 15f, "https://www.hospitalbritanico.org.uy/", Arrays.asList("Cardiología", "Medicina General"));
		 ICU.altaPaciente("lgomez", "Laura", "Gómez", "laura.gomez@gmail.com", LocalDate.of(1990, 4, 12), "45678901", LocalDate.of(2024, 3, 1), "Sin antecedentes relevantes.");
			
		 IControladorDiaConsulta ICD = Fabrica.getInstance().getIControladorDiaConsulta();
		 ICD.altaDiaConsulta("Cardiología - Lunes", "Atención cardiológica semanal", DiaSemana.Lunes, LocalTime.parse("09:00"), "Hospital Británico", "Cardiología");
		 ICD.altaConsulta("Cardiología 240826", LocalDate.of(2026, 8, 24), 101, 0, "ana.perez", "Cardiología - Lunes");
			

		 assertThrows(SinCuposDisponiblesException.class, () -> {
			 ICU.altaReserva("lgomez", "Cardiología 240826", LocalDate.of(2026, 8, 31),  1656f);
		 });
	}
}


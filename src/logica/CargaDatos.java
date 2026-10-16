package logica;

import datatypes.DiaSemana;
import datatypes.Mes;

import java.util.Arrays;
import java.time.LocalDate;
import java.time.LocalTime;

public class CargaDatos {
	private static boolean cargados = false;
	private CargaDatos() {
	}
	
	public static void cargar() {
		if (cargados){
			return;
		}
		Fabrica f = Fabrica.getInstance();
		IControladorEspecialidad ICE = f.getIControladorEspecialidad();
		IControladorClinica ICC = f.getIControladorClinica();
		IControladorUsuario ICU = f.getIControladorUsuario();
		IControladorDiaConsulta ICD = f.getIControladorDiaConsulta();
		
		try {
			//ESPECIALIDADES
			ICE.crearEspecialidad("Cardiología", 20);
			ICE.crearEspecialidad("Pediatría", 10);
			ICE.crearEspecialidad("Medicina General", 0);
			
			//CLINICAS
			ICC.altaClinica("Hospital Británico", "Hospital general privado", "Av. Italia 2420", 350, 1200, "https://www.hospitalbritanico.org.uy/", null);
			ICC.altaClinica("CASMU", "Institución de asistencia médica", "Av. 8 de Octubre 3310", 200, 950, "https://www.casmu.com.uy/", null);
			
			//USUARIOS
			//MEDICOS
			ICU.altaMedico("ana.perez", "Ana", "Pérez", "ana.perez@tuclinica.com", "REG1001", Mes.Enero, 15f, "https://www.hospitalbritanico.org.uy/", Arrays.asList("Cardiología", "Medicina General"),"1234", "anaperez.png");
			ICU.altaMedico("bsilva", "Bruno", "Silva", "bruno.silva@hospital.com", "REG1002", Mes.Julio, 5f, "", Arrays.asList("Pediatría"),"1234", null);
			ICU.altaMedico("carla.rodriguez", "Carla", "Rodríguez", "carla.rodriguez@hospital.com", "REG1003", Mes.Febrero, 10f, "https://www.hospitalbritanico.org.uy/", Arrays.asList("Cardiología", "Medicina General"),"1234", null);
			
			//PACIENTES
			ICU.altaPaciente("lgomez", "Laura", "Gómez", "laura.gomez@gmail.com", LocalDate.of(1990, 4, 12), "45678901", LocalDate.of(2024, 3, 1), "Sin antecedentes relevantes.","1234", "lgomez.png");
			ICU.altaPaciente("mar.fernandez", "Mario", "Fernández", "mario.fernandez@hotmail.com", LocalDate.of(1955, 11, 8), "32145678", LocalDate.of(2022, 6, 15), "Hipertensión arterial diagnosticada en 2018, "
					+ "actualmente controlada con tratamiento farmacológico. Antecedentes de colesterol elevado y episodios ocasionales de migraña. En 2022 fue intervenido quirúrgicamente por una hernia inguinal, sin complicaciones posteriores.","1234", null);
			ICU.altaPaciente("s.lopez", "Sofía", "López", "sofia.lopez@gmail.com", LocalDate.of(2014, 9, 20), "58963214", LocalDate.of(2025, 2, 10), "Alergia a penicilina.", "1234", null);
			
			//BENEFICIOSANUALES
			ICU.altaBeneficioAnual("lgomez", 2025, 2, 3);
			ICU.altaBeneficioAnual("lgomez", 2026, 3, 4);
			ICU.altaBeneficioAnual("mar.fernandez", 2026, 4, 5);
			ICU.altaBeneficioAnual("s.lopez", 2026, 2, 2);
			
			//DIASCONSULTA
			ICD.altaDiaConsulta("Cardiología - Lunes", "Atención cardiológica semanal", DiaSemana.Lunes, LocalTime.parse("09:00"), "Hospital Británico", "Cardiología", "lunes_cardiologia.png");
			ICD.altaDiaConsulta("Pediatría - Martes", "Atención pediátrica semanal", DiaSemana.Martes, LocalTime.parse("14:00"), "CASMU", "Pediatría", "martes_pediatria.png");
			ICD.altaDiaConsulta("Medicina General Central - Miércoles", "Consulta general semanal", DiaSemana.Miercoles, LocalTime.parse("10:30"), "Hospital Británico", "Medicina General", "miercoles_medicina_general.png");
			ICD.altaDiaConsulta("Cardiología - Jueves", "Atención cardiológica semanal", DiaSemana.Jueves, LocalTime.parse("16:00"), "CASMU", "Cardiología", null);
			
			//CONSULTAS
			ICD.altaConsulta("Cardiología 240826", LocalDate.of(2026, 8, 24), 101, 3, "ana.perez", "Cardiología - Lunes", "lunes_24-08-26.png");
			ICD.altaConsulta("Pediatría 080926", LocalDate.of(2026, 9, 8), 202, 2, "bsilva", "Pediatría - Martes", null);
			ICD.altaConsulta("Medicina General 090926", LocalDate.of(2026, 9, 9), 103, 4, "carla.rodriguez", "Medicina General Central - Miércoles", null);
			ICD.altaConsulta("Cardiología 130826", LocalDate.of(2026, 8, 13), 204, 2, "carla.rodriguez", "Cardiología - Jueves", null);
			ICD.altaConsulta("Cardiología 140926", LocalDate.of(2026, 9, 14), 101, 3, "ana.perez", "Cardiología - Lunes", "lunes_14-09-26.png");
			
			
			//PACIENTE Y MÉDICO PARA TESTEAR
			ICU.altaPaciente("paciente", "Lucas", "Negrito", "negrito@gmail.com", LocalDate.of(1950, 4, 12), "49800091", LocalDate.of(2024, 3, 1), "Negrito.","1234", "lgomez.png");
			ICU.altaMedico("medico", "Thiago", "Pelado", "peladovich@tuclinica.com", "REG1001", Mes.Enero, 15f, "https://www.hospitalbritanico.org.uy/", Arrays.asList("Cardiología", "Medicina General"),"1234", "anaperez.png");
			
			//ACEPTAR CONSULTAS PARA TESTEAR VENTANAS
			ICD.aceptarConsulta("Cardiología 240826", "Cardiología - Lunes");
			ICD.aceptarConsulta("Pediatría 080926","Pediatría - Martes");
			ICD.aceptarConsulta("Medicina General 090926", "Medicina General Central - Miércoles");
			ICD.aceptarConsulta("Cardiología 130826", "Cardiología - Jueves");
			ICD.aceptarConsulta("Cardiología 140926", "Cardiología - Lunes");

			
			//RESERVAS
			ICU.altaReserva("lgomez", "Cardiología 240826", LocalDate.of(2026, 8, 1), 1656f);
			ICU.altaReserva("mar.fernandez", "Cardiología 240826", LocalDate.of(2026, 7, 27), 1324.8f);
			ICU.altaReserva("s.lopez", "Pediatría 080926", LocalDate.of(2026, 8, 27),1097.25f);
			ICU.altaReserva("lgomez", "Pediatría 080926", LocalDate.of(2026, 8, 28),1097.25f);
			ICU.altaReserva("mar.fernandez", "Medicina General 090926", LocalDate.of(2026, 8, 29),1056f);
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		cargados = true;
	}
}
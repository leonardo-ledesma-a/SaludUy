package logica;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CargaDatosTest {

	@BeforeEach
		void setUp() {
			HandlerUsuario.getInstance().limpiarInstancia();
			HandlerDiaConsulta.getInstance().limpiarInstancia();
			HandlerClinica.getInstance().limpiarInstancia();
			HandlerEspecialidades.getInstance().limpiarInstancia();
		}
	
	@Test
	void cargaDatosTest() {
		CargaDatos.cargar();
		IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
		IControladorEspecialidad ICE = Fabrica.getInstance().getIControladorEspecialidad();
		IControladorDiaConsulta ICD = Fabrica.getInstance().getIControladorDiaConsulta();
		
		assertEquals(3, ICE.getNombreEspecialidades().length);
		
		assertEquals(3, ICU.listarMedicos().size());
		assertEquals(3, ICU.listarPacientes().size());
		
		assertEquals(4, ICD.listarDiasConsultas().size());
		assertEquals(2, ICD.listarConsultasDiaConsulta("Cardiología - Lunes").size());
		assertEquals(1, ICD.listarConsultasDiaConsulta("Pediatría - Martes").size());
		assertEquals(1, ICD.listarConsultasDiaConsulta("Medicina General Central - Miércoles").size());
		assertEquals(1, ICD.listarConsultasDiaConsulta("Cardiología - Jueves").size());
		
		assertEquals(2, ICU.listarReservas("lgomez").size());
		assertEquals(2, ICU.listarReservas("mar.fernandez").size());
		assertEquals(1, ICU.listarReservas("s.lopez").size());
		
	}
	
	@Test 
		void cargaDatosTestDosVeces() {
			CargaDatos.cargar();
			CargaDatos.cargar();
			
			IControladorEspecialidad ICE = Fabrica.getInstance().getIControladorEspecialidad();
			IControladorUsuario ICU = Fabrica.getInstance().getIControladorUsuario();
			
			assertEquals(3, ICE.getNombreEspecialidades().length);
			
			assertEquals(3, ICU.listarMedicos().size());
	}
}

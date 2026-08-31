package logica;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import datatypes.DTClinica;
import excepciones.ClinicaRepetidaException;

import static org.junit.jupiter.api.Assertions.*;

class ControladorClinicaTest {
	private IControladorClinica controlador;
	@BeforeEach
	public void iniciarTest() {
		Fabrica.getInstance().limpiarInstancia();
		HandlerClinica.getInstance().limpiarInstancia();
		controlador = Fabrica.getInstance().getIControladorClinica();
		
		
	}
	@Test
	void testExitoAlta() throws ClinicaRepetidaException {
		controlador.altaClinica("ClinicaTest", "DescripcionTest",
				"Avenida Julio Herrera y Reissig 565", 100, 10, null);
		DTClinica dt = controlador.seleccionarClinica("ClinicaTest");
		assertNotNull(dt);
	}
	
	@Test
	void testFallidoAlta() throws ClinicaRepetidaException {
		controlador.altaClinica("TestRepetido", null, null, 0, 0, null);
		assertThrows(ClinicaRepetidaException.class, ()->{
		  controlador.altaClinica("TestRepetido", null, null, 0, 0, null);
		});
	}
	@Test
	void testFallidoListaAlta() throws ClinicaRepetidaException {
		controlador.altaClinica("a", "a", "a", 10, 10, null);
		controlador.altaClinica("b", "a", "a", 10, 10, null);
		controlador.altaClinica("c", "a", "a", 10, 10, null);
		controlador.altaClinica("d", "a", "a", 10, 10, null);
		assertEquals(4, controlador.listarNombreClinicas().size());
	}
	@Test
	void testLinkWeb() throws ClinicaRepetidaException {
		controlador.altaClinica("a", "a", "a", 0, 0, "a");
	}
}
 	


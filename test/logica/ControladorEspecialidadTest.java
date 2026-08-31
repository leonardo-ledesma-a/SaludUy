package logica;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import excepciones.EspecialidadRepetidaException;

class ControladorEspecialidadTest {
	private IControladorEspecialidad controlador;
    @BeforeEach 
    public void iniciarTest() {
    	Fabrica.getInstance().limpiarInstancia();
    	HandlerEspecialidades.getInstance().limpiarInstancia();
    	controlador = Fabrica.getInstance().getIControladorEspecialidad();
    }
	@Test
	void testCorrecto() throws EspecialidadRepetidaException{
		controlador.crearEspecialidad("EspecialidadTest", 0);
		String[] listaEsp = controlador.getNombreEspecialidades();
		assertTrue(Arrays.asList(listaEsp).contains("EspecialidadTest"));
	}
	@Test
	void testError() throws EspecialidadRepetidaException{
		controlador.crearEspecialidad("EspecialidadTest", 0);
		assertThrows(EspecialidadRepetidaException.class, ()-> {
			controlador.crearEspecialidad("EspecialidadTest", 0);
		});
	}
}

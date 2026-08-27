package excepciones;

//CU::Alta de Consulta
public class MedicoNoTieneEspecialidadException extends Exception {

	public MedicoNoTieneEspecialidadException(String especialidad) {
		super("El medico seleccionado no tiene la especialidad" + especialidad + ".");
	}
}

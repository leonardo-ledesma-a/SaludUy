package excepciones;

//CU::Alta de clinica
public class ClinicaRepetidaException extends Exception {
	
	public ClinicaRepetidaException() {
		super("Ya existe una clinica con este nombre.");
	}
}

package excepciones;

public class FechaDebeSerPosteriorException extends Exception {
	public FechaDebeSerPosteriorException() {
		super("La fecha de entrega debe ser posterior a la actual");
	}
}

package excepciones;


public class LaConsultaNoPuedeArchivarseException extends Exception{
	public LaConsultaNoPuedeArchivarseException() {
		super("No es posible archivar la consulta");
	}
}
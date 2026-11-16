package excepciones;

@SuppressWarnings("serial")
public class UsuarioNoExisteException extends Exception{

	public UsuarioNoExisteException() {
		super("No existe un usuario con ese nickname.");
	}	
}
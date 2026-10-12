package excepciones;

@SuppressWarnings("serial")
public class UsuarioContrasenaInvalidaException extends Exception {
	
	public UsuarioContrasenaInvalidaException() {
		super("Contraseña incorrecta");
	}

}

package excepciones;

public class ContrasenaIncorrectaException extends Exception {

    public ContrasenaIncorrectaException() {
        super("La contraseña y la confirmación no coinciden.");
    }
}
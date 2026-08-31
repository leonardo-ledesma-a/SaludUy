package excepciones;

//CU::Alta de Beneficio Anual
public class PacienteYaTieneBeneficioException extends Exception {

		/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

		public PacienteYaTieneBeneficioException(int año){
			super("El paciente ya tiene el beneficio del año" + año + ".");
		}
}

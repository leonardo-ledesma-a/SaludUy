package logica;
import java.util.List;
import datatypes.DTClinica;


public interface IControladorClinica{
 public	boolean altaClinica(String nombreClinica, String descripcion, String direccion, 
			float costoTicketMedicamento, float costoOrdenConsulta);
 public List<String> listarNombreClinicas();
 public DTClinica seleccionarClinica(String nombreClinica);
};
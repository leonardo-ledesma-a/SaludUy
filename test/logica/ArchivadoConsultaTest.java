package logica;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertEquals;
import java.util.List;
import datatypes.DTConsultaArchivada;
import excepciones.UsuarioNoExisteException;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
public class ArchivadoConsultaTest {
	
	@Test
	void probarArchivado() throws Exception {
		CargaDatos.cargar();
    	// Usar los nombres de los datos creados para la prueba
		String nickMedico = "carla.rodriguez";
		String nombreConsulta = "Medicina General 090926";

		ControladorUsuario cu = new ControladorUsuario();

		// Archivamos la consulta
		cu.archivarConsulta(nickMedico, nombreConsulta);

		// Comprobamos que desapareció de memoria
		assertFalse(HandlerDiaConsulta.getInstance().existeNombreConsulta(nombreConsulta));
		// Comprobamos que quedó guardada en HSQLDB
		EntityManagerFactory emf =Persistence.createEntityManagerFactory("SaludUyPU");
		EntityManager em = emf.createEntityManager();
		try {
			Long cantidad = em.createQuery("SELECT COUNT(c) FROM ConsultaArchivada c " +"WHERE c.nombre = :nombre", Long.class).setParameter("nombre", nombreConsulta).getSingleResult();
        assertEquals(1L, cantidad);
        Long reservasGuardadas = em.createQuery(
        	    "SELECT COUNT(r) FROM ReservaArchivada r " +
        	    "WHERE r.consulta.nombre = :nombre",
        	    Long.class
        	)
        	.setParameter("nombre", nombreConsulta)
        	.getSingleResult();

        	System.out.println("Reservas guardadas: " + reservasGuardadas);

        	assertEquals(1L, reservasGuardadas);
		} finally {
        em.close();
        emf.close();
        PersistenciaArchivados.cerrar();
		}
	
	}
	@Test
	void probarHistorialMedico() {
	    PersistenciaArchivados persistencia = new PersistenciaArchivados();
	    List<ConsultaArchivada> historial =
	        persistencia.obtenerConsultasArchivadasMedico("ana.perez");
	    assertFalse(historial.isEmpty());
	}
	@Test
	void comprobarReservasEnMemoria() throws UsuarioNoExisteException {

	    CargaDatos.cargar();

	    Medico medico = (Medico) HandlerUsuario.getInstance().obtenerMedico("ana.perez");

	    Consulta consulta = medico.obtenerConsulta("Cardiología 240826");

	    System.out.println("Reservas en memoria: " + consulta.getReservas().size());

	    assertEquals(2, consulta.getReservas().size());
	}
	@Test
	void probarReservasArchivadas() {
	    EntityManagerFactory emf =
	        Persistence.createEntityManagerFactory("SaludUyPU");
	    EntityManager em = emf.createEntityManager();
	    try {
	        Long cantidad = em.createQuery("SELECT COUNT(r) FROM ReservaArchivada r " +"WHERE r.consulta.nombre = :nombre",Long.class).setParameter("nombre", "Medicina General 090926").getSingleResult();
	        Long total = em.createQuery("SELECT COUNT(r) FROM ReservaArchivada r",Long.class).getSingleResult();
	        System.out.println("Total reservas archivadas: " + total);
	        System.out.println("Reservas de Cardiología 240826: " + cantidad);
	        Number totalSQL = (Number) em.createNativeQuery(
	        	    "SELECT COUNT(*) FROM RESERVA_ARCHIVADA"
	        	).getSingleResult();

	        	Number consultasSQL = (Number) em.createNativeQuery(
	        	    "SELECT COUNT(*) FROM CONSULTAS_ARCHIVADAS"
	        	).getSingleResult();

	        	System.out.println("Reservas SQL: " + totalSQL);
	        	System.out.println("Consultas SQL: " + consultasSQL);
	        assertEquals(1L, cantidad);
	    } finally {
	        em.close();
	        emf.close();
	        PersistenciaArchivados.cerrar();
	    }
	}
	@Test
	void probarHistorialPaciente() {
	    PersistenciaArchivados persistencia = new PersistenciaArchivados();
	    List<ConsultaArchivada> historial =
	        persistencia.obtenerConsultasArchivadasPaciente("mar.fernandez");
	    System.out.println("Consultas archivadas del paciente: "
	        + historial.size());
	    assertFalse(historial.isEmpty());
	}

	@Test
	void probarHistorialDesdeControlador() {
		IControladorUsuario cu =Fabrica.getInstance().getIControladorUsuario();
		// Historial del médico
		List<DTConsultaArchivada> historialMedico =cu.listarConsultasArchivadasMedico("carla.rodriguez");
		// Historial del paciente
		List<DTConsultaArchivada> historialPaciente =cu.listarConsultasArchivadasPaciente("mar.fernandez");
		assertFalse(historialMedico.isEmpty());
		assertFalse(historialPaciente.isEmpty());
		System.out.println("Historial médico: " + historialMedico.size());
    	System.out.println("Historial paciente: " + historialPaciente.size());
}


}

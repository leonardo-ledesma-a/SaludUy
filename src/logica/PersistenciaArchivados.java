
package logica;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import java.util.List;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Map;

public class PersistenciaArchivados {

    // Fábrica encargada de crear los EntityManager
    // Utiliza la configuración "SaludUyPU" de persistence.xml
	private static final EntityManagerFactory emf = crearFabrica();

	private static EntityManagerFactory crearFabrica() {
		boolean faltanTablas = false;
		String url = System.getProperty(
			    "saluduy.db.url",
			    "jdbc:hsqldb:file:./saluduydb;shutdown=true"
			);
		try {
		    Class.forName("org.hsqldb.jdbc.JDBCDriver");
		} catch (ClassNotFoundException e) {
		    throw new IllegalStateException(
		        "No se encontró el driver JDBC de HSQLDB", e);
		}
		try (Connection conexion =DriverManager.getConnection(url, "SA", "")) {
			DatabaseMetaData metadata = conexion.getMetaData();
			String[] tablas = {
					"USUARIOS_ARCHIVADOS",
					"MEDICOS_ARCHIVADOS",
					"PACIENTES_ARCHIVADOS",
					"CONSULTAS_ARCHIVADAS",
					"RESERVA_ARCHIVADA"
			};
			for (String tabla : tablas) {
				try (ResultSet resultado = metadata.getTables(null, "PUBLIC", tabla, new String[] {"TABLE"})) {
					if (!resultado.next()) {
						faltanTablas = true;
						break;
					}
				}
			}
		} catch (SQLException e) {
			throw new IllegalStateException("No se pudo revisar la base HSQLDB", e);
		}
		String generacion = faltanTablas? "create-or-extend-tables": "none";
		return Persistence.createEntityManagerFactory("SaludUyPU", Map.of(
			    "jakarta.persistence.jdbc.url", url,
			    "eclipselink.ddl-generation", generacion
			));
	}



    public void guardarConsulta(Consulta consulta) {
    	EntityManager em = emf.createEntityManager();
    	try {
    		em.getTransaction().begin();
    		// 1. Buscamos si el médico ya está archivado
    		Medico medico = consulta.getMedico();
    		List<MedicoArchivado> medicos = em.createQuery("SELECT m FROM MedicoArchivado m WHERE m.nickname = :nick",MedicoArchivado.class).setParameter("nick", medico.getNickname()).getResultList();
    		MedicoArchivado medicoArch;
    		if (medicos.isEmpty()) {
    			// Si no existe, lo creamos y guardamos
    			medicoArch = new MedicoArchivado(medico.getNickname(),medico.getNroRegistro(),medico.getLicencia(),medico.getNombre(),medico.getApellido(),medico.getCorreo(),medico.getEspecialidades(),medico.getSitioWeb());
    			em.persist(medicoArch);
    		} else {
    			// Si existe, reutilizamos el registro
    			medicoArch = medicos.get(0);
    		}
    		// 2. Creamos la consulta archivada
    		ConsultaArchivada consultaArch = new ConsultaArchivada(consulta.getNombre(),consulta.getNumSala(),consulta.getCantidadNumeros(),consulta.getFecha(),consulta.getCosto(),consulta.getDiaConsulta().getNombre(),medicoArch);
    		em.persist(consultaArch);
    		// 3. Recorremos las reservas de la consulta

    		for (Reserva reserva : consulta.getReservas()) {
    	
    			Paciente paciente = reserva.getPaciente();
    			// Buscamos si el paciente ya está archivado
    			List<PacienteArchivado> pacientes = em.createQuery("SELECT p FROM PacienteArchivado p WHERE p.nickname = :nick",PacienteArchivado.class).setParameter("nick", paciente.getNickname()).getResultList();PacienteArchivado pacienteArch;
    			if (pacientes.isEmpty()) {
                pacienteArch = new PacienteArchivado(paciente.getNickname(),paciente.getCorreo(),paciente.getNombre(),paciente.getApellido(),paciente.getFechaNacimiento(),paciente.getCi(),paciente.getAntecedentes());
                em.persist(pacienteArch);
            } else {
                pacienteArch = pacientes.get(0);
            }
            // 4. Obtenemos los detalles de la reserva
            DetalleConsulta detalle = reserva.getDetalleConsulta();
            boolean asiste = detalle != null && detalle.getAsistencia();
            String motivo = detalle != null ? detalle.getMotivo() : null;
            String diagnostico = detalle != null? detalle.getDiagnostico() : null;
            // 5. Guardamos la reserva archivada
            ReservaArchivada reservaArch = new ReservaArchivada(pacienteArch,consultaArch,reserva.isUsaBeneficio(),reserva.getNroPaciente(),reserva.getFecha(),reserva.getCosto(),asiste,motivo,diagnostico);
            em.persist(reservaArch);
        }
        // 6. Confirmamos todos los cambios
        em.getTransaction().commit();
    	} catch (RuntimeException e) {
    		// Si algo falla, deshacemos la transacción
    		if (em.getTransaction().isActive()) {
    			em.getTransaction().rollback();
    		}throw e;
    	} finally {
    		// Cerramos el gestor de persistencia
    		em.close();
    	}
    	
    }
    public List<ConsultaArchivada> obtenerConsultasArchivadasMedico(String nickname) {
        EntityManager em = emf.createEntityManager();
        try {
            return em.createQuery("SELECT c FROM ConsultaArchivada c " +"WHERE c.medico.nickname = :nick",ConsultaArchivada.class).setParameter("nick", nickname).getResultList();
        } finally {
            em.close();
        }
    }
    public static void cerrar() {
        if (emf.isOpen()) {
            emf.close();
        }
    }
    public List<ConsultaArchivada> obtenerConsultasArchivadasPaciente(String nickname) {
        EntityManager em = emf.createEntityManager();
        try {
            return em.createQuery("SELECT DISTINCT r.consulta FROM ReservaArchivada r " +"WHERE r.paciente.nickname = :nick",ConsultaArchivada.class).setParameter("nick", nickname).getResultList();
        } finally {
            em.close();
        }
    }
    public  List<ConsultaArchivada>  obtenerTodasLasConsultasArchivadas(){
        EntityManager em = emf.createEntityManager();
        try {
            return em.createQuery("SELECT c FROM ConsultaArchivada c ",ConsultaArchivada.class).getResultList();
        } finally {
            em.close();
        }
    }
    public List<ReservaArchivada> obtenerReservasArchivadasConsulta(String nombreConsulta) {
        EntityManager em = emf.createEntityManager();
        try {
            return em.createQuery("SELECT r FROM ReservaArchivada r " +"JOIN FETCH r.paciente " +"WHERE r.consulta.nombre = :nombre " +"ORDER BY r.numero",ReservaArchivada.class)
            .setParameter("nombre", nombreConsulta).getResultList();
        } finally {
            em.close();
        }
    }

    public ReservaArchivada obtenerReservaArchivadaPaciente(String nickPaciente, String nombreConsulta) {
    	EntityManager em = emf.createEntityManager();
    	try {
    		List<ReservaArchivada> reservas = em.createQuery(
    		"SELECT r FROM ReservaArchivada r " +"JOIN FETCH r.paciente " +"JOIN FETCH r.consulta " 
    		+"WHERE r.paciente.nickname = :nick " +"AND r.consulta.nombre = :nombre", ReservaArchivada.class).setParameter("nick", nickPaciente).setParameter("nombre", nombreConsulta).getResultList();
    		return reservas.isEmpty() ? null : reservas.get(0);
    	} 
    	finally {
    		em.close();
    	}
    }

}


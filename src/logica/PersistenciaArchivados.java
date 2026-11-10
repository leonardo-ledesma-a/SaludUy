
package logica;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import java.util.List;

public class PersistenciaArchivados {

    // Fábrica encargada de crear los EntityManager
    // Utiliza la configuración "SaludUyPU" de persistence.xml
    private static final EntityManagerFactory emf =
        Persistence.createEntityManagerFactory("SaludUyPU");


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
    		System.out.println("Reservas a guardar: " + consulta.getReservas().size());
    		for (Reserva reserva : consulta.getReservas()) {
    			System.out.println("Guardando reserva de: " + reserva.getPaciente().getNickname());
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
            String diagnostico = detalle != null
                    ? detalle.getDiagnostico() : null;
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
        }
        throw e;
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
}


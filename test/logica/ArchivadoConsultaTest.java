package logica;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.UUID;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import org.junit.jupiter.api.AfterEach;

import datatypes.DiaSemana;
import datatypes.Mes;



public class ArchivadoConsultaTest {

	@Test
	void archivarConsultaYVolverACargar() throws Exception {
	    String consulta = "Medicina General 090926";
	    String medico = "carla.rodriguez";
	    String paciente = "mar.fernandez";

	    limpiarMemoria();
	    CargaDatos.cargar();

	    IControladorUsuario controlador = Fabrica.getInstance().getIControladorUsuario();

	    assertNotNull(controlador.getDatosCertificado(paciente, consulta));
	    assertNull(controlador.obtenerReservaArchivadaPaciente(paciente, consulta));

	    assertThrows(excepciones.LaConsultaNoPuedeArchivarseException.class,
	            () -> controlador.archivarConsulta(medico, "Consulta inexistente"));

	    controlador.archivarConsulta(medico, consulta);
	    assertFalse(HandlerDiaConsulta.getInstance().existeNombreConsulta(consulta));

	    limpiarMemoria();
	    CargaDatos.cargar();

	    assertTrue(CargaDatos.estanCargados());
	    assertFalse(HandlerDiaConsulta.getInstance().existeNombreConsulta(consulta));
	    assertTrue(HandlerDiaConsulta.getInstance().existeNombreConsulta("Cardiología 240826"));

	    assertEquals(1, controlador.listarConsultasArchivadasMedico(medico).size());
	    assertEquals(1, controlador.listarConsultasArchivadasPaciente(paciente).size());
	    assertEquals(1, controlador.listarReservasArchivadasConsultaMedico(medico, consulta).size());
	    assertNotNull(controlador.obtenerReservaArchivadaPaciente(paciente, consulta));

	    assertThrows(SecurityException.class,
	            () -> controlador.listarReservasArchivadasConsultaMedico("bsilva", consulta));
	}
	@AfterEach
	void limpiarArchivadosDePrueba() throws SQLException {
	    String url = System.getProperty("saluduy.db.url");
	    if (url == null || !url.startsWith("jdbc:hsqldb:mem:")) {
	        return;
	    }

	    try (Connection conexion = DriverManager.getConnection(url, "SA", "");
	         Statement sql = conexion.createStatement()) {
	        conexion.setAutoCommit(false);
	        try {
	            sql.executeUpdate("DELETE FROM RESERVA_ARCHIVADA");
	            sql.executeUpdate("DELETE FROM CONSULTAS_ARCHIVADAS");
	            conexion.commit();
	        } catch (SQLException e) {
	            conexion.rollback();
	            throw e;
	        }
	    }
	}

    private void limpiarMemoria() {
        HandlerUsuario.getInstance().limpiarInstancia();
        HandlerDiaConsulta.getInstance().limpiarInstancia();
        HandlerClinica.getInstance().limpiarInstancia();
        HandlerEspecialidades.getInstance().limpiarInstancia();
        CargaDatos.reiniciar();
    }
    @Test
    void guardaYRecuperaConsultasYReservasArchivadas() throws Exception {
        String sufijo = UUID.randomUUID().toString().substring(0, 8);
        String primera = "Archivo con detalle " + sufijo;
        String segunda = "Archivo sin detalle " + sufijo;
        LocalDate fecha = LocalDate.of(2026, 8, 24);

        Especialidad especialidad = new Especialidad("Cardiología", 20);
        Clinica clinica = new Clinica("Clínica de prueba", "", "Av. Italia 1000", 350, 1000);
        DiaConsulta dia = new DiaConsulta("Cardiología - Lunes", "",
                DiaSemana.Lunes, LocalTime.of(10, 0), clinica, especialidad, null);

        Medico medico = new Medico("med." + sufijo, "Ana", "Pérez",
                "med." + sufijo + "@example.com", "REG" + sufijo,
                Mes.values()[0], 0, null, List.of(especialidad), "prueba123", null);

        Paciente paciente = new Paciente("pac." + sufijo, "Mario", "Fernández",
                "pac." + sufijo + "@example.com", LocalDate.of(1990, 1, 1),
                LocalDate.of(2024, 1, 1), "32145678", "", "prueba123", null);

        Consulta conDetalle = dia.crearConsulta(primera, fecha, 101, 3, 1200, medico, null);
        Reserva reserva1 = new Reserva(fecha.minusDays(1), 1, 1200, false, paciente);
        reserva1.setConsulta(conDetalle);
        reserva1.ingresarDetalles(true, "Control", "Sin hallazgos");
        conDetalle.agregarReserva(reserva1);

        Consulta sinDetalle = dia.crearConsulta(segunda, fecha.plusWeeks(1),
                101, 3, 1200, medico, null);
        Reserva reserva2 = new Reserva(fecha.plusDays(6), 1, 1200, false, paciente);
        reserva2.setConsulta(sinDetalle);
        sinDetalle.agregarReserva(reserva2);

        PersistenciaArchivados persistencia = new PersistenciaArchivados();
        String nickPaciente = paciente.getNickname();

        assertNull(persistencia.obtenerReservaArchivadaPaciente(nickPaciente, primera));

        persistencia.guardarConsulta(conDetalle);
        persistencia.guardarConsulta(sinDetalle);

        List<String> nombresEsperados = List.of(primera, segunda);
        assertEquals(nombresEsperados.stream().sorted().toList(),
                persistencia.obtenerConsultasArchivadasMedico(medico.getNickname())
                        .stream().map(ConsultaArchivada::getNombre).sorted().toList());
        assertEquals(nombresEsperados.stream().sorted().toList(),
                persistencia.obtenerConsultasArchivadasPaciente(nickPaciente)
                        .stream().map(ConsultaArchivada::getNombre).sorted().toList());
        assertTrue(persistencia.obtenerTodasLasConsultasArchivadas().stream()
                .map(ConsultaArchivada::getNombre).toList().containsAll(nombresEsperados));

        List<ReservaArchivada> reservas = persistencia.obtenerReservasArchivadasConsulta(primera);
        assertEquals(1, reservas.size());
        assertEquals(nickPaciente, reservas.get(0).getPaciente().getNickname());
        assertTrue(reservas.get(0).isAsiste());
        assertEquals("Control", reservas.get(0).getMotivo());
        assertEquals("Sin hallazgos", reservas.get(0).getDiagnostico());

        ReservaArchivada archivada = persistencia.obtenerReservaArchivadaPaciente(nickPaciente, segunda);
        assertNotNull(archivada);
        assertFalse(archivada.isAsiste());
        assertNull(archivada.getMotivo());
        assertNull(archivada.getDiagnostico());
    }
}
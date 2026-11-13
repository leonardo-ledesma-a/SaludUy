
package controllers;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import servicios.DtConsultaArchivada;
import servicios.DtReservaArchivada;

/*import datatypes.DTConsultaArchivada;
import datatypes.DTReservaArchivada;
import logica.Fabrica;
import logica.IControladorUsuario;*/

@WebServlet("/consultarReservaArchivada")
public class ConsultarReservaArchivada extends HttpServlet {

    private static final long serialVersionUID = 1L;

    //private IControladorUsuario icu = Fabrica.getInstance().getIControladorUsuario();

    @Override
    protected void doGet(HttpServletRequest request,HttpServletResponse response)throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        servicios.Publicador port = config.ClienteWS.getPort();
        // Comprobamos que haya una sesión iniciada
        if (session == null || session.getAttribute("nickname") == null) {
            response.sendRedirect(
                request.getContextPath() + "/iniciarSesion");
            return;
        }

        // Solamente un paciente puede acceder a este detalle
        if (!"paciente".equals(session.getAttribute("rol"))) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN);
            return;
        }

        String nickPaciente =(String) session.getAttribute("nickname");
        String nombreConsulta =request.getParameter("nombreConsulta");
        if (nombreConsulta == null || nombreConsulta.isBlank()) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }
        // Buscamos únicamente la reserva del paciente verificado
        DtReservaArchivada reserva = port.obtenerReservaArchivadaPaciente(nickPaciente, nombreConsulta);
        		//icu.obtenerReservaArchivadaPaciente(nickPaciente, nombreConsulta);
        if (reserva == null) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }
        // Recuperamos los datos de la consulta de su propio historial
        DtConsultaArchivada consulta = port.listarConsultasArchivadasPaciente(nickPaciente).getItem().stream().filter(c -> c.getNombre().equals(nombreConsulta)).findFirst().orElse(null);
        		//icu.listarConsultasArchivadasPaciente(nickPaciente).stream().filter(c -> c.getNombre().equals(nombreConsulta)).findFirst().orElse(null);
        if (consulta == null) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }
        request.setAttribute("reservaArchivada", reserva);
        request.setAttribute("consultaArchivada", consulta);

        request.getRequestDispatcher(
            "/WEB-INF/consultarReservaArchivada.jsp"
        ).forward(request, response);
    }
}


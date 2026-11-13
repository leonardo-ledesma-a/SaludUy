package controllers;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import servicios.DtConsultaArchivada;
import servicios.DtReservaArchivada;

/*import logica.Fabrica;
import logica.IControladorUsuario;
import datatypes.DTConsultaArchivada;
import datatypes.DTReservaArchivada;*/

@WebServlet("/consultarConsultaArchivada")
public class ConsultarConsultaArchivada extends HttpServlet {
    private static final long serialVersionUID = 1L;
    //private final IControladorUsuario icu =Fabrica.getInstance().getIControladorUsuario();
    @Override
    protected void doGet(HttpServletRequest request,HttpServletResponse response)throws ServletException, IOException {
    	servicios.Publicador port = config.ClienteWS.getPort();
        HttpSession session = request.getSession(false);
        // Solamente un médico autenticado puede ver todas las reservas.
        if (session == null|| session.getAttribute("nickname") == null) {
            response.sendRedirect(request.getContextPath() + "/iniciarSesion");
            return;
        }
        if (!"medico".equals(session.getAttribute("rol"))) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN);
            return;
        }

        String nickMedico =(String) session.getAttribute("nickname");
        String nombreConsulta =request.getParameter("nombreConsulta");
        if (nombreConsulta == null || nombreConsulta.isBlank()) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }
        // Buscamos la consulta solamente dentro del historial del médico.
        DtConsultaArchivada consulta = port.listarConsultasArchivadasMedico(nickMedico).getItem().stream().filter(c -> c.getNombre().equals(nombreConsulta)).findFirst().orElse(null);
        		//icu.listarConsultasArchivadasMedico(nickMedico).stream().filter(c -> c.getNombre().equals(nombreConsulta)).findFirst().orElse(null);
        if (consulta == null) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }
        // Recuperamos las reservas desde la base histórica.
        List<DtReservaArchivada> reservas = port.listarReservasArchivadasConsultaMedico(nickMedico, nombreConsulta).getItem();
        		//icu.listarReservasArchivadasConsultaMedico(nickMedico, nombreConsulta);
        request.setAttribute("consultaArchivada", consulta);
        request.setAttribute("reservasArchivadas", reservas);
        request.getRequestDispatcher("/WEB-INF/consultarConsultaArchivada.jsp").forward(request, response);
    }
}


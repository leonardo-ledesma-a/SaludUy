
package controllers;

import java.io.IOException;
import java.util.List;

import datatypes.DTConsultaArchivada;
import datatypes.DTReservaArchivada;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import logica.Fabrica;
import logica.IControladorUsuario;

@WebServlet("/consultarConsultaArchivada")
public class ConsultarConsultaArchivada extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private final IControladorUsuario icu =Fabrica.getInstance().getIControladorUsuario();
    @Override
    protected void doGet(HttpServletRequest request,HttpServletResponse response)throws ServletException, IOException {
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
        DTConsultaArchivada consulta = icu.listarConsultasArchivadasMedico(nickMedico).stream().filter(c -> c.getNombre().equals(nombreConsulta)).findFirst().orElse(null);
        if (consulta == null) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }
        // Recuperamos las reservas desde la base histórica.
        List<DTReservaArchivada> reservas = icu.listarReservasArchivadasConsultaMedico(nickMedico, nombreConsulta);
        request.setAttribute("consultaArchivada", consulta);
        request.setAttribute("reservasArchivadas", reservas);
        request.getRequestDispatcher("/WEB-INF/consultarConsultaArchivada.jsp").forward(request, response);
    }
}


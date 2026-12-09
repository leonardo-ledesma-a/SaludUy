package controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import servicios.DtConsulta;
import servicios.DtMedico;
import servicios.DtReserva;
import servicios.UsuarioNoExisteException_Exception;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;


/**
 * Servlet implementation class DetalleConsulta
 */
@WebServlet("/consultarConsulta")
public class ConsultarConsulta extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ConsultarConsulta() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		HttpSession session = request.getSession(false);
		if (session == null) {
			response.sendRedirect(request.getContextPath() + "/iniciarSesion");
			return;
		}
		servicios.Publicador port = config.ClienteWS.getPort();
		String nombreConsulta = request.getParameter("nombreConsulta");
		if (nombreConsulta == null || nombreConsulta.isBlank()) {
			response.sendRedirect(request.getContextPath() + "/iniciarSesion");
			return;
		}
		String nickname = (String) session.getAttribute("nickname");
		try {
		    DtConsulta dc = port.seleccionarConsultaAsistida(nickname, nombreConsulta);
		    if (dc == null) {
		        response.sendRedirect(request.getContextPath() + "/mostrarConsultas");
		        return;
		    }
		    DtMedico medico = (DtMedico) port.seleccionarUsuario(dc.getNicknameMedico());
		    boolean calificado = port.yaCalificado(nickname, nombreConsulta);
		    request.setAttribute("calificado", calificado);
		    request.setAttribute("medico", medico);
		    request.setAttribute("consulta", dc);
		    request.getRequestDispatcher("/WEB-INF/consultarConsulta.jsp").forward(request, response);
		} catch (UsuarioNoExisteException_Exception e) {
		    session.setAttribute("error", e.getMessage());
		    response.sendRedirect(request.getContextPath() + "/mostrarConsultas");
		}
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		HttpSession session = request.getSession(false);
		if (session == null) {
			response.sendRedirect(request.getContextPath() + "/iniciarSesion");
			return;
		}
		servicios.Publicador port = config.ClienteWS.getPort();
		String nombreConsulta = request.getParameter("nombreConsulta");
		String nickname = (String) session.getAttribute("nickname");

		if (nombreConsulta == null || nombreConsulta.isBlank()) {
			response.sendRedirect(request.getContextPath() + "/mostrarConsultas");
			return;
		}

		String nombreCodificado =URLEncoder.encode(nombreConsulta, StandardCharsets.UTF_8);

		try {
			int calificacion = Integer.parseInt(request.getParameter("calificacion"));
			port.valorarConsulta(nickname, nombreConsulta, calificacion);
			session.setAttribute("mensaje", "Consulta calificada con éxito");
		} catch (UsuarioNoExisteException_Exception e) {
			session.setAttribute("errorGlobal", e.getMessage());
		}
		response.sendRedirect(request.getContextPath() + "/consultarConsulta?nombreConsulta=" + nombreCodificado);
	}
}

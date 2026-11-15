package controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import servicios.DtConsulta;

import servicios.DtReserva;

import java.io.IOException;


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
		HttpSession session = request.getSession(false);
		if (session == null) {
			response.sendRedirect("iniciarSesion");
			return;
		}
		servicios.Publicador port = config.ClienteWS.getPort();
		String nombreConsulta = request.getParameter("nombreConsulta");
		if (nombreConsulta == null || nombreConsulta.isBlank()) {
			response.sendRedirect("iniciarSesion");
			return;
		}
		String nickname = (String) session.getAttribute("nickname");
		DtConsulta dc = port.seleccionarConsultaAsistida(nickname,nombreConsulta);
		if (dc == null) {
			response.sendRedirect("iniciarSesion");
			return;
		}	
		request.setAttribute("consulta", dc);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session = request.getSession(false);
		servicios.Publicador port = config.ClienteWS.getPort();
		String nombreConsulta = request.getParameter("nombreConsulta");
		String nickname = (String) session.getAttribute("nickname");
		String calif = (String) request.getParameter("calificacion");
		int calificacion = Integer.parseInt(calif);
		port.valorarConsulta(nickname, nombreConsulta, calificacion);
		session.setAttribute("mensaje", "Consulta calificada con éxito");
		response.sendRedirect(request.getContextPath() + "/consultarConsulta?nombreConsulta=" + nombreConsulta);
	}

}

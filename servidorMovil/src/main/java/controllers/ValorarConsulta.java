package controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import servicios.DtPaciente;

import java.io.IOException;
import java.util.Arrays;

/**
 * Servlet implementation class ValorarConsulta
 */
@WebServlet("/valorarConsulta")
public class ValorarConsulta extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ValorarConsulta() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		HttpSession session = request.getSession(false);
		servicios.Publicador port = config.ClienteWS.getPort();
		String nombreConsulta = request.getParameter("nombreConsulta");
		String nickname = (String) session.getAttribute("nickname");
		DtPaciente paciente = (DtPaciente) port.seleccionarUsuario(nickname);
		String calif = (String) request.getParameter("calificacion");
		int calificacion = Integer.parseInt(calif);
		port.valorarConsulta(nickname, nombreConsulta, calificacion);
		request.setAttribute("reservas", paciente.getReservas());
		
		
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}

package controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import servicios.DtConsulta;
import servicios.DtDetalleConsulta;
import servicios.DtReserva;
import servicios.NoExisteDetalleConsultaException_Exception;
import servicios.UsuarioNoExisteException_Exception;

import java.io.IOException;
import java.util.Arrays;

/**
 * Servlet implementation class ConsultarReserva
 */
@WebServlet("/consultarReserva")
public class ConsultarReserva extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ConsultarReserva() {
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session = request.getSession(false);
		String rol = (session == null) ? null : (String) session.getAttribute("rol");
		servicios.Publicador port = config.ClienteWS.getPort();

		
		String nombreConsulta = (String) request.getParameter("nombreConsulta");
		if (nombreConsulta == null || nombreConsulta.isBlank()) {
			response.sendRedirect(request.getContextPath() + "/consultarConsulta");
			return;
		}
		
		DtConsulta consulta = (DtConsulta) port.seleccionarConsulta(nombreConsulta);
		
		if (consulta == null) {
			response.sendRedirect(request.getContextPath() + "/consultarConsulta");
			return;
		}
		
		String nickname = (session == null) ? null : (String) session.getAttribute("nickname");
		
		if (rol == null) {
			response.sendRedirect(request.getContextPath() + "/inicio");
			return;
		}
		
		DtReserva reserva = null;

		if ("paciente".equals(rol)) {
			try {
				reserva = port.seleccionarReserva(nickname, nombreConsulta);
			} catch (UsuarioNoExisteException_Exception e) {
				reserva = null;
			}
			
		} else if ("medico".equals(rol)) {
			String nicknamePaciente = (String) request.getParameter("nicknamePaciente");
			for (DtReserva r : consulta.getReservas()) {
				if (r.getNicknamePaciente().equals(nicknamePaciente)) {
					reserva = r;
					break;
				}
			}
		}
		
		if (reserva == null) {
			response.sendRedirect(request.getContextPath() + "/inicio");
			return;
		}
		
		DtDetalleConsulta detalle = null;
		boolean asistio = false;
		try {
			detalle = port.consultarDetalleConsulta(reserva);
			asistio = detalle.isAsistencia();
			request.setAttribute("tieneDetalle", true);
		} catch (NoExisteDetalleConsultaException_Exception e) {
			request.setAttribute("tieneDetalle", false);
		} catch (UsuarioNoExisteException_Exception ex) {
			response.sendRedirect(request.getContextPath() + "/inicio");
			return;
		}

		
		String[] especialidades = (String[]) port.getNombreEspecialidades().getItem().toArray(new String[0]);
		Arrays.sort(especialidades,  String.CASE_INSENSITIVE_ORDER);
		request.setAttribute("detalle", detalle);
		request.setAttribute("asistio", asistio);
		request.setAttribute("especialidades", especialidades);
		request.setAttribute("reserva", reserva);
		request.setAttribute("consulta", consulta);
		request.getRequestDispatcher("/WEB-INF/consultarReserva.jsp").forward(request, response);
}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}

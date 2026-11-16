package controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import servicios.UsuarioNoExisteException_Exception;
import servicios.YaExisteDetalleConsultaException_Exception;

import java.io.IOException;

/**
 * Servlet implementation class AltaDetalle
 */
@WebServlet("/altaDetalle")
public class AltaDetalle extends HttpServlet {

    public AltaDetalle() {
        super();
    }
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		request.getRequestDispatcher("WEB-INF/altaDetalle.jsp").forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		HttpSession sesion = request.getSession(false);
		String rol = (sesion == null) ? null : (String) sesion.getAttribute("rol");
		
		servicios.Publicador port = config.ClienteWS.getPort();
		
		
		if (!"medico".equals(rol)) {
			response.sendRedirect(request.getContextPath() + "/inicio");
			return;
		}
		
		String nickMedico = (String) sesion.getAttribute("nickname");
		String nickPaciente = request.getParameter("nicknamePaciente").strip();
		String nomConsulta = request.getParameter("nombreConsulta");
		boolean asistencia = (request.getParameter("no_asistio") != null) ? false : true; //si se marcó el checkbox, no es null y no asistió
		String motivo;
		String diagnostico;
		
		if (!asistencia) {
			diagnostico = "";
			motivo = "";
		}else {
			motivo = request.getParameter("motivo");
			diagnostico = request.getParameter("diagnostico");
		}
		
		System.out.println(nickMedico);
		System.out.println(nickPaciente);
		System.out.println(nomConsulta);
		System.out.println(asistencia);
		System.out.println(motivo);
		System.out.println(diagnostico);
		
		try {
			port.altaDetallesConsulta(nickMedico, nickPaciente, nomConsulta, asistencia, motivo, diagnostico);
			if (!asistencia) {
				response.sendRedirect(request.getContextPath() + "/inicio");
			}else {
				request.setAttribute("preguntarMed", Boolean.TRUE);
				request.getRequestDispatcher("WEB-INF/altaDetalle.jsp").forward(request, response);

			}
		} catch (UsuarioNoExisteException_Exception | YaExisteDetalleConsultaException_Exception e) {
			request.setAttribute("error", e.getMessage());
			request.getRequestDispatcher("WEB-INF/altaDetalle.jsp").forward(request, response);
		}
		
	}

}

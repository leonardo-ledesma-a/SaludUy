package controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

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
		
		String motivo = request.getParameter("motivo");
		String diagnostico = request.getParameter("diagnostico");
		
	}

}

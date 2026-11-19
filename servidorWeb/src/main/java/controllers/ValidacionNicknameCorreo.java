package controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Servlet implementation class ValidacionNickCorreo
 */
@WebServlet("/validacionNicknameCorreo")
public class ValidacionNicknameCorreo extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
 
    public ValidacionNicknameCorreo() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		servicios.Publicador port = config.ClienteWS.getPort();
		
		response.setContentType("text/plain");
		response.setCharacterEncoding("UTF-8");
		
		String campo = request.getParameter("campo");
		String valor_campo = request.getParameter("valor");
		String mensaje = "";
		
		if ((valor_campo == null) || (valor_campo.isBlank())) { 
			return;
		}
			
		if ("correo".equals(campo)) {
			if (port.existeCorreo(valor_campo)) {
				mensaje = "Correo no disponible";
			} else {
				mensaje = "Correo disponible";
			}
		} else if ("nickname".equals(campo)) {
			if (port.existeNickname(valor_campo)) {
				mensaje = "Nickname no disponible";
			} else {
				mensaje = "Nickname disponible";
			}
		} else {
				return;
		}

		response.getWriter().write(mensaje);
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}

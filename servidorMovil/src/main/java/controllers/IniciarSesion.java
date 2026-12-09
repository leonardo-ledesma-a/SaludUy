package controllers;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import servicios.DtUsuario;
import servicios.UsuarioContrasenaInvalidaException_Exception;
import servicios.UsuarioNoExisteException_Exception;

@WebServlet("/iniciarSesion")
public class IniciarSesion extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	public IniciarSesion() {
	}
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
		HttpSession sesion = request.getSession(false);
		if (sesion != null) {
			response.sendRedirect(request.getContextPath() + "/inicio");
		} else {
		request.getRequestDispatcher("WEB-INF/iniciarSesion.jsp").forward(request, response);
		}
	}
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String nickname = request.getParameter("nickname");
		String contrasena = request.getParameter("contrasena");
		
		servicios.Publicador port = config.ClienteWS.getPort();
		try {
			String rol = port.verificarCredenciales(nickname, contrasena);
			if ("paciente".equals(rol)) {
				DtUsuario dtu = port.seleccionarUsuario(nickname);
				String foto = (dtu != null) ? dtu.getFoto() : null;
				HttpSession sesion = request.getSession();
				sesion.setAttribute("nickname", nickname);
				sesion.setAttribute("rol", rol);
				sesion.setAttribute("foto", foto);
				response.sendRedirect(request.getContextPath() + "/inicio");
			} else {
				request.setAttribute("error", "Usuario o contraseña incorrectos");
				request.getRequestDispatcher("WEB-INF/iniciarSesion.jsp").forward(request, response);
			}
		} catch (UsuarioContrasenaInvalidaException_Exception 
				|UsuarioNoExisteException_Exception e) {
			request.setAttribute("error", e.getMessage());
			request.getRequestDispatcher("WEB-INF/iniciarSesion.jsp").forward(request, response);
		}
		
		
		
	}
}

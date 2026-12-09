package controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

import excepciones.ContrasenaConfirmarException;
import excepciones.UsuarioContrasenaInvalidaException;
import logica.IControladorUsuario;
import logica.Fabrica;
/**
 * Servlet implementation class ModificarContrasena
 */
@WebServlet("/modificarContrasena")
public class ModificarContrasena extends HttpServlet {
	private static final long serialVersionUID = 1L;
    private IControladorUsuario ICU;
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ModificarContrasena() {
        super();
    	ICU = Fabrica.getInstance().getIControladorUsuario();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub

		request.getRequestDispatcher("/WEB-INF/modificarContrasena.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		HttpSession session = request.getSession(false);
		String nickname = (String) session.getAttribute("nickname");
		String contrasenaActual = (String) request.getParameter("actual");
		String contrasenaNueva = (String) request.getParameter("nueva");
		String contrasenaNuevaConfirmar = (String) request.getParameter("confirmar");
		try {
		String verificar = ICU.verificarCredenciales(nickname, contrasenaActual);
		if (verificar != null) {
		if (!contrasenaNueva.equals(contrasenaNuevaConfirmar)) {
			session.setAttribute("errorGlobal", "Las contraseñas no coincide.");
		}
		else{
			ICU.modificarContrasena(nickname, contrasenaNueva, contrasenaNuevaConfirmar);	
			session.setAttribute("mensaje", "Contraseña modificada con éxito");
		}
		}
		}
		catch (UsuarioContrasenaInvalidaException e){
			session.setAttribute("errorGlobal", "La contraseña ingresada es inválida.");
			request.getRequestDispatcher("/WEB-INF/modificarContrasena.jsp").forward(request, response);
		}
		catch (ContrasenaConfirmarException e) {
			session.setAttribute("errorGlobal", "Las contrasenas no coinciden.");
			request.getRequestDispatcher("/WEB-INF/modificarContrasena.jsp").forward(request, response);
		}
		doGet(request, response);
	}
	}

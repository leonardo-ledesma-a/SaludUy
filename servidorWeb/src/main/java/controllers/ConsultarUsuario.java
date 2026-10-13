package controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.time.LocalDate;

import logica.Fabrica;
import logica.IControladorUsuario;

import java.util.Arrays;
import java.util.List;
import datatypes.DTUsuario;
import datatypes.Mes;
import datatypes.DTMedico;


/**
 * Servlet implementation class ConsultarUsuario
 */
@WebServlet("/ConsultarUsuario")
public class ConsultarUsuario extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private IControladorUsuario icu;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ConsultarUsuario() {
    	icu=Fabrica.getInstance().getIControladorUsuario();
    }
	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String nickUsuario= request.getParameter("nick");
		if(nickUsuario==null) {
			List<String>usuarios= icu.listarUsuarios();
			request.setAttribute("usuarios", usuarios);
			request.getRequestDispatcher("/html/consultarUsuario.jsp").forward(request, response);
		}
		else{ 
			HttpSession sesion = request.getSession(false); //veo si es alguien q inicio sesion
			String nickLogueado = null;
			if (sesion != null)
				nickLogueado = (String) sesion.getAttribute("nickLogueado"); //si inicio sesion obtengo su nick
			boolean perfilDeSiMismo = nickUsuario.equals(nickLogueado); //veo si quiere ver su propia info
			DTUsuario dtu= icu.seleccionarUsuario(nickUsuario);
			if (dtu == null) {
			    response.sendError(HttpServletResponse.SC_NOT_FOUND);
			    return;
			}
			request.setAttribute("usuario", dtu);
			request.setAttribute("perfilDeSiMismo", perfilDeSiMismo);
			System.out.println(dtu.getClass().getName());
			if (dtu instanceof DTMedico)
				request.getRequestDispatcher("/html/perfilMedico.jsp").forward(request, response);
			else
				request.getRequestDispatcher("/html/perfilPaciente.jsp").forward(request, response);
		}
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}

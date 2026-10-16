package controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

import logica.Fabrica;
import logica.IControladorUsuario;
import datatypes.DTUsuario;
import datatypes.DTPaciente;
import datatypes.DTMedico;
import logica.IControladorEspecialidad;

/**
 * Servlet implementation class ModificarUsuario
 */
@WebServlet("/perfil")
public class Perfil extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private	IControladorUsuario icu;
	private IControladorEspecialidad ice;
	
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Perfil() {
        super();
        // TODO Auto-generated constructor stub
        icu = Fabrica.getInstance().getIControladorUsuario();
        ice = Fabrica.getInstance().getIControladorEspecialidad();
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		HttpSession session = request.getSession(false);
		String nick = (String) session.getAttribute("nickname");
		String rol = (String) session.getAttribute("rol");
		if (request.getAttribute("nickname").equals(session.getAttribute("nickname"))) {
		request.setAttribute("perfilDeSiMismo", true);
		DTUsuario dtu = icu.seleccionarUsuario(nick);
		request.setAttribute("usuario", dtu);
		if ("medico".equals(rol)) {
			String[] listaEsp = ice.getNombreEspecialidades();
			request.setAttribute("especialidades", listaEsp);
			request.getRequestDispatcher("WEB-INF/perfilMedico.jsp").forward(request, response);
		}
		else {
			request.setAttribute("usuario", dtu);
			request.getRequestDispatcher("WEB-INF/perfilMedico.jsp").forward(request, response);
		}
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

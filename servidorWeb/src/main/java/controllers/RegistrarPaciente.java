package controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import logica.IControladorUsuario;

import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import excepciones.UsuarioRepetidoException;

/**
 * Servlet implementation class RegistrarPaciente
 */
@WebServlet("/registrarUsuario")
public class RegistrarPaciente extends HttpServlet {
	private IControladorUsuario ICU;
	private static final long serialVersionUID = 1L;

       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public RegistrarPaciente() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String nickname = request.getParameter("nickname");
		String nombre = request.getParameter("nombre");
		String apellido = request.getParameter("apellido");
		String correo = request.getParameter("correo");
		DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd-MM-yyyy");
		LocalDate fechaNac = LocalDate.parse(request.getParameter("fechaNac"), formato);
		String ci = request.getParameter("ci");
		String antecedentes = request.getParameter("antecedentes");
		String contrasena = request.getParameter("contrasena");
		String foto = request.getParameter("foto");
		
		try {
	
		ICU.altaPaciente(nickname, nombre, apellido, correo, fechaNac, ci, fechaNac, antecedentes, contrasena, foto);
		
		HttpSession sesion = request.getSession();
		sesion.setAttribute("nickname", nickname);
		sesion.setAttribute("rol", "paciente");
		response.sendRedirect(request.getContextPath() + "/inicio");
		
		} catch (UsuarioRepetidoException e){ 
			
		request.setAttribute("error", e.getMessage());
		request.getRequestDispatcher("WEB-INF/registarPaciente.jsp").forward(request, response);
		
		}

	}	
}

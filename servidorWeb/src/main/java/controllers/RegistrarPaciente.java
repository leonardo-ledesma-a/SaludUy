package controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import logica.Fabrica;
import logica.IControladorUsuario;

import java.io.File;
import java.util.List;
import java.util.UUID;
import jakarta.servlet.http.Part;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import excepciones.UsuarioRepetidoException;

/**
 * Servlet implementation class RegistrarPaciente
 */
@WebServlet("/registrarPaciente")
@MultipartConfig(maxFileSize = 5 * 1024 * 1024)
public class RegistrarPaciente extends HttpServlet {
	
	private IControladorUsuario ICU;
	private static final long serialVersionUID = 1L;

       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public RegistrarPaciente() {
        ICU = Fabrica.getInstance().getIControladorUsuario();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		request.getRequestDispatcher("WEB-INF/registrarPaciente.jsp").forward(request, response);;
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String nickname = request.getParameter("nickname");
		String nombre = request.getParameter("nombre");
		String apellido = request.getParameter("apellido");
		String correo = request.getParameter("correo");
		LocalDate fechaNac = LocalDate.parse(request.getParameter("fechaNac"));
		String ci = request.getParameter("ci");
		String antecedentes = request.getParameter("antecedentes");
		String contrasena = request.getParameter("contrasena");
		
		Part foto = request.getPart("foto");
		String nombreArchivo = null;
		if (foto != null && foto.getSize() > 0) {
			String nombreOriginal = foto.getSubmittedFileName();
			String extension = nombreOriginal.substring(nombreOriginal.lastIndexOf("."));
			
		    if (!List.of(".jpg", ".jpeg", ".png").contains(extension)) {
	                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Formato no permitido.");
	                return;
		    }
		       
			nombreArchivo = nickname + extension;
			
			String rutaAbsoluta = getServletContext().getRealPath("/img/fotoUsr");
		    foto.write(rutaAbsoluta);
		}
		try {
	
		ICU.altaPaciente(nickname, nombre, apellido, correo, fechaNac, ci, fechaNac, antecedentes, contrasena, nombreArchivo);
		HttpSession sesion = request.getSession();
		sesion.setAttribute("nickname", nickname);
		sesion.setAttribute("rol", "paciente");
		response.sendRedirect(request.getContextPath() + "/inicio");
		
		} catch (UsuarioRepetidoException e){ 
			
		request.setAttribute("error", e.getMessage());
		request.getRequestDispatcher("registarPaciente.jsp").forward(request, response);
		
		}

	}	
}

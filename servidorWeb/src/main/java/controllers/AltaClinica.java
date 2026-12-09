package controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.http.Part;

import servicios.ClinicaRepetidaException_Exception;
import servicios.DtMedico;
import servicios.IOException_Exception;
import servicios.UsuarioNoExisteException_Exception;

import java.io.IOException;
import java.io.File;
import java.io.InputStream;
import java.util.List;




/**
 * Servlet implementation class AltaClinica
 */
@WebServlet("/altaClinica") 
@MultipartConfig(maxFileSize = 5 * 1024 * 1024)
public class AltaClinica extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public AltaClinica() {
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		//usamos el doGet para obtener la sesion iniciada y ver si es de un medico
		HttpSession sesion = request.getSession(false);
		String rol = (sesion == null) ? null : (String) sesion.getAttribute("rol");
		if (!"medico".equals(rol)) {
			response.sendRedirect(request.getContextPath() + "/inicio");
			return;
		}
		request.getRequestDispatcher("/WEB-INF/altaClinica.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		//volvemos a chequear sesion
		HttpSession sesion = request.getSession(false);
		servicios.Publicador port = config.ClienteWS.getPort();
		if (sesion == null) {
			response.sendRedirect(request.getContextPath() + "/inicio");
			return;
		}
		String nickname = (String) sesion.getAttribute("nickname");
		if (nickname == null) {
			response.sendRedirect(request.getContextPath() + "/inicio");
			return;
		}
		boolean esMedico;
		try {
			esMedico = port.seleccionarUsuario(nickname) instanceof DtMedico;
		} catch (UsuarioNoExisteException_Exception e) {
			response.sendRedirect(request.getContextPath() + "/inicio");
			return;
		}
		if(!esMedico) {
			response.sendRedirect(request.getContextPath() + "/inicio");
			return;
		} 

		String nombreClinica= request.getParameter("nombreClinica").trim();
		String descripcion= request.getParameter("descripcion");
		String direccion= request.getParameter("direccion");
		float costoTicketMedicamento= Float.parseFloat(request.getParameter("costoTicketMedicamento"));
		float costoOrdenConsulta= Float.parseFloat(request.getParameter("costoOrdenConsulta"));
		String sitioWeb= request.getParameter("sitioWeb");
		if (sitioWeb != null && sitioWeb.isBlank()) { 
		    sitioWeb = "";
		}
		
		Part foto = request.getPart("foto");
		String nombreOriginal = (foto != null) ? foto.getSubmittedFileName() : null;
		String nombreArchivo = "defaultClinica.jpg";
		
		//Si subió una foto, la mando al servidor central
		if (nombreOriginal != null && !nombreOriginal.isBlank()) {
			
			int ultimoPunto = nombreOriginal.lastIndexOf(".");
			if (ultimoPunto <= 0 || ultimoPunto == nombreOriginal.length() - 1) {
				request.setAttribute("errorFormato", "El archivo no tiene una extensión válida");
				request.getRequestDispatcher("/WEB-INF/altaClinica.jsp").forward(request, response);
				return;
			}
			
			String extension = nombreOriginal.substring(ultimoPunto).toLowerCase();
		
			if (!List.of(".jpg", ".jpeg", ".png").contains(extension)) {
				request.setAttribute("errorFormato", "El formato debe ser jpg, jpeg o png");
				request.getRequestDispatcher("/WEB-INF/altaClinica.jsp").forward(request, response);
				return;
			}
			
			byte[] contenido;
			
			try (InputStream input = foto.getInputStream()) {
				contenido = input.readAllBytes();
			}
			
			try {
				nombreArchivo = port.guardarImagen(contenido, nombreOriginal);
			} catch (IOException_Exception e) {
				request.setAttribute("errorFormato", "No se pudo guardar la imagen");
				request.getRequestDispatcher("/WEB-INF/altaClinica.jsp").forward(request, response);
				return;
			}
		}
		try {
			port.altaClinica(nombreClinica, descripcion, direccion, costoTicketMedicamento, costoOrdenConsulta, sitioWeb, nombreArchivo);
			sesion.setAttribute("mensaje", "Alta de clínica realizada con éxito");
			response.sendRedirect(request.getContextPath() + "/inicio");
			return;
		}
		catch (ClinicaRepetidaException_Exception e) {
			request.setAttribute("error", e.getMessage());
			request.getRequestDispatcher("/WEB-INF/altaClinica.jsp").forward(request, response);
		}
		
	}

}

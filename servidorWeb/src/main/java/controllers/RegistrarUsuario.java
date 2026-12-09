package controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.Part;
import servicios.IOException_Exception;
import servicios.Mes;
import servicios.UsuarioRepetidoException_Exception;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.glassfish.pfl.dynamic.codegen.spi.ImportList;

import java.io.IOException;
import java.io.InputStream;
import java.time.LocalDate;



/**
 * Servlet implementation class RegistrarPaciente
 */
@WebServlet("/registrarUsuario")
@MultipartConfig(maxFileSize = 5 * 1024 * 1024)
public class RegistrarUsuario extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private static final String defaultImgMed = "defaultMedico.jpg";
	private static final String defaultImgPac = "defaultPaciente.jpg";

    /**
     * @see HttpServlet#HttpServlet()
     */
    public RegistrarUsuario() {
    }
	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		servicios.Publicador port = config.ClienteWS.getPort();
		String rol = request.getParameter("rol");
		if ("paciente".equals(rol)) {
		request.getRequestDispatcher("/WEB-INF/registrarPaciente.jsp").forward(request, response);}
		else if ("medico".equals(rol)){
		request.setAttribute("listaEsp", port.getNombreEspecialidades().getItem().toArray(new String[0]));
		request.getRequestDispatcher("/WEB-INF/registrarMedico.jsp").forward(request, response);}
	}
	
	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		servicios.Publicador port = config.ClienteWS.getPort();
		String rol = request.getParameter("rol");
		String nickname = request.getParameter("nickname");
		String nombre = request.getParameter("nombre");
		String apellido = request.getParameter("apellido");
		String correo = request.getParameter("correo");
		String contrasena = request.getParameter("contrasena");
		String confContrasena = request.getParameter("confContrasena");
		
		if (!contrasena.equals(confContrasena)) {
			request.setAttribute("error", "La contraseña y la confirmación no coinciden.");
			if ("medico".equals(rol)) {
				request.setAttribute("listaEsp", port.getNombreEspecialidades().getItem().toArray(new String[0]));
				request.getRequestDispatcher("/WEB-INF/registrarMedico.jsp").forward(request, response);
				return;
			} else {
				request.getRequestDispatcher("/WEB-INF/registrarPaciente.jsp").forward(request, response);
				return;
			}
		}

		Part foto = request.getPart("foto");
		String nombreOriginal = (foto != null) ? foto.getSubmittedFileName() : null ;
		String nombreArchivo = null;
		//Si subió foto, la guardo en el servidor central
		if (nombreOriginal != null && !nombreOriginal.isBlank() ) {
		    int ultimoPunto = nombreOriginal.lastIndexOf(".");
			if (ultimoPunto <= 0 || ultimoPunto == nombreOriginal.length() - 1) {
				request.setAttribute("errorFormato", "El archivo no tiene una extensión válida");
				volverAlFormulario(request, response, port, rol);
				return;
			}
			
			String extension = nombreOriginal.substring(ultimoPunto).toLowerCase();
		
			if (!List.of(".jpg", ".jpeg", ".png").contains(extension)) {
				request.setAttribute("errorFormato", "El formato debe ser jpg, jpeg o png");
				volverAlFormulario(request, response, port, rol);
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
				volverAlFormulario(request, response, port, rol);
				return;
			}
		    
		}
		
	
		if ("paciente".equals(rol)){
			
			LocalDate fechaNac = LocalDate.parse(request.getParameter("fechaNac"));
			String ci = request.getParameter("ci");
			String antecedentes = request.getParameter("antecedentes");
			if (nombreArchivo == null){
				nombreArchivo = defaultImgPac;
			}
			try {
				//Doy de alta y redirijo hacia inicio
				port.altaPaciente(nickname, nombre, apellido, correo, fechaNac.toString(), ci, LocalDate.now().toString(), antecedentes, contrasena, nombreArchivo);
				HttpSession sesion = request.getSession();
				sesion.setAttribute("nickname", nickname);
				sesion.setAttribute("rol", rol);
				sesion.setAttribute("foto", nombreArchivo);
				response.sendRedirect(request.getContextPath() + "/inicio");
			} catch (UsuarioRepetidoException_Exception e){ 
				request.setAttribute("error", e.getMessage());
				request.getRequestDispatcher("/WEB-INF/registrarPaciente.jsp").forward(request, response);
				
			}
		}
		
		if ("medico".equals(rol)){
		
			String nroRegistro = request.getParameter("nroReg");
			Mes licencia = Mes.values()[Integer.parseInt(request.getParameter("meses"))];
			String pagWeb = request.getParameter("linkWeb");
			if (pagWeb != null && pagWeb.isBlank()) { 
			    pagWeb = "";
			}
			String[] marcadas = request.getParameterValues("especialidades");
			List<String> espSeleccionadas = (marcadas != null) ? Arrays.asList(marcadas) : new ArrayList<>();
			float porAdic = Float.parseFloat(request.getParameter("costo"));
			if (nombreArchivo == null){
				nombreArchivo = defaultImgMed;
			}
			try {
				servicios.StringArray arregloEsp = new servicios.StringArray();
	        	arregloEsp.getItem().addAll(espSeleccionadas);
				port.altaMedico(nickname, nombre, apellido, correo, nroRegistro, licencia, porAdic, pagWeb, arregloEsp, contrasena, nombreArchivo);
				HttpSession sesion = request.getSession();
				sesion.setAttribute("nickname", nickname);
				sesion.setAttribute("rol", rol);
				sesion.setAttribute("foto", nombreArchivo);
				response.sendRedirect(request.getContextPath() + "/inicio");
			} catch (UsuarioRepetidoException_Exception e) {	
				request.setAttribute("error", e.getMessage());
				request.setAttribute("listaEsp", port.getNombreEspecialidades().getItem().toArray(new String[0]));
				request.getRequestDispatcher("/WEB-INF/registrarMedico.jsp").forward(request, response);
			}
		}
	}
	
	private void volverAlFormulario(HttpServletRequest request, HttpServletResponse response, servicios.Publicador port, String rol) throws ServletException, IOException {
		if ("medico".equals(rol)) {
			request.setAttribute("listaEsp", port.getNombreEspecialidades().getItem().toArray(new String[0]));

			request.getRequestDispatcher("/WEB-INF/registrarMedico.jsp").forward(request, response);
		} else {
			request.getRequestDispatcher("/WEB-INF/registrarPaciente.jsp").forward(request, response);
		}
	}

}
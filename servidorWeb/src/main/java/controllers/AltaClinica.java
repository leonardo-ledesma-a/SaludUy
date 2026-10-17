package controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.http.Part;


import java.nio.file.Files;
import java.nio.file.Path;
import java.util.UUID;
import java.io.IOException;
import java.util.List;
import java.io.File;

import logica.IControladorClinica;
import logica.IControladorUsuario;

import logica.Fabrica;
import datatypes.DTMedico;


import excepciones.ClinicaRepetidaException;

/**
 * Servlet implementation class AltaClinica
 */
@WebServlet("/AltaClinica") 
@MultipartConfig
public class AltaClinica extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private IControladorClinica icc;
	
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public AltaClinica() {
        icc = Fabrica.getInstance().getIControladorClinica();
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		//usamos el doGet para obtener la sesion iniciada y ver si es de un medico
		HttpSession sesion = request.getSession(false);
		if (sesion == null) {
			response.sendRedirect(request.getContextPath() + "/inicio");
			return;
		}
		String nickname = (String) sesion.getAttribute("nickname");
		IControladorUsuario icu= Fabrica.getInstance().getIControladorUsuario();
		boolean esMedico= icu.seleccionarUsuario(nickname) instanceof DTMedico;
		if(!esMedico) {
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
		if (sesion == null) {
			response.sendRedirect(request.getContextPath() + "/inicio");
			return;
		}
		String nickname = (String) sesion.getAttribute("nickname");
		IControladorUsuario icu= Fabrica.getInstance().getIControladorUsuario();
		boolean esMedico= icu.seleccionarUsuario(nickname) instanceof DTMedico;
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
		if (sitioWeb != null && sitioWeb.isBlank()) { //por si no tiene sitio web para evitar probelmas con ""
		    sitioWeb = null;
		}
		Part foto = request.getPart("foto"); //recibimos el archivo temporalemnte en una variable
		//obtenemos el nombre original
		String nombreOriginal;
		if (foto != null) { //chequeamos q hayamos recibido realmente la foto
		    nombreOriginal = foto.getSubmittedFileName();
		} else {
		    nombreOriginal = null;
		}
		String ruta = null; //variable q contendra la dir de la imagen
		if (nombreOriginal != null && !nombreOriginal.isBlank()) { //como es opcional la imagen chequeamos
			//obtenemos la extension del archivo y lo convertimos a .png, si el usuario sube otro archivo ej PNG lo podemos reconocer como png 
			String extension = nombreOriginal.substring(nombreOriginal.lastIndexOf(".")).toLowerCase();
		    //verificamos q el formato este en la lista que nosotros elegimos como formatos posibles
			if (!List.of(".jpg", ".jpeg", ".png").contains(extension)) {
				request.setAttribute("error", "El formato debe ser jpg, jpeg o png.");
				request.getRequestDispatcher("/WEB-INF/altaClinica.jsp").forward(request, response); //volvemos amostrar el formulario si hubo error
				return;
			}
			//generamos nombnre unico para el archivo q contiene la foto
			String nombreArchivo = UUID.randomUUID().toString() + extension;
			//creamos ahora si la ruta (q contiene la imagen)q se le pasara al controlador
			ruta = "img/" + nombreArchivo;
			//obtenemos la dir de la carpeta d nuestras imagenes
			String rutaCarpeta = getServletContext().getRealPath("/img");
			//crear la carpeta si no existe
			Files.createDirectories(Path.of(rutaCarpeta));
			//guardamos la foto en la carpeta
			foto.write(new File(rutaCarpeta, nombreArchivo).getAbsolutePath());
		}
		try {
			icc.altaClinica(nombreClinica, descripcion, direccion, costoTicketMedicamento, costoOrdenConsulta, sitioWeb,ruta);
			sesion.setAttribute("mensaje", "Alta de clínica realizada con éxito");
			response.sendRedirect(request.getContextPath() + "/inicio");
			return;
		}
		catch (ClinicaRepetidaException e) {
			request.setAttribute("error", e.getMessage());
			request.getRequestDispatcher("/WEB-INF/altaClinica.jsp").forward(request, response);
		}
		
	}

}

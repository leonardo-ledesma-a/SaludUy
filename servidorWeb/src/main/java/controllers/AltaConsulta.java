package controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.Part;

import servicios.ConsultaRepetidaException_Exception;
import servicios.DtDiaConsulta;
import servicios.FechaNoCoincideException_Exception;
import servicios.IOException_Exception;
import servicios.MedicoNoTieneEspecialidadException_Exception;
import servicios.UsuarioNoExisteException_Exception;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.time.LocalDate;

import java.util.Comparator;
import java.util.List;


/**
 * Servlet implementation class AltaConsulta
 */
@MultipartConfig(maxFileSize = 5 * 1024 * 1024)
@WebServlet("/altaConsulta")
public class AltaConsulta extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public AltaConsulta() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		// TODO Auto-generated method stub

		HttpSession sesion = request.getSession(false);
		String nickMedico = (sesion == null) ? null : (String) sesion.getAttribute("nickname");
		servicios.Publicador port = config.ClienteWS.getPort();
		
		String rol = (sesion == null) ? null : (String) sesion.getAttribute("rol");
		if (nickMedico == null || !"medico".equals(rol)) {
			response.sendRedirect(request.getContextPath() + "/inicio");
			return;
		}
		
		List<DtDiaConsulta> lista = port.listarDiasConsultas().getItem();
		lista.sort(Comparator.comparing(DtDiaConsulta::getDia)); //Los ordeno en orden semanal
		String nombreDiaURL = request.getParameter("nombreDia");
		request.setAttribute("diasConsulta", lista);
		request.setAttribute("nomDiaConsulta", nombreDiaURL);
		request.getRequestDispatcher("WEB-INF/altaConsulta.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

	    HttpSession sesion = request.getSession(false);
	    String nickMedico = (sesion == null) ? null : (String) sesion.getAttribute("nickname");
	    String rol = (sesion == null) ? null : (String) sesion.getAttribute("rol");
	    servicios.Publicador port = config.ClienteWS.getPort();

	    if (nickMedico == null || !"medico".equals(rol)) {
	        response.sendRedirect(request.getContextPath() + "/inicio");
	        return;
	    }

	    String nombre = request.getParameter("nombreConsulta").trim();
	    LocalDate fecha = LocalDate.parse(request.getParameter("fecha"));
	    LocalDate fechaHoy = LocalDate.now();
	    if (fecha.isBefore(fechaHoy)) {
	    	request.setAttribute("error", "La fecha no puede ser anterior a la actual");
	        List<DtDiaConsulta> lista = port.listarDiasConsultas().getItem();
	        lista.sort(Comparator.comparing(DtDiaConsulta::getDia));
	        request.setAttribute("diasConsulta", lista);
	        request.getRequestDispatcher("/WEB-INF/altaConsulta.jsp").forward(request, response);
	        return;
	    	
	    };
	    int nroSala = Integer.parseInt(request.getParameter("numSala"));
	    int nroDisp = Integer.parseInt(request.getParameter("nroDisp"));
	    String nomDiaConsulta = request.getParameter("nomDiaConsulta");
	    
	    Part foto = request.getPart("foto");
		String nombreOriginal = (foto != null) ? foto.getSubmittedFileName() : null;
		String nombreArchivo = "defaultConsulta.jpg";
		
		//Si subió una foto, la mando al servidor central
		if (nombreOriginal != null && !nombreOriginal.isBlank()) {
			
			int ultimoPunto = nombreOriginal.lastIndexOf(".");
			if (ultimoPunto <= 0 || ultimoPunto == nombreOriginal.length() - 1) {
				request.setAttribute("errorFormato", "El archivo no tiene una extensión válida");
				request.getRequestDispatcher("/WEB-INF/altaConsulta.jsp").forward(request, response);
				return;
			}
			
			String extension = nombreOriginal.substring(ultimoPunto).toLowerCase();
		
			if (!List.of(".jpg", ".jpeg", ".png").contains(extension)) {
				request.setAttribute("errorFormato", "El formato debe ser jpg, jpeg o png");
				request.getRequestDispatcher("/WEB-INF/altaConsulta.jsp").forward(request, response);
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
				request.getRequestDispatcher("/WEB-INF/altaConsulta.jsp").forward(request, response);
				return;
			}
		}

	    try {
	    	port.altaConsulta(nombre, fecha.toString(), nroSala, nroDisp, nickMedico, nomDiaConsulta, nombreArchivo);
	        sesion.setAttribute("mensaje", "Alta de consulta realizada con éxito");
	        response.sendRedirect(request.getContextPath() + "/inicio");
	    }
	    catch (FechaNoCoincideException_Exception | MedicoNoTieneEspecialidadException_Exception | ConsultaRepetidaException_Exception | UsuarioNoExisteException_Exception e) {
	        request.setAttribute("error", e.getMessage());
	        List<DtDiaConsulta> lista = port.listarDiasConsultas().getItem();
	        lista.sort(Comparator.comparing(DtDiaConsulta::getDia));
	        request.setAttribute("diasConsulta", lista);
	        request.getRequestDispatcher("/WEB-INF/altaConsulta.jsp").forward(request, response);
	        return;
	    }
	}

}

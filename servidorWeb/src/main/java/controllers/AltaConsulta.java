package controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import jakarta.servlet.http.Part;


import java.io.File;
import java.io.IOException;
import java.time.LocalDate;


import excepciones.ConsultaRepetidaException;
import excepciones.FechaNoCoincideException;
import excepciones.MedicoNoTieneEspecialidadException;
import logica.IControladorDiaConsulta;
import logica.Fabrica;
import datatypes.DTDiaConsulta;

import java.util.Comparator;
import java.util.List;
/**
 * Servlet implementation class AltaConsulta
 */
@MultipartConfig(maxFileSize = 5 * 1024 * 1024)
@WebServlet("/altaConsulta")
public class AltaConsulta extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private IControladorDiaConsulta icdc;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public AltaConsulta() {
        super();
        icdc = Fabrica.getInstance().getIControladorDiaConsulta();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		// TODO Auto-generated method stub

		HttpSession sesion = request.getSession(false);
		String nickMedico = (sesion == null) ? null : (String) sesion.getAttribute("nickname");
		
		String rol = (sesion == null) ? null : (String) sesion.getAttribute("rol");
		if (nickMedico == null || !"medico".equals(rol)) {
			response.sendRedirect(request.getContextPath() + "/inicio");
			return;
		}
		
		List<DTDiaConsulta> lista = icdc.listarDiasConsultas();
		lista.sort(Comparator.comparing(DTDiaConsulta::getDia)); //Los ordeno en orden semanal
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

	    if (nickMedico == null || !"medico".equals(rol)) {
	        response.sendRedirect(request.getContextPath() + "/inicio");
	        return;
	    }

	    String nombre = request.getParameter("nombreConsulta").trim();
	    LocalDate fecha = LocalDate.parse(request.getParameter("fecha"));
	    int nroSala = Integer.parseInt(request.getParameter("numSala"));
	    int nroDisp = Integer.parseInt(request.getParameter("nroDisp"));
	    String nomDiaConsulta = request.getParameter("nomDiaConsulta");

	    //Obtengo la imagen
	    Part img = request.getPart("imagen");
	    String nombreArchivo = null;
	    //Si subió un archivo la guardo en /img
	    if (img != null && img.getSize() > 0) {
	        String nombreOriginal = img.getSubmittedFileName();
	        int punto = nombreOriginal.lastIndexOf(".");
	        //Se fija que el archivo subido tenga un punto
	        if (punto < 0) {
	            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Formato no permitido.");
	            return;
	        }
	        String extension = nombreOriginal.substring(punto).toLowerCase();
	        if (!List.of(".jpg", ".jpeg", ".png").contains(extension)) {
	            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Formato no permitido.");
	            return;
	        }
	        //Nombre de la consulta codificado para que no haya tildes ni espacios
	        nombreArchivo = nombre.replaceAll("[^a-zA-Z0-9]", "_") + extension;

	        String rutaAbsoluta = getServletContext().getRealPath("/img");
	        File carpeta = new File(rutaAbsoluta);
	        if (!carpeta.exists()) {
	            carpeta.mkdirs();
	        }
	        img.write(new File(carpeta, nombreArchivo).getAbsolutePath());
	    }

	    try {
	        icdc.altaConsulta(nombre, fecha, nroSala, nroDisp, nickMedico, nomDiaConsulta, nombreArchivo);
	        sesion.setAttribute("mensaje", "Alta de consulta realizada con éxito");
	        response.sendRedirect(request.getContextPath() + "/inicio");
	    }
	    catch (FechaNoCoincideException | MedicoNoTieneEspecialidadException | ConsultaRepetidaException e) {
	        request.setAttribute("error", e.getMessage());
	        List<DTDiaConsulta> lista = icdc.listarDiasConsultas();
	        lista.sort(Comparator.comparing(DTDiaConsulta::getDia));
	        request.setAttribute("diasConsulta", lista);
	        request.getRequestDispatcher("/WEB-INF/altaConsulta.jsp").forward(request, response);
	    }
	}

}

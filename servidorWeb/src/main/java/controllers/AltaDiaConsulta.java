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

import excepciones.DiaConsultaRepetidoException;
import logica.IControladorDiaConsulta;
import logica.Fabrica;
import datatypes.DiaSemana;
import java.time.LocalTime;
import logica.IControladorClinica;
import java.util.List;
import logica.IControladorEspecialidad;
/**
 * Servlet implementation class altaDiaConsulta
 */
@WebServlet("/altaDiaConsulta")
@MultipartConfig(maxFileSize = 5 * 1024 * 1024)

public class AltaDiaConsulta extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public AltaDiaConsulta() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		Fabrica fab = Fabrica.getInstance();
		IControladorClinica icc = fab.getIControladorClinica();
		List<String> listaClinicas = icc.listarNombreClinicas();
		IControladorEspecialidad ice = fab.getIControladorEspecialidad();
		String[] listaEspecialidad = ice.getNombreEspecialidades();
		request.setAttribute("clinicas", listaClinicas);
		request.setAttribute("especialidades", listaEspecialidad);
		request.getRequestDispatcher("WEB-INF/altaDiaConsulta.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		String nombre = request.getParameter("nombre").trim();
		String desc = request.getParameter("descripcion");
		String hora = request.getParameter("horaInicio");
		LocalTime horaIni = LocalTime.parse(hora);
		DiaSemana dia = DiaSemana.valueOf(request.getParameter("diaSemana"));
		String c = request.getParameter("clinica");
		String esp = request.getParameter("especialidad");
		
		//Obtengo la imagen
		Part img = request.getPart("imagen");
		String nombreArchivo = null;
		//Si subió un archivo la guardo en /img
		if (img != null && img.getSize() > 0) {
			String nombreOriginal = img.getSubmittedFileName();
			int punto = nombreOriginal.lastIndexOf(".");
			if (punto < 0) {
				response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Formato no permitido.");
				return;
			}
			String extension = nombreOriginal.substring(punto).toLowerCase();
			if (!List.of(".jpg", ".jpeg", ".png").contains(extension)) {
				response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Formato no permitido.");
				return;
			}
			nombreArchivo = nombre.replaceAll("[^a-zA-Z0-9]", "_") + extension; //Nombre del día de consulta codificado para que no haya tildes ni espacios
			
			String rutaAbsoluta = getServletContext().getRealPath("/img");
			File carpeta = new File(rutaAbsoluta);
			if (!carpeta.exists()) {
				carpeta.mkdirs();
			} 
			img.write(new File(carpeta, nombreArchivo).getAbsolutePath());
		}
		
		Fabrica fab = Fabrica.getInstance();
		IControladorDiaConsulta icdc = fab.getIControladorDiaConsulta();
		IControladorClinica icc = fab.getIControladorClinica();
		IControladorEspecialidad ice = fab.getIControladorEspecialidad();
		try {
			HttpSession sesion = request.getSession(false);
			icdc.altaDiaConsulta(nombre, desc, dia, horaIni, c, esp, nombreArchivo);
			sesion.setAttribute("mensaje", "Alta de día de consulta realizada con éxito");
			response.sendRedirect(request.getContextPath() + "/inicio");
		}
		catch (DiaConsultaRepetidoException e) {
			request.setAttribute("error", e.getMessage());
			request.setAttribute("clinicas", icc.listarNombreClinicas());
			request.setAttribute("especialidades", ice.getNombreEspecialidades());
			request.getRequestDispatcher("/WEB-INF/altaDiaConsulta.jsp").forward(request, response);
		}
	}
}

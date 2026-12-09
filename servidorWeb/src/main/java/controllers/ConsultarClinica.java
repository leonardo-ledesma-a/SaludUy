package controllers;

import jakarta.servlet.ServletException;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import servicios.DtClinica;
import servicios.DtDiaConsultaDetallado;

import java.io.IOException;
import java.net.URLEncoder;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/**
 * Servlet implementation class ConsultarClinica
 */
@WebServlet("/consultarClinica")
public class ConsultarClinica extends HttpServlet {
	private static final long serialVersionUID = 1L;

    /**
     * Default constructor. 
     */
    public ConsultarClinica() {
    }
    

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		servicios.Publicador port = config.ClienteWS.getPort();
		String nombreClinica=request.getParameter("nombreClinica"); //obtengo el nombre de la clinica q selecciono el user
		String[] especialidades = (String[]) port.getNombreEspecialidades().getItem().toArray(new String[0]);
		Arrays.sort(especialidades,  String.CASE_INSENSITIVE_ORDER);
		request.setAttribute("especialidades", especialidades);
		if(nombreClinica == null) { //el servlet le llega la info de q debe listar ninguna fue elegida
			List<DtClinica> clinicas = port.listarClinicas().getItem();
			request.setAttribute("clinicas", clinicas); //luego el jsp tendra nombre como clave para poder buscar cada clinica
			request.getRequestDispatcher("/WEB-INF/listarClinicas.jsp").forward(request,response);
			
		} else { //al servlet le llega el nombre de la clinica a la q debera mostrar
			DtClinica dt = port.seleccionarClinica(nombreClinica);
			if (dt == null) {
				response.sendError(HttpServletResponse.SC_NOT_FOUND);
				return;
			}
			
			List<DtDiaConsultaDetallado> dias = new ArrayList<>(dt.getDiasConsulta());
			String especialidad = request.getParameter("especialidad");
			if (especialidad != null && !especialidad.isBlank()) {
				//Esto es cuando se quiere filtrar los días de consulta por especialidad
				dias.removeIf(d -> !especialidad.equals(d.getEspecialidad()));
				request.setAttribute("especialidadFiltro", especialidad);
			}
			dias.sort(Comparator.comparing(DtDiaConsultaDetallado::getDia));
			request.setAttribute("diasConsulta", dias);
			request.setAttribute("infoClinica", dt);
			request.setAttribute("destinoEspecialidad", "/consultarClinica?nombreClinica=" + URLEncoder.encode(nombreClinica, "UTF-8"));
			request.getRequestDispatcher("/WEB-INF/consultarClinica.jsp").forward(request, response);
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

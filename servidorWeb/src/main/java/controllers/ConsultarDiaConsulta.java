package controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import servicios.DtConsulta;
import servicios.DtDiaConsulta;
import servicios.DtDiaConsultaDetallado;
import servicios.DtMedico;
import servicios.DtUsuario;
import servicios.UsuarioNoExisteException_Exception;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/**
 * Servlet implementation class ConsultarDiaConsulta
 */
@WebServlet("/consultarDiaConsulta")
public class ConsultarDiaConsulta extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ConsultarDiaConsulta() {
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String nombreDia = request.getParameter("nombreDia"); //Obtengo el nombre del día de consulta
		servicios.Publicador port = config.ClienteWS.getPort();
		String[] especialidades = port.getNombreEspecialidades().getItem().toArray(new String[0]);
		Arrays.sort(especialidades,  String.CASE_INSENSITIVE_ORDER);
		request.setAttribute("especialidades", especialidades);
		if (nombreDia == null || nombreDia.isBlank()) { //Si es null significa que tengo que listar todos los días de consulta
			
			String especialidad = request.getParameter("especialidad");
			List<DtDiaConsulta> diasConsulta;			
			List<DtConsulta> todasConsultas;
			if (especialidad != null && !especialidad.isBlank()) {
				//Esto es cuando se quiere filtrar los días de consulta por especialidad
				diasConsulta = new ArrayList<>(port.listarDiasPorEspecialidad(especialidad).getItem());
				todasConsultas = new ArrayList<>(port.listarConsultasPorEspecialidad(especialidad).getItem());
				request.setAttribute("especialidadFiltro", especialidad);
			} else {
				//Esto es cuando se quiere todos los días de consulta del sistema
				diasConsulta = new ArrayList<>(port.listarDiasConsultas().getItem());
				todasConsultas = new ArrayList<>(port.listarTodasConsultasAceptada().getItem());
			}
			
			diasConsulta.sort(Comparator.comparing(DtDiaConsulta::getDia)); //Los ordeno en orden semanal
			request.setAttribute("diasConsulta", diasConsulta); //El jsp va a buscar la lista de los dias consulta con la clave diasConsulta
			request.setAttribute("destinoEspecialidad", "/consultarDiaConsulta");
			todasConsultas.sort(Comparator.comparing(DtConsulta::getNombreClinica).thenComparing(DtConsulta::getFecha)); //Ordena por clínicas y luego por orden de fecha
			request.setAttribute("todasConsultas", todasConsultas);
			request.getRequestDispatcher("/WEB-INF/listarDiasConsulta.jsp").forward(request,response); //Manda al jsp la info necesaria para mostrar

		} else { //Si no es null es que quiero el detalle de un día de consulta en concreto
			
			DtDiaConsultaDetallado dtdc = port.getDTDiaConsultaDetalladoAceptadas(nombreDia); 
			if (dtdc == null) {
				response.sendError(HttpServletResponse.SC_NOT_FOUND);
				return;
			}
			
			boolean puedoCrearConsulta = false;
			HttpSession sesion = request.getSession(false);
			String nickname = (sesion == null) ? null : (String) sesion.getAttribute("nickname");
			if (nickname != null) {
				try {
					DtUsuario usuario = port.seleccionarUsuario(nickname);
					if (usuario instanceof DtMedico medico) {
						puedoCrearConsulta = medico.getEspecialidades().contains(dtdc.getEspecialidad());
					}
				} catch (UsuarioNoExisteException_Exception e) {
					puedoCrearConsulta = false;
				}
				
			}
			request.setAttribute("puedoCrearConsulta", puedoCrearConsulta);
			
			request.setAttribute("diaConsulta", dtdc);
			request.getRequestDispatcher("/WEB-INF/consultarDiaConsulta.jsp").forward(request, response);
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

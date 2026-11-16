package controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import servicios.DtBeneficioAnual;
import servicios.DtConsulta;
import servicios.DtDiaConsulta;
import servicios.PacienteYaTieneReservaException_Exception;
import servicios.SinCuposDisponiblesException_Exception;
import servicios.UsuarioNoExisteException_Exception;

import java.io.IOException;


import java.time.LocalDate;
import java.util.List;
import java.util.Comparator;

/**
 * Servlet implementation class AltaReserva
 */
@WebServlet("/altaReserva")
public class AltaReserva extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public AltaReserva() {
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession sesion = request.getSession(false);
		servicios.Publicador port = config.ClienteWS.getPort();
		String nickPaciente = (sesion == null) ? null : (String) sesion.getAttribute("nickname");
		
		String rol = (sesion == null) ? null : (String) sesion.getAttribute("rol");
		if (nickPaciente == null || !"paciente".equals(rol)) {
			response.sendRedirect(request.getContextPath() + "/inicio");
			return;
		}
		
		List<DtDiaConsulta> lista = port.listarDiasConsultas().getItem();
		lista.sort(Comparator.comparing(DtDiaConsulta::getDia)); //Los ordeno en orden semanal
		request.setAttribute("diasDeConsulta", lista);
		
		List<DtBeneficioAnual> beneficios;
		try {
			beneficios = port.listarBeneficioAnualesConOrdenesDisponibles(nickPaciente).getItem();
		} catch (UsuarioNoExisteException_Exception e) {
			response.sendRedirect(request.getContextPath() + "/inicio");
			return;
		}
		request.setAttribute("beneficios", beneficios);
		
		//ME FIJO SI SE SELECCIONA EL BENEFICIO
		String beneficioElegido = request.getParameter("beneficio");
		if (beneficioElegido != null && !beneficioElegido.isEmpty()) {
			request.setAttribute("beneficioElegido", beneficioElegido);
		}
		
		//ME FIJO SI SE SELECCIONA EL DIA
		String dia = request.getParameter("nombreDia");
		if (dia != null && !dia.isEmpty()) {
			request.setAttribute("diaElegido", dia);
			request.setAttribute("consultas", port.listarConsultasDiaConsultaAceptadasConCupo(dia).getItem());
		}
		
		//ME FIJO SI SE SELECCIONA CONSULTA
		String consulta = request.getParameter("nombreConsulta");
		if (consulta != null && !consulta.isEmpty()) {
			request.setAttribute("consultaElegida", consulta);
		}
		request.getRequestDispatcher("WEB-INF/altaReserva.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		servicios.Publicador port = config.ClienteWS.getPort();
		HttpSession sesion = request.getSession(false);
		String nomConsulta = request.getParameter("consulta");
		DtConsulta consulta = port.seleccionarConsulta(nomConsulta);
		LocalDate fecha = LocalDate.parse(consulta.getFecha());
		float costo = consulta.getCosto();
		String nickname = (String) sesion.getAttribute("nickname");
		String beneficioParam = request.getParameter("beneficio");
		int anio = (beneficioParam == null || beneficioParam.isBlank()) ? 0 : Integer.parseInt(beneficioParam);
		try {
			port.altaReserva(nickname, nomConsulta, fecha.toString(), costo, anio);
			sesion.setAttribute("mensaje", "Reserva realizada con éxito");
			response.sendRedirect(request.getContextPath() + "/inicio");
		} 
		catch (PacienteYaTieneReservaException_Exception | SinCuposDisponiblesException_Exception | UsuarioNoExisteException_Exception e){
			//CARGO LOS CAMPOS DE NUEVO
			request.setAttribute("error", e.getMessage());
			request.setAttribute("diasDeConsulta", port.listarDiasConsultas().getItem());
			String dia = request.getParameter("dia");
			request.setAttribute("diaElegido", dia);
			request.setAttribute("consultaElegida", nomConsulta);
			request.setAttribute("consultas", port.listarConsultasDiaConsultaAceptadasConCupo(dia).getItem());
			request.setAttribute("beneficioElegido", beneficioParam);
			List<DtBeneficioAnual> beneficios;
			try {
				beneficios = port.listarBeneficioAnualesConOrdenesDisponibles(nickname).getItem();
			} catch (UsuarioNoExisteException_Exception ex) {
				response.sendRedirect(request.getContextPath() + "/inicio");
				return;
			}
			request.setAttribute("beneficios", beneficios);
			request.getRequestDispatcher("WEB-INF/altaReserva.jsp").forward(request, response);
		}
		
	}

}

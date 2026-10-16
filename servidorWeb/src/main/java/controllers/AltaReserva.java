package controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import jakarta.servlet.http.HttpSession;

import excepciones.PacienteYaTieneReservaException;
import excepciones.SinCuposDisponiblesException;
import logica.Fabrica;
import logica.IControladorDiaConsulta;
import logica.IControladorUsuario;
import java.time.LocalDate;

/**
 * Servlet implementation class AltaReserva
 */
@WebServlet("/altaReserva")
public class AltaReserva extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private IControladorUsuario icu;
	private IControladorDiaConsulta icdc;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public AltaReserva() {
    	IControladorUsuario icu = Fabrica.getInstance().getIControladorUsuario();
		IControladorDiaConsulta icdc = Fabrica.getInstance().getIControladorDiaConsulta();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setAttribute("diasDeConsulta", icdc.listarDiasConsultas());
		
		
		//ME FIJO SI SE SELECCIONA EL DIA
		String dia = request.getParameter("dia");
		if (dia != null && !dia.isEmpty()) {
			request.setAttribute("diaElegido", dia);
			request.setAttribute("consultas", icdc.listarConsultasDiaConsultaAceptadasConCupo(dia));
		}
		
		//ME FIJO SI SE SELECCIONA CONSULTA
		String consulta = request.getParameter("consulta");
		if (consulta != null && !consulta.isEmpty()) {
			request.setAttribute("consultaElegida", consulta);
		}
		request.getRequestDispatcher("WEB-INF/altaReserva.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession sesion = request.getSession(false);
		String consulta = request.getParameter("consulta");
		LocalDate fecha = LocalDate.parse(request.getParameter("fecha"));
		float costo = icdc.seleccionarConsulta(consulta).getCosto();
		String nickname = (String) sesion.getAttribute("nickname");
		try {
			icu.altaReserva(nickname, consulta, fecha, costo);
			response.sendRedirect(request.getContextPath() + "inicio");
		} 
		catch (PacienteYaTieneReservaException e){
			request.setAttribute("error", e.getMessage());
			request.getRequestDispatcher("WEB-INF/altaDiaConsulta.jsp").forward(request, response);
		}
		catch (SinCuposDisponiblesException e) {
			request.setAttribute("error", e.getMessage());
			request.getRequestDispatcher("WEB-INF/altaDiaConsulta.jsp").forward(request, response);
		}
		
	}

}

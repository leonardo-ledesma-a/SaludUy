package controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.time.LocalDate;

import org.apache.jasper.tagplugins.jstl.core.Set;

import excepciones.ConsultaRepetidaException;
import excepciones.FechaNoCoincideException;
import excepciones.MedicoNoTieneEspecialidadException;
import logica.IControladorDiaConsulta;
import logica.Fabrica;
import datatypes.DTDiaConsulta;
import java.util.List;
/**
 * Servlet implementation class AltaConsulta
 */
@MultipartConfig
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
		List<DTDiaConsulta> lista = icdc.listarDiasConsultas();
		String nombreDiaURL = request.getParameter("nombreDia");
		request.setAttribute("diasConsulta", lista);
		request.setAttribute("nomDiaConsulta", nombreDiaURL);
		request.getRequestDispatcher("WEB-INF/altaConsulta.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		HttpSession session = request.getSession(false);
		String nickMedico = (String) session.getAttribute("nickname");
		/*if (nickMedico == null)
		{
			request.getRequestDispatcher("WEB-INF/altaConsulta.jsp").forward(request, response);
		}
		else 
		{ */
			String nombre = request.getParameter("nombreConsulta");
			LocalDate fecha = LocalDate.parse(request.getParameter("fecha"));
			int nroSala = Integer.parseInt(request.getParameter("numSala"));
			int nroDisp = Integer.parseInt(request.getParameter("nroDisp"));
			String nomDiaConsulta = request.getParameter("nomDiaConsulta");
			String img = request.getParameter("imagen");
		try {
			icdc.altaConsulta(nombre, fecha, nroSala, nroDisp, nickMedico, nomDiaConsulta, img);
			response.sendRedirect(request.getContextPath() + "/inicio");
		}
		catch (FechaNoCoincideException e) {
			request.setAttribute("error", e.getMessage());
			request.getRequestDispatcher("WEB-INF/altaConsulta.jsp").forward(request, response);
		}
		catch (MedicoNoTieneEspecialidadException e){
			request.setAttribute("error", e.getMessage());
			request.getRequestDispatcher("WEB-INF/altaConsulta.jsp").forward(request, response);
		}
		catch (ConsultaRepetidaException e) {
			request.setAttribute("error", e.getMessage());
			request.getRequestDispatcher("WEB-INF/altaConsulta.jsp").forward(request, response);
		}
		/*}*/
	}

}

package controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.time.LocalDate;

import org.apache.jasper.tagplugins.jstl.core.Set;

import excepciones.ConsultaRepetidaException;
import excepciones.FechaNoCoincideException;
import excepciones.MedicoNoTieneEspecialidadException;
import logica.IControladorDiaConsulta;
import logica.Fabrica;
/**
 * Servlet implementation class AltaConsulta
 */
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
		String nombreDiaURL = request.getParameter("nombreDia");
		request.setAttribute("nomDiaConsulta", nombreDiaURL);
		request.getRequestDispatcher("/html/altaConsulta").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		String nombre = request.getParameter("nombre");
		LocalDate fecha = LocalDate.parse(request.getParameter("fecha"));
		int nroSala = Integer.parseInt(request.getParameter("numSala"));
		int nroDisp = Integer.parseInt(request.getParameter("nroDisp"));
		String nickMedico = request.getSession().getId();
		String nomDiaConsulta = request.getParameter("nomDiaConsulta");
		String img = request.getParameter("imagen");
		IControladorDiaConsulta icdc = Fabrica.getInstance().getIControladorDiaConsulta();
		try {
			icdc.altaConsulta(nombre, fecha, nroSala, nroDisp, nickMedico, nomDiaConsulta, img);
			response.sendRedirect("/html/main.jsp");
		}
		catch (FechaNoCoincideException e) {
			request.setAttribute("error", e.getMessage());
			request.getRequestDispatcher("/html/altaConsulta").forward(request, response);
		}
		catch (MedicoNoTieneEspecialidadException e){
			request.setAttribute("error", e.getMessage());
			request.getRequestDispatcher("/html/altaConsulta").forward(request, response);
		}
		catch (ConsultaRepetidaException e) {
			request.setAttribute("error", e.getMessage());
			request.getRequestDispatcher("/html/altaConsulta").forward(request, response);
		}
	}

}

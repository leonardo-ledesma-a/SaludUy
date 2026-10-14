package controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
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
@MultipartConfig 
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
		IControladorClinica icdc = fab.getIControladorClinica();
		List<String> listaClinicas = icdc.listarNombreClinicas();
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
		String nombre = request.getParameter("nombre");
		String desc = request.getParameter("descripcion");
		String hora = request.getParameter("horaInicio");
		LocalTime horaIni = LocalTime.parse(hora);
		DiaSemana dia = DiaSemana.valueOf(request.getParameter("diaSemana"));
		String c = request.getParameter("clinica");
		String esp = request.getParameter("especialidad");
		String img = request.getParameter("imagen");
		Fabrica fab = Fabrica.getInstance();
		IControladorDiaConsulta icdc = fab.getIControladorDiaConsulta();
		try {
		icdc.altaDiaConsulta(nombre, desc, dia, horaIni, c, esp, img);
		response.sendRedirect(request.getContextPath() + "/inicio");
		}
		catch (DiaConsultaRepetidoException e) {
			request.setAttribute("error", e.getMessage());
			request.getRequestDispatcher("WEB-INF/altaDiaConsulta.jsp").forward(request, response);
		}
	}
}

package servlets;

import jakarta.servlet.ServletException;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import logica.Fabrica;
import logica.IControladorClinica;
import java.util.List;
import datatypes.DTClinica;
/**
 * Servlet implementation class ConsultarClinica
 */
@WebServlet("/ConsultarClinica")
public class ConsultarClinica extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private IControladorClinica icc;

    /**
     * Default constructor. 
     */
    public ConsultarClinica() {
        icc= Fabrica.getInstance().getIControladorClinica();
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		List<String> clinicas=icc.listarNombreClinicas();
		request.setAttribute("nombre", clinicas);//luego el jsp tendra nombre como clave para poder buscar cada clinica
		request.getRequestDispatcher("consultarClinica.jsp").forward(request,response);
		String nombreClinica=request.getParameter("nombre");//obtengo el nombre de la clinica q selecciono el user
		DTClinica dt= icc.seleccionarClinica(nombreClinica);
		request.setAttribute("infoClinica", dt);
		request.getRequestDispatcher("detalleClinica.jsp").forward(request, response);				
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}

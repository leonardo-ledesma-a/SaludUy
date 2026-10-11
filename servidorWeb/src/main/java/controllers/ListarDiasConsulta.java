package servlets;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import logica.Fabrica;
import logica.IControladorDiaConsulta;

import java.util.Comparator;
import java.util.List;
import java.util.ArrayList;
import datatypes.DTDiaConsulta;

/**
 * Servlet implementation class ListarDiasConsulta
 */
@WebServlet("/listarDiasConsulta")
public class ListarDiasConsulta extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private IControladorDiaConsulta icdc;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ListarDiasConsulta() {
    	icdc = Fabrica.getInstance().getIControladorDiaConsulta();
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		List<DTDiaConsulta> diasConsulta = new ArrayList<> (icdc.listarDiasConsultas()); //Consigo la lista de los dias de consulta
		diasConsulta.sort(Comparator.comparing(DTDiaConsulta::getDia)); //Los ordeno en orden semanal
		request.setAttribute("diasConsulta", diasConsulta); //El jsp va a buscar la lista de los dias consulta con la clave diasConsulta
		request.getRequestDispatcher("/html/listarDiasConsulta.jsp").forward(request,response); //Manda al jsp la info necesaria para mostrar
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}

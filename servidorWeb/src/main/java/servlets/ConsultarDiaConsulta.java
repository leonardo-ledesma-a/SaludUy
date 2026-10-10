package servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import logica.Fabrica;
import logica.IControladorDiaConsulta;
import datatypes.DTDiaConsultaDetallado;

/**
 * Servlet implementation class ConsultarDiaConsulta
 */
@WebServlet("/consultarDiaConsulta")
public class ConsultarDiaConsulta extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private IControladorDiaConsulta icdc;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ConsultarDiaConsulta() {
        icdc = Fabrica.getInstance().getIControladorDiaConsulta();
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String nombreDia = request.getParameter("nombre"); //Consigo nombre del día de consulta
		if (nombreDia == null || nombreDia.isBlank()) {
			response.sendRedirect(request.getContextPath() + "/listarDiasConsulta");
			return;
		}
		DTDiaConsultaDetallado dtdc = icdc.getDTDiaConsultaDetalladoNombre(nombreDia);
		if (dtdc == null) {
			response.sendRedirect(request.getContextPath() + "/listarDiasConsulta"); //Acá estaría bueno que tire un error en vez de un redireccionamiento
			return;
		}
		request.setAttribute("diaConsulta", dtdc);
		request.getRequestDispatcher("/html/consultarDiaConsulta.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}

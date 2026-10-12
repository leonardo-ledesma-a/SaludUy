package controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import logica.Fabrica;
import logica.IControladorDiaConsulta;
import datatypes.DTConsulta;
import datatypes.DTDiaConsultaDetallado;
import datatypes.DTReserva;

import java.io.IOException;

/**
 * Servlet implementation class consultarConsulta
 */
@WebServlet("/consultarConsulta")
public class ConsultarConsulta extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private IControladorDiaConsulta icdc;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ConsultarConsulta() {
        icdc = Fabrica.getInstance().getIControladorDiaConsulta();
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session = request.getSession(false);
		String rol = (session == null) ? null : (String) session.getAttribute("rol");
		
		String nombreConsulta = request.getParameter("nombreConsulta");
		String nombreDia = icdc.seleccionarConsulta(nombreConsulta).getNombreDia();
		DTDiaConsultaDetallado dia = icdc.getDTDiaConsultaDetalladoNombre(nombreDia);
		if (nombreConsulta == null || nombreConsulta.isBlank() || nombreDia == null || nombreDia.isBlank()) {
			response.sendRedirect(request.getContextPath() + "/consultarDiaConsulta");
			return;
		}
		DTConsulta dc = icdc.seleccionarConsultaMedico(nombreDia, nombreConsulta);
		if (dc == null) {
			response.sendRedirect(request.getContextPath() + "/consultarDiaConsulta"); //Acá estaría bueno que muestre mensaje de error y no que redireccione
			return;
		}
		request.setAttribute("consulta", dc);
		request.setAttribute("nombreDia", nombreDia);
		request.setAttribute("imagenDia", dia.getImagen());
		
		//Se fija si el usuario es paciente, y si tiene una reserva en la consulta, se carga en un atributo
		if (rol != null && rol.equals("paciente")) {
			String nickname = (String) session.getAttribute("usuarioLogueado");
			for (DTReserva r : dc.getReservas()) {
				if (r.getNicknamePaciente().equals(nickname)) {
					request.setAttribute("miReserva", r);
				}
			}
		}
		request.getRequestDispatcher("/html/consultarConsulta.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}

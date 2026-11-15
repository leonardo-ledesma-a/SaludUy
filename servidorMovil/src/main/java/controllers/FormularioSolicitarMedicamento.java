package controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import servicios.DtBeneficioAnual;
import servicios.FechaDebeSerPosteriorException_Exception;
import servicios.MedicamentoVencidoException_Exception;
import servicios.ReservaNoDetalladaException_Exception;
import servicios.SinBeneficioAnualException_Exception;
import servicios.SinTicketsDisponiblesException_Exception;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

import servicios.FechaDebeSerPosteriorException_Exception;
import servicios.MedicamentoVencidoException_Exception;
import servicios.ReservaNoDetalladaException_Exception;
import servicios.SinBeneficioAnualException_Exception;
import servicios.SinTicketsDisponiblesException_Exception;

/**
 * Servlet implementation class FormularioSolicitarMedicamento
 */
@WebServlet("/formularioSolicitarMedicamento")
public class FormularioSolicitarMedicamento extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public FormularioSolicitarMedicamento() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		servicios.Publicador port = config.ClienteWS.getPort();
		HttpSession session = request.getSession(false);
		String nickname = (String) session.getAttribute("nickname");
		List<DtBeneficioAnual> listaBeneficios = port.listarBeneficioAnuales(nickname).getItem();
		request.setAttribute("beneficios", listaBeneficios);
		request.getRequestDispatcher("/WEB-INF/formularioSolicitarMedicamento.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		servicios.Publicador port = config.ClienteWS.getPort();
		HttpSession session = request.getSession(false);
		String nickname = (String) session.getAttribute("nickname");
		String id = (String) request.getParameter("idMedicamento");
		int idMedicamento = Integer.parseInt(id);
		String fecha = request.getParameter("fechaEntrega");
		String direccion = request.getParameter("direccion");
		String anio = request.getParameter("anioBeneficio");
	/*	ReservaNoDetalladaException, SinBeneficioAnualException,
		SinTicketsDisponiblesException, MedicamentoVencidoException, FechaDebeSerPosteriorException */
		try {
		port.solicitarMedicamentoADomicilio(nickname, idMedicamento, fecha, direccion, Integer.parseInt(anio));
		 session.setAttribute("mensaje", "Pedido ingresado con éxito.");
		 response.sendRedirect(request.getContextPath() + "/inicio");
		 
		} catch (ReservaNoDetalladaException_Exception | SinBeneficioAnualException_Exception
				| SinTicketsDisponiblesException_Exception | MedicamentoVencidoException_Exception
				| FechaDebeSerPosteriorException_Exception e) {
			request.setAttribute("error", e.getMessage());
			response.sendRedirect(request.getContextPath() + "/formularioSolicitarMedicamento?idMedicamento=" + idMedicamento);
		}
	}
}

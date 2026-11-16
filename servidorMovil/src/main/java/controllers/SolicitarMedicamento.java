package controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import servicios.DtMedicamento;
import servicios.UsuarioNoExisteException_Exception;

import java.io.IOException;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

/**
 * Servlet implementation class SolicitarMedicamento
 */
@WebServlet("/solicitarMedicamento")
public class SolicitarMedicamento extends HttpServlet {
	private static final long serialVersionUID = 1L;
    /**
     * @see HttpServlet#HttpServlet()
     */
    public SolicitarMedicamento() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		HttpSession session = request.getSession(false);
		servicios.Publicador port = config.ClienteWS.getPort();
		String nickname = (String) session.getAttribute("nickname");
		List<DtMedicamento> medicamentos = new ArrayList<>();
		try {
		medicamentos = port.listarMedicamentos(nickname).getItem();
		}
		catch (UsuarioNoExisteException_Exception e){ 
		}
		List<DtMedicamento> medicamentosSinVencer = new ArrayList<>();
		for (DtMedicamento dtm: medicamentos) {
			long dias = ChronoUnit.DAYS.between(LocalDate.parse(dtm.getFecha()), LocalDate.now());
			if (dias <= 30)
				medicamentosSinVencer.add(dtm);
		}
		request.setAttribute("medicamentos", medicamentosSinVencer);
		
		request.getRequestDispatcher("/WEB-INF/mostrarMedicamentos.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub

	}

}

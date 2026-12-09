package controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import servicios.DtConsulta;
import servicios.DtPaciente;
import servicios.UsuarioNoExisteException_Exception;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Servlet implementation class Consulta
 */
@WebServlet("/mostrarConsultas")
public class MostrarConsultas extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public MostrarConsultas() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		HttpSession session = request.getSession(false);
		String rol = (session == null) ? null : (String) session.getAttribute("rol");
		servicios.Publicador port = config.ClienteWS.getPort();
		
		if (rol == null) {
			String[] especialidades = port.getNombreEspecialidades().getItem().toArray(new String[0]);
			Arrays.sort(especialidades,  String.CASE_INSENSITIVE_ORDER);
			request.setAttribute("especialidades", especialidades);
			
		//Paciente
		} else if ("paciente".equals(rol)) { 
			String nickname = (String) session.getAttribute("nickname");
			List<DtConsulta> consultas = new ArrayList<>();
				try {
				consultas = port.listarConsultasAsistidas(nickname).getItem();
				}
				catch (UsuarioNoExisteException_Exception e) {}
				request.setAttribute("consultas", consultas);
				String[] especialidades = port.getNombreEspecialidades().getItem().toArray(new String[0]);
				Arrays.sort(especialidades,  String.CASE_INSENSITIVE_ORDER);
				request.setAttribute("especialidades", especialidades);
	}
		
		
		request.getRequestDispatcher("/WEB-INF/consultasMovil.jsp").forward(request, response);
		}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}

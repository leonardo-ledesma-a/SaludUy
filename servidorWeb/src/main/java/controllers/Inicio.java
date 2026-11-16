package controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import servicios.DtMedico;
import servicios.DtPaciente;
import servicios.UsuarioNoExisteException_Exception;

import java.io.IOException;
import java.util.Arrays;


@WebServlet("/inicio")
public class Inicio extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Inicio() {
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		HttpSession session = request.getSession(false);
		String rol = (session == null) ? null : (String) session.getAttribute("rol");
		servicios.Publicador port = config.ClienteWS.getPort();
		
		
		//Visitante
		if (rol == null) {
			String[] especialidades = port.getNombreEspecialidades().getItem().toArray(new String[0]);
			
			Arrays.sort(especialidades,  String.CASE_INSENSITIVE_ORDER);
			request.setAttribute("especialidades", especialidades);
			
		//Paciente
		} else { 
			String nickname = (String) session.getAttribute("nickname");
			if ("paciente".equals(rol)){
				
				DtPaciente paciente;
				try {
					paciente = (DtPaciente) port.seleccionarUsuario(nickname);
				} catch (UsuarioNoExisteException_Exception e) {
					response.sendRedirect(request.getContextPath() + "/inicio");
					return;
				}
				
				request.setAttribute("reservas", paciente.getReservas());
				
				String[] especialidades = port.getNombreEspecialidades().getItem().toArray(new String[0]);
				Arrays.sort(especialidades,  String.CASE_INSENSITIVE_ORDER);
				request.setAttribute("especialidades", especialidades);
			//Médico
			} else if ("medico".equals(rol)) {
				
				DtMedico medico;
				try {
					medico = (DtMedico) port.seleccionarUsuario(nickname);
				} catch (UsuarioNoExisteException_Exception e) {
					response.sendRedirect(request.getContextPath() + "/inicio");
					return;
				}
				
				request.setAttribute("consultas", medico.getConsultas());
			}
		}
		
		
		
		//ESTO VA SI O SI
		request.getRequestDispatcher("/WEB-INF/main.jsp").forward(request, response); //LE DESPACHAMOS AL MAIN JSP LA INFO Y Q EL MANEJE
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}

package controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import servicios.ElPacienteNoAsistioException_Exception;
import servicios.NoExisteDetalleConsultaException_Exception;
import servicios.UsuarioNoExisteException_Exception;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;


@WebServlet("/agregarMedicamento")
public class AgregarMedicamento extends HttpServlet {
	private static final long serialVersionUID = 1L;
       

     public AgregarMedicamento() {
        super();

    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.getRequestDispatcher("WEB-INF/agregarMedicamento.jsp").forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	
		HttpSession sesion = request.getSession(false);
		String rol = (sesion == null) ? null : (String) sesion.getAttribute("rol");
		
		servicios.Publicador port = config.ClienteWS.getPort();
		
		String accion = request.getParameter("enviar");
		
		
		if (!"medico".equals(rol)) {
			response.sendRedirect(request.getContextPath() + "/inicio");
			return;
		}
		
		String nickMedico = (String) sesion.getAttribute("nickname");
		String nickPaciente = request.getParameter("nicknamePaciente").strip();
		String nomConsulta = request.getParameter("nombreConsulta");
		String nombreMed = request.getParameter("nombreMed");
		String posologia = request.getParameter("posologia");
		
		try {
			port.recetarMedicamento(nickMedico, nickPaciente, nomConsulta, nombreMed, posologia);
			if ("otro".equals(accion)) {
			    response.sendRedirect(request.getContextPath() + "/agregarMedicamento"
			            + "?nicknamePaciente=" + URLEncoder.encode(nickPaciente, StandardCharsets.UTF_8)
			            + "&nombreConsulta=" + URLEncoder.encode(nomConsulta, StandardCharsets.UTF_8));
			}else {
				response.sendRedirect(request.getContextPath() + "/inicio");			
				}
	
		} catch (ElPacienteNoAsistioException_Exception | NoExisteDetalleConsultaException_Exception
				| UsuarioNoExisteException_Exception e) {
			request.setAttribute("error", e);
			request.getRequestDispatcher("WEB-INF/agregarMedicamento.jsp").forward(request, response);
		}
		
	}

}

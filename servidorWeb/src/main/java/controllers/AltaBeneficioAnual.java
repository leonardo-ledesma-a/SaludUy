package controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import servicios.BeneficioAnualAnioPosteriorException_Exception;
import servicios.BeneficioAnualRepetidoException_Exception;
import servicios.DtPaciente;
import servicios.UsuarioNoExisteException_Exception;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;


/**
 * Servlet implementation class AltaBeneficioAnual
 */
@WebServlet("/altaBeneficioAnual")
public class AltaBeneficioAnual extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public AltaBeneficioAnual() {
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession sesion = request.getSession(false);
		servicios.Publicador port = config.ClienteWS.getPort();
		String rol = (sesion == null) ? null : (String) sesion.getAttribute("rol");
		if (!"medico".equals(rol)) {
			response.sendRedirect(request.getContextPath() + "/inicio");
			return;
		}
		List<DtPaciente> pacientes = (List<DtPaciente>) port.listarPacientes().getItem();
		request.setAttribute("pacientes", pacientes);
		request.getRequestDispatcher("/WEB-INF/altaBeneficioAnual.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession sesion = request.getSession(false);
		servicios.Publicador port = config.ClienteWS.getPort();
		String rol = (sesion == null) ? null : (String) sesion.getAttribute("rol");
		String confirmado = request.getParameter("confirmado");
		if (!"medico".equals(rol)) {
			response.sendRedirect(request.getContextPath() + "/inicio");
			return;
		}
		String nicknamePaciente = (String) request.getParameter("nicknamePaciente");
		int anio = Integer.parseInt(request.getParameter("anio"));
		int cantOrdenes = Integer.parseInt(request.getParameter("cantOrdenes"));
		int cantTickets = Integer.parseInt(request.getParameter("cantTickets"));
		
		if (anio != LocalDate.now().getYear()) {
		    request.setAttribute("error", "El año ingresado no puede ser distinto del año actual");
		    request.setAttribute("pacientes", port.listarPacientes().getItem());
		    request.getRequestDispatcher("/WEB-INF/altaBeneficioAnual.jsp").forward(request, response);
		    return;
		}
		
		if ("true".equals(confirmado)) {
			try {
			    port.editarBeneficioAnual(nicknamePaciente, anio, cantOrdenes, cantTickets);
			    sesion.setAttribute("mensaje", "Beneficio anual modificado con éxito");
			    response.sendRedirect(request.getContextPath() + "/inicio");
			} catch (UsuarioNoExisteException_Exception e) {
				request.setAttribute("error", e.getMessage());
				request.setAttribute("pacientes", port.listarPacientes().getItem());
				request.getRequestDispatcher("/WEB-INF/altaBeneficioAnual.jsp").forward(request, response);
			}
			return;
		}
		
		try {
			port.altaBeneficioAnual(nicknamePaciente, anio, cantOrdenes, cantTickets);
			sesion.setAttribute("mensaje", "Alta de beneficio anual realizada con éxito");
			response.sendRedirect(request.getContextPath() + "/inicio");
		}
		catch (BeneficioAnualRepetidoException_Exception e){
			request.setAttribute("confirmarEdicion", true);
			List<DtPaciente> pacientes = (List<DtPaciente>) port.listarPacientes().getItem();
			request.setAttribute("pacientes", pacientes);
			request.getRequestDispatcher("/WEB-INF/altaBeneficioAnual.jsp").forward(request, response);
		}
		catch (BeneficioAnualAnioPosteriorException_Exception ex) {
			List<DtPaciente> pacientes = (List<DtPaciente>) port.listarPacientes().getItem();
			request.setAttribute("pacientes", pacientes);
			request.getRequestDispatcher("/WEB-INF/altaBeneficioAnual.jsp").forward(request, response);
		}
		catch (UsuarioNoExisteException_Exception exe) {
			List<DtPaciente> pacientes = (List<DtPaciente>) port.listarPacientes().getItem();
			request.setAttribute("pacientes", pacientes);
			request.getRequestDispatcher("/WEB-INF/altaBeneficioAnual.jsp").forward(request, response);
		}
	}

}

package controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import servicios.DtConsulta;
import servicios.DtMedico;
import servicios.DtPaciente;
import servicios.DtReserva;
import servicios.DtUsuario;
import servicios.EstadoConsulta;
import servicios.UsuarioNoExisteException_Exception;

import java.io.IOException;

import java.util.List;
import java.util.ArrayList;


/**
 * Servlet implementation class ConsultarUsuario
 */
@WebServlet("/consultarUsuario")
public class ConsultarUsuario extends HttpServlet {
	private static final long serialVersionUID = 1L;
	//private IControladorUsuario icu;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ConsultarUsuario() {
    }
	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String nickUsuario= request.getParameter("nick");
		servicios.Publicador port = config.ClienteWS.getPort();
		if (nickUsuario == null) {
			List<DtUsuario> usuarios = port.listarUsuarios().getItem();
			request.setAttribute("usuarios", usuarios);
			request.getRequestDispatcher("/WEB-INF/listarUsuarios.jsp").forward(request, response);
		}
		else { 
			HttpSession sesion = request.getSession(false); //veo si es alguien q inicio sesion
			String usuarioLogueado = null;
			if (sesion != null)
				usuarioLogueado = (String) sesion.getAttribute("usuarioLogueado"); //si inicio sesion obtengo su nick
			boolean perfilDeSiMismo = nickUsuario.equals(usuarioLogueado); //veo si quiere ver su propia info
			DtUsuario dtu;
			try {
				dtu = port.seleccionarUsuario(nickUsuario);
			} catch (UsuarioNoExisteException_Exception e) {
				response.sendError(HttpServletResponse.SC_NOT_FOUND);
			    return;
			}
			request.setAttribute("usuario", dtu);
			request.setAttribute("perfilDeSiMismo", perfilDeSiMismo);
			if (dtu instanceof DtMedico) {
				DtMedico med= (DtMedico) dtu;
				List<DtConsulta> consultas = med.getConsultas();
				if(perfilDeSiMismo) {	
			        List<String> consultasIngresadas = new ArrayList<>();
			        List<String> consultasRechazadas = new ArrayList<>();
			        if(consultas!=null) {
			        	for(DtConsulta dc : consultas) {
			        		EstadoConsulta estado=dc.getEstadoActual();
			        		if(estado != null && "Ingresada".equals(estado.value())) 
			        			consultasIngresadas.add(dc.getNombre());
			        		if(estado != null && "Rechazada".equals(estado.value())) 
			        			consultasRechazadas.add(dc.getNombre());
			        	}
			        }
				    request.setAttribute("consultasRechazadas", consultasRechazadas);
				    request.setAttribute("consultasIngresadas", consultasIngresadas);
				}
				    request.setAttribute("especialidades", med.getEspecialidades());
				    List<String> consultasAceptadas= new ArrayList<>();
				if(consultas != null) {
					for(DtConsulta dcc : consultas) {
						if(dcc.getEstadoActual() != null && "Aceptada".equals(dcc.getEstadoActual().value())) {
							consultasAceptadas.add(dcc.getNombre());
						}
					}
				}
				request.setAttribute("consultasAceptadas", consultasAceptadas);
				response.sendRedirect(request.getContextPath() + "perfil");
			}
			else {
				if(perfilDeSiMismo) {
					DtPaciente pac= (DtPaciente)dtu;
					List<DtReserva> reservas = pac.getReservas();
					List<String> idsReserva=new ArrayList<>();
					if(reservas!=null) {
						for(DtReserva dr : reservas) {
							idsReserva.add(dr.getNombreConsulta());
						}
					}
					request.setAttribute("reservas", idsReserva);
					}
				response.sendRedirect(request.getContextPath() + "perfil");
			}
		}
}


	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}

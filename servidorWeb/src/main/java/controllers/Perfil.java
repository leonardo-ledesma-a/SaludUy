package controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import logica.Fabrica;
import logica.IControladorUsuario;
import datatypes.DTUsuario;
import datatypes.EstadoConsulta;
import datatypes.DTPaciente;
import datatypes.DTReserva;
import datatypes.DTConsulta;
import datatypes.DTMedico;
import logica.IControladorEspecialidad;
import excepciones.EspecialidadEnUsoException;
/**
 * Servlet implementation class ModificarUsuario
 */
@WebServlet("/perfil")
public class Perfil extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private	IControladorUsuario icu;
	private IControladorEspecialidad ice;
	
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Perfil() {
        super();
        // TODO Auto-generated constructor stub
        icu = Fabrica.getInstance().getIControladorUsuario();
        ice = Fabrica.getInstance().getIControladorEspecialidad();
    }

	/**.,
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		 HttpSession session = request.getSession(false);
		String nickUsuarioSolicitado = request.getParameter("nick");
		String nickUsuarioSesion = (session != null) ? (String) session.getAttribute("nickname") : null;
		String rolUsuarioSolicitado = (String) request.getAttribute("rol");
		String rolUsuarioLogueado = (String) request.getAttribute("rol");
		DTUsuario DTUsuarioLogueado = (nickUsuarioSesion != null) ? icu.seleccionarUsuario(nickUsuarioSesion) : null;
		DTUsuario DTUsuarioSolicitado = icu.seleccionarUsuario(nickUsuarioSolicitado);
		boolean tienenMismoNick;
		if (nickUsuarioSolicitado != null)
			tienenMismoNick = nickUsuarioSolicitado.equals(nickUsuarioSesion);
		else 
			tienenMismoNick = false;
		if (DTUsuarioSolicitado == null) {
		    response.sendError(HttpServletResponse.SC_NOT_FOUND, "Usuario no encontrado");
		    return;
		}

		List<DTConsulta> consultas = null;
		
		/* me estoy viendo mi propio perfil */
		if (nickUsuarioSolicitado != null && tienenMismoNick) {
			 request.setAttribute("usuario", DTUsuarioLogueado);
			 request.setAttribute("perfilDeSiMismo", true);
			 String imagenlog = (String) session.getAttribute("imagen");
			 request.setAttribute("imagen", imagenlog);

			 /* soy paciente */ 
			 if (DTUsuarioLogueado instanceof DTPaciente){
				List<DTReserva> reservas = ((DTPaciente) DTUsuarioLogueado).getReservas();
				request.setAttribute("reservas", reservas);

			 }
				/* soy médico */ 
			 else if (DTUsuarioLogueado instanceof DTMedico) {
				 consultas = ((DTMedico) DTUsuarioLogueado).getConsultas();
					request.setAttribute("consultas", consultas);
					List<String> listEsp = ((DTMedico) DTUsuarioLogueado).getEspecialidades();
					request.setAttribute("especialidades", listEsp);
				}
				request.setAttribute("rol", rolUsuarioLogueado);
				
			}
		
		
	   /* controlo cuando no son la misma persona y seteo todos los atributos para el mismo */
		else if (!tienenMismoNick) {	
			
			if (DTUsuarioSolicitado instanceof DTMedico) {
				consultas = ((DTMedico) DTUsuarioSolicitado).getConsultas();
				List<String> listaEsp = ((DTMedico) DTUsuarioSolicitado).getEspecialidades();
				request.setAttribute("especialidades", listaEsp); 
				List<DTConsulta> consultasAceptadas = new ArrayList<>();
				
				 if(consultas!=null) {
			        	for(DTConsulta dc : consultas) {
			        		if(dc.getEstadoActual()==EstadoConsulta.Aceptada) 
								consultasAceptadas.add(dc);
			        	}
			}
				 request.setAttribute("consultas", consultasAceptadas);
				
			}
			request.setAttribute("usuario", DTUsuarioSolicitado);
			request.setAttribute("perfildeSiMismo", false);
			String imagenreq = (String) request.getParameter("imagen");
			request.setAttribute("imagen", imagenreq);
			request.setAttribute("rol", rolUsuarioSolicitado);
			}
			
		 request.getRequestDispatcher("/WEB-INF/perfil.jsp").forward(request, response);
}


	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		HttpSession session = request.getSession(false);
		String nick = (String) session.getAttribute("nickname");
		DTUsuario usuario = icu.seleccionarUsuario(nick);
		
		if (usuario instanceof DTMedico) {
					try {
							
							icu.editarMedico(nick, nick, nick, nick, null, serialVersionUID, nick, null);
						}
					catch (EspecialidadEnUsoException e) {
						request.setAttribute("error", e.getMessage());
						request.getRequestDispatcher("/WEB-INF/perfil.jsp").forward(request, response);
					}
		}
		else if (usuario instanceof DTPaciente) {
			icu.editarPaciente(nick, nick, nick, null, null, nick, nick);
		}
		doGet(request, response);
		}
}
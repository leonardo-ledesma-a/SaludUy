package controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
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
import datatypes.Mes;
/**
 * Servlet implementation class ModificarUsuario
 */
@MultipartConfig(maxFileSize = 5 * 1024 * 1024)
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
					List<String> listaEspGlobal = new ArrayList<>(Arrays.asList(ice.getNombreEspecialidades()));
					request.setAttribute("especialidades", listEsp);
					listaEspGlobal.removeAll(listEsp);
					request.setAttribute("especialidadesQueNoTiene", listaEspGlobal);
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
		String nombre = (String) request.getParameter("nombre");
		String apellido = (String) request.getParameter("apellido");
		DTUsuario usuario = icu.seleccionarUsuario(nick);
		String foto = (String) request.getAttribute("foto");
		if (usuario instanceof DTMedico) {
					try {
						String especialidadABorrar = (String) request.getParameter("espElegida");
						String especialidadAgregar = (String) request.getParameter("espAgregar");
						List<String> especialidades = ((DTMedico) usuario).getEspecialidades(); 
						if (especialidadABorrar != null) {
						especialidades.remove(especialidadABorrar);	
						}
						if (especialidadAgregar != null) {
						especialidades.add(especialidadAgregar);
						}
						String registro = (String) request.getParameter("nroRegistro");
						Mes mesLicencia =  Mes.valueOf(request.getParameter("mesLicencia"));
						float costoAdicional = Float.parseFloat((request.getParameter("costoAdicional")).replace(',', '.'));
						String web = request.getParameter("sitioWeb");
							icu.editarMedico(nick, nombre, apellido, registro, mesLicencia, costoAdicional, web, especialidades, foto);
							
						    response.sendRedirect(request.getContextPath() + "/perfil?nick="
						            + java.net.URLEncoder.encode(nick, "UTF-8"));
						}
					catch (EspecialidadEnUsoException e) {
						request.setAttribute("error", e.getMessage());
						request.setAttribute("mensaje", e.getMessage());
						 response.sendRedirect(request.getContextPath() + "/perfil?nick="+ java.net.URLEncoder.encode(nick, "UTF-8"));
					}
					}
		else if (usuario instanceof DTPaciente) {
			LocalDate fechaNacimiento = LocalDate.parse(request.getParameter("fechaNacimiento"));
			LocalDate fechaIngreso = LocalDate.parse(request.getParameter("fechaIngreso"));
			String ci = request.getParameter("ci");
			String antecedentes = request.getParameter("antecedentes");
			icu.editarPaciente(nick, nombre, apellido, fechaNacimiento, fechaIngreso, ci, antecedentes, foto);
		    response.sendRedirect(request.getContextPath() + "/perfil?nick="+ java.net.URLEncoder.encode(nick, "UTF-8"));
		}
}
	}

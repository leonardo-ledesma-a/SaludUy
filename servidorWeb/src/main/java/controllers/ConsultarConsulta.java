package controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import servicios.DtConsulta;
import servicios.DtDiaConsultaDetallado;
import servicios.DtMedico;
import servicios.DtReserva;
import servicios.LaConsultaNoPuedeArchivarseException_Exception;

/*import logica.Fabrica;
import logica.IControladorDiaConsulta;
import logica.IControladorEspecialidad;
import logica.IControladorUsuario;
import datatypes.DTConsulta;
import datatypes.DTDiaConsultaDetallado;
import datatypes.DTReserva;
import datatypes.DTMedico;*/

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

import java.util.Arrays;
import java.util.List;

import java.io.IOException;

/**
 * Servlet implementation class consultarConsulta
 */
@WebServlet("/consultarConsulta")
public class ConsultarConsulta extends HttpServlet {
	private static final long serialVersionUID = 1L;
	//private IControladorDiaConsulta icdc;
	//private IControladorUsuario icu;
	//private IControladorEspecialidad ice;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ConsultarConsulta() {
        //icdc = Fabrica.getInstance().getIControladorDiaConsulta();
        //icu = Fabrica.getInstance().getIControladorUsuario();
    	//ice = Fabrica.getInstance().getIControladorEspecialidad();
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session = request.getSession(false);
		String rol = (session == null) ? null : (String) session.getAttribute("rol");
		servicios.Publicador port = config.ClienteWS.getPort();
		String nombreConsulta = request.getParameter("nombreConsulta");
		String especialidad = request.getParameter("especialidad");
		
		//Esto es cuando se selecciona una especialidad en la lista de especialidades y se muestran las consultas con dicha especialidad
		if (especialidad != null && !especialidad.isBlank()) {
			List<DtConsulta> consultas = port.listarConsultasPorEspecialidad(especialidad).getItem();
					//ice.listarConsultasPorEspecialidad(especialidad);
			request.setAttribute("consultas", consultas);
			request.setAttribute("especialidadFiltro", especialidad);
			String[] especialidades = (String[]) port.getNombreEspecialidades().getItem().toArray(new String[0]); 
					//ice.getNombreEspecialidades();
			Arrays.sort(especialidades,  String.CASE_INSENSITIVE_ORDER);
			request.setAttribute("especialidades", especialidades);
			request.getRequestDispatcher("/WEB-INF/listarConsultas.jsp").forward(request, response);
			return;
		}
		
		if (nombreConsulta == null || nombreConsulta.isBlank()) {
			response.sendRedirect(request.getContextPath() + "/consultarDiaConsulta");
			return;
		}
		
		DtConsulta dc = port.seleccionarConsulta(nombreConsulta);
				//icdc.seleccionarConsulta(nombreConsulta);
		if (dc == null) {
			response.sendRedirect(request.getContextPath() + "/consultarDiaConsulta"); //Acá estaría bueno que muestre mensaje de error y no que redireccione
			return;
		}
		
		String nombreDia = dc.getNombreDia();
		request.setAttribute("consulta", dc);
		request.setAttribute("nombreDia", nombreDia);
		
		DtMedico medico = (DtMedico) port.seleccionarUsuario(dc.getNicknameMedico());
				//icu.seleccionarUsuario(dc.getNicknameMedico());
		request.setAttribute("medicoConsulta", medico);
		
		DtDiaConsultaDetallado dia = port.getDTDiaConsultaDetalladoAceptadas(nombreDia);
				//icdc.getDTDiaConsultaDetalladoNombre(nombreDia);
		if (dia != null) {
			request.setAttribute("imagenDia", dia.getImagen());
		}
		
		String[] especialidades = (String[]) port.getNombreEspecialidades().getItem().toArray(new String[0]);
				//ice.getNombreEspecialidades();
		Arrays.sort(especialidades,  String.CASE_INSENSITIVE_ORDER);
		request.setAttribute("especialidades", especialidades);
		
		//Se fija si el usuario es paciente, agrego los beneficios y si tiene una reserva en la consulta, se cargan en atributos
		if ("paciente".equals(rol)) {
			String nickname = (String) session.getAttribute("nickname");
			request.setAttribute("beneficios", port.listarBeneficioAnualesConOrdenesDisponibles(nickname));
					//icu.listarBeneficioAnualesConOrdenesDisponibles(nickname));
			for (DtReserva r : dc.getReservas()) {
				if (r.getNicknamePaciente().equals(nickname)) {
					request.setAttribute("miReserva", r);
					break;
				}
			}
		}
		request.getRequestDispatcher("/WEB-INF/consultarConsulta.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		servicios.Publicador port = config.ClienteWS.getPort();
	    String accion = request.getParameter("accion");
	    // Otras solicitudes mantienen el comportamiento anterior
	    if (!"archivar".equals(accion)) {
	        doGet(request, response);
	        return;
	    }
	    HttpSession session = request.getSession(false);
	    // Debe haber un médico autenticado
	    if (session == null|| !"medico".equals(session.getAttribute("rol"))|| session.getAttribute("nickname") == null) {
	        response.sendError(HttpServletResponse.SC_FORBIDDEN,"Solo un médico VERIFICADO puede archivar consultas.");
	        return;
	    }
	    String nickMedico = (String) session.getAttribute("nickname");
	    String nombreConsulta = request.getParameter("nombreConsulta");
	    if (nombreConsulta == null || nombreConsulta.isBlank()) {
	        response.sendError(HttpServletResponse.SC_BAD_REQUEST,"Debe indicar una consulta.");
	        return;
	    }
	    String nombreCodificado =URLEncoder.encode(nombreConsulta, StandardCharsets.UTF_8);
	    try {
	        // La lógica valida propietario, estado y fecha de la consulta
	        port.archivarConsulta(nickMedico, nombreConsulta);
	    	//icu.archivarConsulta(nickMedico, nombreConsulta);
	        session.setAttribute("mensaje","Consulta archivada correctamente.");
	        response.sendRedirect(request.getContextPath()+ "/perfil?nick="+ URLEncoder.encode(nickMedico, StandardCharsets.UTF_8));
	    } catch (LaConsultaNoPuedeArchivarseException_Exception e) {
	        session.setAttribute("errorGlobal","La consulta no puede archivarse. Debe estar aceptada "+ "y tener una fecha anterior a hoy.");
	        response.sendRedirect(request.getContextPath()+ "/consultarConsulta?nombreConsulta=" + nombreCodificado);
	    }
	}

}

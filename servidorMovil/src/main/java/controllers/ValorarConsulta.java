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
import servicios.DtPaciente;
import servicios.DtReserva;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

/**
 * Servlet implementation class ValorarConsulta
 */
@WebServlet("/consulta")
public class ValorarConsulta extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ValorarConsulta() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    	HttpSession session = request.getSession(false);
    	servicios.Publicador port = config.ClienteWS.getPort();
    	String nombreConsulta = request.getParameter("nombreConsulta");
    	String especialidad = request.getParameter("especialidad");

    	//Esto es cuando se selecciona una especialidad en la lista de especialidades y se muestran las consultas con dicha especialidad
    	if (especialidad != null && !especialidad.isBlank()) {
    		List<DtConsulta> consultas = port.listarConsultasPorEspecialidad(especialidad).getItem();
    		request.setAttribute("consultas", consultas);
    		request.setAttribute("especialidadFiltro", especialidad);
    		String[] especialidades = (String[]) port.getNombreEspecialidades().getItem().toArray(new String[0]);
    		Arrays.sort(especialidades, String.CASE_INSENSITIVE_ORDER);
    		request.setAttribute("especialidades", especialidades);
    		request.getRequestDispatcher("/WEB-INF/mostrarConsultas.jsp").forward(request, response);
    		return;
    	}

    	if (nombreConsulta == null || nombreConsulta.isBlank()) {
    		response.sendRedirect(request.getContextPath() + "/mostrarConsultas");
    		return;
    	}

    	DtConsulta dc = port.seleccionarConsulta(nombreConsulta);
    	if (dc == null) {
    		response.sendRedirect(request.getContextPath() + "/mostrarConsultas"); //Acá estaría bueno que muestre mensaje de error y no que redireccione
    		return;
    	}

    	String nombreDia = dc.getNombreDia();
    	request.setAttribute("consulta", dc);
    	request.setAttribute("nombreDia", nombreDia);

    	DtMedico medico = (DtMedico) port.seleccionarUsuario(dc.getNicknameMedico());
    	request.setAttribute("medicoConsulta", medico);

    	DtDiaConsultaDetallado dia = port.getDTDiaConsultaDetalladoAceptadas(nombreDia);
    	if (dia != null) {
    		request.setAttribute("imagenDia", dia.getImagen());
    	}

    	String[] especialidades = (String[]) port.getNombreEspecialidades().getItem().toArray(new String[0]);
    	Arrays.sort(especialidades, String.CASE_INSENSITIVE_ORDER);
    	request.setAttribute("especialidades", especialidades);

    	//Datos del paciente: beneficios y su reserva en la consulta (si tiene)
    	String nickname = (String) session.getAttribute("nickname");
    	request.setAttribute("beneficios", port.listarBeneficioAnualesConOrdenesDisponibles(nickname).getItem());
    	for (DtReserva r : dc.getReservas()) {
    		if (r.getNicknamePaciente().equals(nickname)) {
    			request.setAttribute("miReserva", r);
    			break;
    		}
    	}

    	request.getRequestDispatcher("/WEB-INF/valorarConsulta.jsp").forward(request, response);
    }

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		HttpSession session = request.getSession(false);
		servicios.Publicador port = config.ClienteWS.getPort();
		String nombreConsulta = request.getParameter("nombreConsulta");
		String nickname = (String) session.getAttribute("nickname");
		String calif = (String) request.getParameter("calificacion");
		int calificacion = Integer.parseInt(calif);
		port.valorarConsulta(nickname, nombreConsulta, calificacion);
	}

}

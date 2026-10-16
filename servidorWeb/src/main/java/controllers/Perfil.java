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
		String nickUsuario = request.getParameter("nick");
		String nick = (String) session.getAttribute("nickname");
		String rol = (String) session.getAttribute("rol");
		DTUsuario dtu = icu.seleccionarUsuario(nick);
		request.setAttribute("rol", rol);
		if ("medico".equals(rol)) {
		String[] listaEsp = ice.getNombreEspecialidades();
		/* no toquen el perfil de usuario, ya sé la solución, lo implementé mal */
		request.setAttribute("usuario", dtu);
		List<DTConsulta> consultas = ((DTMedico) dtu).getConsultas();
		List<DTConsulta> consultasAceptadas = new ArrayList<>();
        if(consultas!=null) {
        	for(DTConsulta dc : consultas) {
        		if(dc.getEstadoActual()==EstadoConsulta.Aceptada) 
					consultasAceptadas.add(dc);
        	}
        }
        request.setAttribute("consultas", consultasAceptadas);
		request.setAttribute("especialidades", listaEsp);
		
		if (nickUsuario != null && nickUsuario.equals(nick)) {	
			request.setAttribute("consultas", consultas);
			request.setAttribute("perfilDeSiMismo", true);
		}
		
		}
		else if ("paciente".equals(rol) && (nickUsuario != null && nickUsuario.equals(nick))) {
			List<DTReserva> reservas = ((DTPaciente) dtu).getReservas();
			request.setAttribute("reservas", reservas);
			}
		
		 request.getRequestDispatcher("/WEB-INF/perfil.jsp").forward(request, response);
}


	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}

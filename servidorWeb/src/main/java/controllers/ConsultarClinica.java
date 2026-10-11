package controllers;

import jakarta.servlet.ServletException;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import logica.Fabrica;
import logica.IControladorClinica;
import java.util.List;
import datatypes.DTClinica;
/**
 * Servlet implementation class ConsultarClinica
 */
@WebServlet("/ConsultarClinica")
public class ConsultarClinica extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private IControladorClinica icc;

    /**
     * Default constructor. 
     */
    public ConsultarClinica() {
        icc= Fabrica.getInstance().getIControladorClinica();
    }
    // SOLO PARA PROBAR
    @Override
    public void init() throws ServletException {
        try {
            icc.altaClinica(
                "Hospital Británico",
                "Hospital general privado",
                "Av. Italia 2420",
                350,
                1400,
                "https://www.hospitalbritanico.org.uy/"
            );
            icc.altaClinica(
                    "Casmu",
                    "Hospital general publico",
                    "Av. Italia 16000",
                    500,
                    1400,
                    "https://www.hospitalbritanico.org.uy/"
                );
        } catch (Exception e) {
            // si ya existe, no hago nada
        }
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String nombreClinica=request.getParameter("nombre");//obtengo el nombre de la clinica q selecciono el user
		if(nombreClinica==null) { //el servlet le llega la info de q debe listar ninguna fue elegida
		List<String> clinicas=icc.listarNombreClinicas();
		request.setAttribute("nombre", clinicas);//luego el jsp tendra nombre como clave para poder buscar cada clinica
		request.getRequestDispatcher("/html/consultarClinica.jsp").forward(request,response);
		}else { //al servlet le llega el nombre de la clinica a la q debera mostrar
		DTClinica dt= icc.seleccionarClinica(nombreClinica);
		request.setAttribute("infoClinica", dt);
		request.getRequestDispatcher("/html/detalleClinica.jsp").forward(request, response);				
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

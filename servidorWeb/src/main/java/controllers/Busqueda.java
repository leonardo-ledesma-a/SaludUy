package controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import servicios.DtConsulta;
import servicios.DtDiaConsulta;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import config.ClienteWS;


@WebServlet("/busqueda")
public class Busqueda extends HttpServlet {
	private static final long serialVersionUID = 1L;
       

    public Busqueda() {
        super();
 
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	
	servicios.Publicador port = ClienteWS.getPort();
	String query = request.getParameter("query") == null ? "" : request.getParameter("query");
	String orden = request.getParameter("orden");

	List<DtDiaConsulta> diasConsulta;			
	List<DtConsulta> consultas;
	
	if ("az".equals(orden)) {
		diasConsulta = new ArrayList<>(port.filtrarDiasConsultaAZ(query).getItem());
		consultas = new ArrayList<>(port.filtrarConsultasAceptadasAZ(query).getItem());
	} else if ("za".equals(orden)){
		diasConsulta = new ArrayList<>(port.filtrarDiasConsultaZA(query).getItem());
		consultas = new ArrayList<>(port.filtrarConsultasAceptadasZA(query).getItem());
	} else {
		diasConsulta = new ArrayList<>(port.filtrarDiasConsultaFechaCreciente (query).getItem());
		consultas = new ArrayList<>(port.filtrarConsultasAceptadasFechaCreciente(query).getItem());
	}
	
	String[] especialidades = (String[]) port.getNombreEspecialidades().getItem().toArray(new String[0]);
	
	request.setAttribute("query", query);
	request.setAttribute("orden", orden);
	request.setAttribute("dias", diasConsulta);
	request.setAttribute("consultas", consultas);
	request.setAttribute("especialidades", especialidades);
	request.getRequestDispatcher("/WEB-INF/resultadosBusqueda.jsp").forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}

package controllers;

import jakarta.mail.Session;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import servicios.DtCertificado;
import servicios.UsuarioNoExisteException_Exception;

import java.io.IOException;

import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Paragraph;

import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

/*import datatypes.DTCertificado;
import datatypes.DTConsulta;
import datatypes.DTPaciente;
import datatypes.DTReserva;
import logica.Fabrica;
import logica.IControladorUsuario;*/

import com.itextpdf.io.font.constants.StandardFonts;
import com.itextpdf.kernel.font.PdfFont;
import com.itextpdf.kernel.font.PdfFontFactory;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Text;
import com.itextpdf.layout.properties.TextAlignment;
/**
 * Servlet implementation class CertificadoAsistencia
 */
@WebServlet("/certificadoAsistencia")
public class CertificadoAsistencia extends HttpServlet {
	private static final long serialVersionUID = 1L;
	//IControladorUsuario icu;
    /**
     * @see HttpServlet#HttpServlet()
     */
    public CertificadoAsistencia() {
    	//this.icu = Fabrica.getInstance().getIControladorUsuario();
        
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession sesion = request.getSession(false);
		String nickPaciente = (String) sesion.getAttribute("nickname");
		String nombreConsulta = request.getParameter("nombreConsulta");
		if (nickPaciente == null || nombreConsulta == null) {
			response.sendRedirect(request.getContextPath() + "/inicio");
			return;
		}
		
		servicios.Publicador port = config.ClienteWS.getPort();
		DtCertificado datos;
		try {
			datos = port.getDatosCertificado(nickPaciente, nombreConsulta);
		} catch (UsuarioNoExisteException_Exception e) {
			sesion.setAttribute("errorGlobal", e.getMessage());
			response.sendRedirect(request.getContextPath() + "/inicio");
			return;
		}
		
		response.setContentType("application/pdf");
		response.setHeader("Content-Disposition", "attachment; filename=\"certificado-asistencia.pdf\"");
		
		
		try (PdfWriter writer = new PdfWriter(response.getOutputStream());
			     PdfDocument pdf = new PdfDocument(writer);
			     Document doc = new Document(pdf)) {

			    PdfFont normal = PdfFontFactory.createFont(StandardFonts.HELVETICA);
			    PdfFont negrita = PdfFontFactory.createFont(StandardFonts.HELVETICA_BOLD);
			    doc.setFont(normal);
			    doc.setMargins(60, 60, 60, 60);

			    doc.add(new Paragraph("Certificado de Asistencia")
			            .setFont(negrita)
			            .setFontSize(22)
			            .setTextAlignment(TextAlignment.CENTER)
			            .setMarginBottom(30));

			    doc.add(new Paragraph("Consulta " + nombreConsulta)
			            .setFontSize(13)
			            .setMarginBottom(10));

			    doc.add(new Paragraph()
			            .add(new Text("Paciente: ").setFont(negrita))
			            .add(datos.getNombrePaciente())
			            .setFontSize(13)
			            .setMarginBottom(10));

			    doc.add(new Paragraph()
			            .add(new Text("Fecha: ").setFont(negrita))
			            .add(String.valueOf(datos.getFecha()))
			            .setFontSize(13)
			            .setMarginBottom(10));

			    doc.add(new Paragraph()
			            .add(new Text("Hora: ").setFont(negrita))
			            .add(String.valueOf(datos.getHora()))
			            .setFontSize(13)
			            .setMarginBottom(10));

			    doc.add(new Paragraph()
			            .add(new Text("Clínica: ").setFont(negrita))
			            .add(datos.getClinica())
			            .setFontSize(13));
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

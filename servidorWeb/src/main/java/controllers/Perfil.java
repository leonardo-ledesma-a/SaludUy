package controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.Part;
import jakarta.xml.ws.soap.SOAPFaultException;

import servicios.DtBeneficioAnual;
import servicios.DtConsulta;
import servicios.DtConsultaArchivada;
import servicios.DtMedico;
import servicios.DtPaciente;
import servicios.DtUsuario;
import servicios.EspecialidadEnUsoException_Exception;
import servicios.IOException_Exception;
import servicios.Mes;
import servicios.UsuarioNoExisteException_Exception;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Servlet implementation class ModificarUsuario
 */
@MultipartConfig(maxFileSize = 5 * 1024 * 1024)
@WebServlet("/perfil")
public class Perfil extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Perfil() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**.,
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		servicios.Publicador port = config.ClienteWS.getPort();
		HttpSession session = request.getSession(false);
		String nickUsuarioSolicitado = (String) request.getParameter("nick");
		String nickUsuarioSesion = (session != null) ? (String) session.getAttribute("nickname") : null;
		String rolUsuarioSolicitado = (String) request.getAttribute("rol");
		String rolUsuarioLogueado = (session != null) ? (String) session.getAttribute("rol") : null;
		DtUsuario DTUsuarioLogueado;
		try {
			DTUsuarioLogueado = (nickUsuarioSesion != null) ? port.seleccionarUsuario(nickUsuarioSesion) : null;
		} catch (UsuarioNoExisteException_Exception e) {
			DTUsuarioLogueado = null;
		}
		DtUsuario DTUsuarioSolicitado;
		try {

			DTUsuarioSolicitado = port.seleccionarUsuario(nickUsuarioSolicitado);
		} catch (UsuarioNoExisteException_Exception e) {
			response.sendError(HttpServletResponse.SC_NOT_FOUND, "Usuario no encontrado");
		    return;
		}
		boolean tienenMismoNick;
		if (nickUsuarioSolicitado != null)
			tienenMismoNick = nickUsuarioSolicitado.equals(nickUsuarioSesion);
		else 
			tienenMismoNick = false;
		// Recuperamos el historial archivado únicamente para el perfil propio
		if (tienenMismoNick) {
		    List<DtConsultaArchivada> consultasArchivadas = new ArrayList<>();
		    if (DTUsuarioSolicitado instanceof DtMedico) {consultasArchivadas = port.listarConsultasArchivadasMedico(nickUsuarioSolicitado).getItem();
		    } 
		    else if (DTUsuarioSolicitado instanceof DtPaciente) {consultasArchivadas = port.listarConsultasArchivadasPaciente(nickUsuarioSolicitado).getItem();
		    }
		    request.setAttribute("consultasArchivadas", consultasArchivadas);
		}

		List<DtConsulta> consultas = null;
		
		/* me estoy viendo mi propio perfil */
		if (nickUsuarioSolicitado != null && tienenMismoNick) {
			 request.setAttribute("usuario", DTUsuarioLogueado);
			 request.setAttribute("perfilDeSiMismo", true);
			 String imagenlog = (String) session.getAttribute("foto");
			 request.setAttribute("foto", imagenlog);

			 /* soy paciente */ 
			 if (DTUsuarioLogueado instanceof DtPaciente){
				List<DtBeneficioAnual> beneficiosAnuales;
				try {
					beneficiosAnuales = port.listarBeneficioAnuales(nickUsuarioSolicitado).getItem();
				} catch (UsuarioNoExisteException_Exception e) {
					beneficiosAnuales = new ArrayList<DtBeneficioAnual>();
				}
				request.setAttribute("beneficiosAnuales", beneficiosAnuales);

			 }
				/* soy médico */ 
			 else if (DTUsuarioLogueado instanceof DtMedico) {
				 	consultas = ((DtMedico) DTUsuarioLogueado).getConsultas();
					request.setAttribute("consultas", consultas);
					List<String> listEsp = ((DtMedico) DTUsuarioLogueado).getEspecialidades();
					List<String> listaEspGlobal = new ArrayList<>(port.getNombreEspecialidades().getItem());
					request.setAttribute("especialidades", listEsp);
					listaEspGlobal.removeAll(listEsp);
					request.setAttribute("especialidadesQueNoTiene", listaEspGlobal);
					session.setAttribute("mesLicencia", ((DtMedico) DTUsuarioLogueado).getLicencia().value());
				}
				request.setAttribute("rol", rolUsuarioLogueado);
				
			}
		
		
	   /* controlo cuando no son la misma persona y seteo todos los atributos para el mismo */
		else if (!tienenMismoNick) {	
			
			if (DTUsuarioSolicitado instanceof DtMedico) {
				consultas = ((DtMedico) DTUsuarioSolicitado).getConsultas();
				List<String> listaEsp = ((DtMedico) DTUsuarioSolicitado).getEspecialidades();
				request.setAttribute("especialidades", listaEsp); 
				List<DtConsulta> consultasAceptadas = new ArrayList<>();
				
				 if(consultas != null) {
			        	for(DtConsulta dc : consultas) {
			        		if(dc.getEstadoActual() != null && "Aceptadas".equals(dc.getEstadoActual().value())) 
								consultasAceptadas.add(dc);
			        	}
			}
				 request.setAttribute("consultas", consultasAceptadas);
				
			}
			request.setAttribute("usuario", DTUsuarioSolicitado);
			request.setAttribute("perfilDeSiMismo", false);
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
		servicios.Publicador port = config.ClienteWS.getPort();
		HttpSession session = request.getSession(false);
		if (session == null || session.getAttribute("nickname") == null) {
		    response.sendRedirect(request.getContextPath() + "/iniciarSesion");
		    return;
		}
		
		//Esto es para separar el form completo de cuando se agrega o elimina una especialidad
		String nick = (String) session.getAttribute("nickname");
		String accion = request.getParameter("accion");
		if ("borrarEspecialidad".equals(accion) || "agregarEspecialidad".equals(accion)) {
		    DtUsuario u;
		    try {
		    	u = port.seleccionarUsuario(nick);
		    } catch (UsuarioNoExisteException_Exception e) {
		    	response.sendRedirect(request.getContextPath() + "/iniciarSesion");
		    	return;
		    }
		    if (u instanceof DtMedico med) {
		        List<String> esps = med.getEspecialidades();
		        String aBorrar  = request.getParameter("espElegida");
		        String aAgregar = request.getParameter("espAgregar");
		        if (aBorrar  != null) esps.remove(aBorrar);
		        if (aAgregar != null && !esps.contains(aAgregar)) esps.add(aAgregar);
		        try {
		        	servicios.StringArray arregloEsp = new servicios.StringArray();
		        	arregloEsp.getItem().addAll(esps);
		        	port.editarMedico(nick, med.getNombre(), med.getApellido(), med.getNroRegistro(), med.getLicencia(), med.getCostoAdicional(), med.getSitioWeb(), arregloEsp, med.getFoto());
		            session.setAttribute("mensaje", "Especialidades actualizadas con éxito.");
		        } catch (EspecialidadEnUsoException_Exception e) {
		            session.setAttribute("errorGlobal",
		                "La especialidad no se puede eliminar porque está actualmente en uso.");
		        } catch (UsuarioNoExisteException_Exception e) {
		        	session.setAttribute("errorGlobal", e.getMessage());
		        }
		    }
		    response.sendRedirect(request.getContextPath() + "/perfil?nick="
		            + java.net.URLEncoder.encode(nick, "UTF-8"));
		    return;
		}
		String nombre = (String) request.getParameter("nombre");
		String apellido = (String) request.getParameter("apellido");
		DtUsuario usuario;
		try {
			usuario = port.seleccionarUsuario(nick);
		} catch (UsuarioNoExisteException_Exception e) {
			response.sendRedirect(request.getContextPath() + "/iniciarSesion");
			return;
		}
		
		if (nombre == null || nombre.isBlank() || apellido == null || apellido.isBlank()) {
		    session.setAttribute("errorGlobal", "El nombre y el apellido no pueden estar vacíos.");
		    response.sendRedirect(request.getContextPath() + "/perfil?nick="
		            + java.net.URLEncoder.encode(nick, "UTF-8"));
		    return;
		}

		if (usuario instanceof DtPaciente) {
		    String error = validarPaciente(request);
		    if (error != null) {
		        session.setAttribute("errorGlobal", error);
		        response.sendRedirect(request.getContextPath() + "/perfil?nick="
		                + java.net.URLEncoder.encode(nick, "UTF-8"));
		        return;
		    }
		}
		
		Part part = request.getPart("foto");
		String nombreOriginal = (part != null) ? part.getSubmittedFileName() : null;
		String foto = usuario.getFoto();   // conserva la actual

		if (nombreOriginal != null && !nombreOriginal.isBlank()) {
		    int punto = nombreOriginal.lastIndexOf('.');
		    String extension = (punto > 0 && punto < nombreOriginal.length() - 1) ? nombreOriginal.substring(punto).toLowerCase() : "";

		    if (!List.of(".jpg", ".jpeg", ".png").contains(extension)) {
		        session.setAttribute("errorGlobal", "El formato debe ser jpg, jpeg o png.");
		        response.sendRedirect(request.getContextPath() + "/perfil?nick=" + java.net.URLEncoder.encode(nick, "UTF-8"));
		        return;
		    }

		    byte[] contenido;
		    try (InputStream input = part.getInputStream()) {
		        contenido = input.readAllBytes();
		    }

		    try {
		        foto = port.guardarImagen(contenido, nombreOriginal);
		    } catch (IOException_Exception e) {
		        session.setAttribute("errorGlobal", "No se pudo guardar la imagen.");
		        response.sendRedirect(request.getContextPath() + "/perfil?nick=" + java.net.URLEncoder.encode(nick, "UTF-8"));
		        return;
		    } catch (SOAPFaultException e) {
		        session.setAttribute("errorGlobal", e.getMessage());
		        response.sendRedirect(request.getContextPath() + "/perfil?nick=" + java.net.URLEncoder.encode(nick, "UTF-8"));
		        return;
		    }
		}
		
		if (usuario instanceof DtMedico ) {
					try {
						List<String> especialidades = ((DtMedico) usuario).getEspecialidades(); 
						String registro = (String) request.getParameter("nroRegistro");
						String stringLicencia = request.getParameter("mesLicencia");
						if (stringLicencia == null || stringLicencia.isBlank()) {
						    stringLicencia = (String) session.getAttribute("mesLicencia");
						}
						if (stringLicencia == null) {
						    session.setAttribute("errorGlobal", "Por favor, ingrese un mes.");
						    response.sendRedirect(request.getContextPath() + "/perfil?nick="
						            + java.net.URLEncoder.encode(nick, "UTF-8"));
						    return;
						}
						Mes mesLicencia = Mes.fromValue(stringLicencia);
						    
						String costoStr = request.getParameter("costoAdicional");
						if (costoStr == null || costoStr.isBlank()) {
						    session.setAttribute("errorGlobal", "Por favor, ingrese un porcentaje adicional.");
						    response.sendRedirect(request.getContextPath() + "/perfil?nick="+ java.net.URLEncoder.encode(nick, "UTF-8"));
						    return;
						}
							float costoAdicional = Float.parseFloat(costoStr.replace(',', '.'));
							String web = request.getParameter("sitioWeb");
							servicios.StringArray arregloEsp = new servicios.StringArray();
				        	arregloEsp.getItem().addAll(especialidades);
				        	port.editarMedico(nick, nombre, apellido, registro, mesLicencia, costoAdicional, web, arregloEsp, foto);
							session.setAttribute("foto", foto);
							session.setAttribute("mensaje", "Datos de usuario modificados con éxito.");
							response.sendRedirect(request.getContextPath() + "/perfil?nick=" + java.net.URLEncoder.encode(nick, "UTF-8"));
						}
					catch (EspecialidadEnUsoException_Exception e) {
						request.setAttribute("error", e.getMessage());
						request.setAttribute("mensaje", e.getMessage());
						 session.setAttribute("errorGlobal", "La especialidad no se puede eliminar porque está actualmente en uso.");
						 response.sendRedirect(request.getContextPath() + "/perfil?nick="+ java.net.URLEncoder.encode(nick, "UTF-8"));
						 return;
					
					}
					catch (NumberFormatException e) {
						session.setAttribute("errorGlobal", "Por favor, ingrese un porcentaje válido.");
						response.sendRedirect(request.getContextPath() + "/perfil?nick=" + java.net.URLEncoder.encode(nick, "UTF-8"));
						return;
					}
					catch (IllegalArgumentException e) {
						session.setAttribute("errorGlobal", "Por favor, ingrese un mes válido.");
						response.sendRedirect(request.getContextPath() + "/perfil?nick="+ java.net.URLEncoder.encode(nick, "UTF-8"));
						return;
					}
					catch (UsuarioNoExisteException_Exception e) {
						session.setAttribute("errorGlobal", e.getMessage());
						response.sendRedirect(request.getContextPath() + "/inicio");
						return;
					}
				}
		else if (usuario instanceof DtPaciente) {
			LocalDate fechaNacimiento = LocalDate.parse(request.getParameter("fechaNacimiento"));
			LocalDate fechaIngreso = LocalDate.parse(request.getParameter("fechaIngreso"));
			String ci = request.getParameter("ci");
			String antecedentes = request.getParameter("antecedentes");
			try {
				port.editarPaciente(nick, nombre, apellido, fechaNacimiento.toString(), fechaIngreso.toString(), ci, antecedentes, foto);
			} catch (UsuarioNoExisteException_Exception e) {
				session.setAttribute("errorGlobal", e.getMessage());
				response.sendRedirect(request.getContextPath() + "/inicio");
				return;
			}
			session.setAttribute("foto", foto);
		    session.setAttribute("mensaje", "Datos de usuario modificados con éxito.");
		    response.sendRedirect(request.getContextPath() + "/perfil?nick="+ java.net.URLEncoder.encode(nick, "UTF-8"));
		}
	}
	
	private static LocalDate parsearFecha(String s) {
	    try {
	        return (s == null || s.isBlank()) ? null : LocalDate.parse(s);
	    } catch (java.time.format.DateTimeParseException e) {
	        return null;
	    }
	}
	
	private static boolean cedulaValida(String ci) {
	    if (ci == null) return false;
	    String d = ci.trim();
	    if (!d.matches("\\d{7,8}")) return false;
	    if (d.charAt(0) == '0') return false;

	    d = String.format("%8s", d).replace(' ', '0');

	    int[] pesos = {2, 9, 8, 7, 6, 3, 4};
	    int suma = 0;
	    for (int i = 0; i < 7; i++) {
	        suma += pesos[i] * (d.charAt(i) - '0');
	    }
	    int verificador = (10 - suma % 10) % 10;
	    return verificador == (d.charAt(7) - '0');
	}
	
	/** Devuelve el mensaje de error, o null si todo está bien. */
	private String validarPaciente(HttpServletRequest request) {
	    String ci = request.getParameter("ci");
	    if (ci == null || !ci.trim().matches("\\d{7,8}")) {
	        return "La cédula debe tener 7 u 8 dígitos, sin puntos ni guiones.";
	    }
	    
	    if(!cedulaValida(ci)) {
	    	return "La cédula ingresada no es válida.";
	    }
	    
	    LocalDate nac = parsearFecha(request.getParameter("fechaNacimiento"));
	    if (nac == null) {
	        return "Ingrese una fecha de nacimiento válida.";
	    }
	    
	    LocalDate ing = parsearFecha(request.getParameter("fechaIngreso"));
	    if (ing == null) {
	        return "Ingrese una fecha de ingreso válida.";
	    }
	    
	    if (nac.isAfter(LocalDate.now()))
	        return "La fecha de nacimiento no puede ser futura.";
	    if (ing.isAfter(LocalDate.now()))
	        return "La fecha de ingreso no puede ser futura.";
	    if (ing.isBefore(nac))
	        return "La fecha de ingreso no puede ser anterior a la de nacimiento.";

	    return null;
	}
}
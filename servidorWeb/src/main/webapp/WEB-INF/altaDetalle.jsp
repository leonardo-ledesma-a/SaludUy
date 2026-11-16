<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.net.URLEncoder" %>

<!DOCTYPE html>
<html lang="es-UY">
<head>
	<meta name="viewport" content="width=device-width, initial-scale=1">
	<meta charset="UTF-8">
	<title>Detalle Consulta | SaludUy</title>
	<link rel="icon" type="image/png" href="<%= request.getContextPath() %>/img/logo.png">
	<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
	<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">
	<link rel="stylesheet" href="<%= request.getContextPath() %>/css/base.css">
		
</head>
<body>
	<!-- HEADER -->
  	<jsp:include page="header.jsp" />
  	
  	<%
    boolean preguntarMed = request.getAttribute("preguntarMed") != null;
    String nick = request.getParameter("nicknamePaciente");
    String consulta = request.getParameter("nombreConsulta");
%>

<% if (preguntarMed && nick != null && consulta != null) { %>
    <div class="modal d-block" tabindex="-1" style="background: rgba(0, 0, 0, .5);">
        <div class="modal-dialog modal-dialog-centered">
            <div class="modal-content">
                <div class="modal-body text-center p-4">
                    <h5 class="mb-3">Detalle guardado</h5>
                    <p>¿Querés agregar medicamentos?</p>
                    <div class="d-flex justify-content-center gap-2">
                        <a class="btn btn-default"
                           href="<%= request.getContextPath() %>/agregarMedicamentos?nicknamePaciente=<%= URLEncoder.encode(nick, "UTF-8") %>&nombreConsulta=<%= URLEncoder.encode(consulta, "UTF-8") %>">Sí</a>
                        <a class="btn btn-secondary"
                           href="<%= request.getContextPath() %>/inicio">No</a>
                    </div>
                </div>
            </div>
        </div>
    </div>
<% } %>
  	
	<div class="container py-5 position-relative">
    	<div class="row justify-content-center">
      		<div class="col-lg-8">
        		<div class="card glass shadow-lg">
          			<div class="card-body p-4">
            			<h1 class="h3 text-center mb-4">Detallar Consulta</h1>
            			
            			<!-- Mensaje de error -->
            			<% String error = (String) request.getAttribute("error"); %>
    					<% if (error != null) { %>
      						<div class="alert alert-danger"><%= error %></div>
 					   	<% } %>
 					   	
            			<form method="post"
     					 action="<%= request.getContextPath() %>/altaDetalle?nicknamePaciente=<%= URLEncoder.encode(request.getParameter("nicknamePaciente"), "UTF-8") %>&nombreConsulta=<%= URLEncoder.encode(request.getParameter("nombreConsulta"), "UTF-8") %>" method="post">

						    <div class="mb-3">
						        <input type="checkbox" id="no_asistio" name="no_asistio" class="form-check-input">
						        <label for="no_asistio" class="form-label">No asistió</label>
						    </div>
						
						    <div class="mb-3">
						        <label for="motivo" class="form-label">Motivo de la consulta:</label>
						        <input type="text" id="motivo" name="motivo" class="form-control" required>
						    </div>
						
						    <div class="mb-3">
						        <label for="diagnostico" class="form-label">Diagnóstico:</label>
						        <input type="text" id="diagnostico" name="diagnostico" class="form-control" placeholder="opcional">
						    </div>
						   
						    <div class="d-flex justify-content-center gap-2">
						        <button type="button" class="btn btn-secondary" onclick="history.back()">Cancelar</button>
						       	<button type="submit" class="btn btn-default">Confirmar</button>
						    </div>
						</form>
            		</div>
            	</div>
            </div>
		</div>
	</div>
	

	<!-- JAVASCRIPT -->
	<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js" integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI" crossorigin="anonymous"></script>
	<script src="<%= request.getContextPath() %>/js/detalleConsulta.js" defer></script>
</body>
</html>
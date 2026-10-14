<%@ page import="datatypes.DTPaciente"%>

<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List"%>
<%-- Llamo al servlet consultarMedico  --%>
<%
DTPaciente paciente = (DTPaciente) request.getAttribute("usuario");
%>
<%
boolean perfilDeSiMismo = Boolean.TRUE.equals(
    request.getAttribute("perfilDeSiMismo"));
%>
<!DOCTYPE html>
<html lang="es-UY">
<head>
<meta charset="utf-8">
<!-- TITULO QUE APARECE EN LA PESTAÑA -->
<title><%= paciente.getNickname() %> | SaludUy</title>
<link rel="icon" type="image/png" href="<%= request.getContextPath() %>/img/logo.png">

<link rel="stylesheet"
	href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">

<!-- LINK PARA USAR BOOTSTRAP -->
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css"
	rel="stylesheet"
	integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB"
	crossorigin="anonymous">
<!-- TAMBIEN DE BOOTSTRAP,ES PARA EL TAMAñO -->
<meta name="viewport" content="width=device-width, initial-scale=1">

<!-- LINKEO A CSS -->
<link rel="stylesheet"
	href="<%= request.getContextPath() %>/css/base.css">
	<jsp:include page="header.jsp"/>
</head>
<body>

	<div class="container py-5 position-relative">

		<div class="container mt-5">
			<div class="card shadow-sm p-4 rounded-4">
				<h2 class="text-center mb-4">Información sobre el Usuario</h2>
				<% if (paciente.getFoto() != null && !paciente.getFoto().isBlank()) { %>
    					<div class="text-center mb-4">
        					<img src="<%= request.getContextPath() %>/img/<%= paciente.getFoto() %>"
             					alt="Foto del paciente"
             					class="rounded-circle"
             					style="width: 130px; height: 130px; object-fit: cover;">
    					</div>
					<% } %>
				<div class="row g-4">
					<div class="col-md-6">
						<label class="form-label">Nickname</label> <input type="text"
							class="form-control" value="<%= paciente.getNickname()%>" readonly>
					</div>

					<div class="col-md-6">
						<label class="form-label">Nombre</label> <input type="text"
							class="form-control" value="<%= paciente.getNombre() %>"
							readonly>
					</div>

					<div class="col-md-6">
						<label class="form-label">Apellido</label> <input type="text"
							class="form-control" value="<%= paciente.getApellido() %>"
							readonly>
					</div>

					<div class="col-md-6">
						<label class="form-label">Correo Electrónico</label> <input type="text"
							class="form-control" value="<%= paciente.getCorreo() %>"
							readonly>
					</div>

					<div class="col-md-6">
						<label class="form-label">Fecha Nacimiento</label> <input type="text"
							class="form-control" value="<%= paciente.getFechaNacimiento() %>"
							readonly>
					</div>

					<div class="col-md-6">
						<label class="form-label">Fecha Ingreso</label> <input
							class="form-control" value="<%= paciente.getFechaIngreso() %>"
							readonly>
					</div>
					<div class="col-md-6">
						<label class="form-label">Antecedentes</label> 
						<textarea class="form-control" rows="4" readonly><%= paciente.getAntecedentes() %></textarea>
					</div>
					<% if (perfilDeSiMismo) { %>

				<%			
					List<String> reservas = (List<String>) request.getAttribute("reservas");
				%>

    				<div class="col-md-6">
        				<h5 class="text-center">Reservas</h5>
        					<div class="list-group">
            					<% if (reservas != null) {
                					for (String reserva : reservas) { %>
                					<a href="<%= request.getContextPath() %>/consultarReserva?nombreConsulta=<%= java.net.URLEncoder.encode(reserva, "UTF-8") %>"
   										class="list-group-item list-group-item-action text-center">
    									<%= reserva %>
									</a>
            						<%  }
               					} %>
        					</div>
    				</div>
    				<%} %>
					</div>
				<div class="text-center mt-4">
					<!-- La idea es que ahora vuelva al servlet sin un nombre entonces vuelve a listar los usuarios (es un volver inteligente) -->
					<a href="<%= request.getContextPath() %>/consultarUsuario"
						class="btn btn-default px-5"> Volver </a>
				</div>
				</div>
			</div>
		</div>
	<!-- ESTO ES PARA JAVASCRIPT, DEJAR ABAJO DEL TODO EN BODY -->
	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js"
		integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI"
		crossorigin="anonymous"></script>
	<script src="<%= request.getContextPath() %>/js/mainjs.js"></script>
</body>
</html>
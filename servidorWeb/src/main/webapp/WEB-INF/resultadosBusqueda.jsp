<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="java.net.URLEncoder" %>
<%@ page import="servicios.DtDiaConsulta" %>
<%@ page import="servicios.DtConsulta" %>

<%!
	// Escapa texto del usuario antes de imprimirlo en el HTML
	private static String esc(String s) {
		if (s == null) return "";
		return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\"", "&quot;");
	}
%>

<!doctype html>
<html lang="es-UY">
	<head>
		<meta charset="utf-8">
		<meta name="viewport" content="width=device-width, initial-scale=1">

		<%
			// Atributos que carga el servlet de búsqueda antes de hacer forward a esta JSP
			String query = (String) request.getAttribute("query");
			String orden = (String) request.getAttribute("orden");
			List<DtDiaConsulta> dias = (List<DtDiaConsulta>) request.getAttribute("dias");
			List<DtConsulta> consultas = (List<DtConsulta>) request.getAttribute("consultas");
			if (query == null) query = "";
			if (orden == null) orden = "defecto";
		%>
		<title>Resultados de búsqueda | SaludUy</title>
		<link rel="icon" type="image/png" href="<%= request.getContextPath() %>/img/logo.png">

		<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
		<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">
		<link rel="stylesheet" href="<%= request.getContextPath() %>/css/base.css">
	</head>
	<body>
	
		<jsp:include page="header.jsp" />

		<div class="container-fluid my-5">
			<div class="row g-4">


				<nav class="col-12 col-lg-2">
					<% String rol = (String) session.getAttribute("rol"); %>
									<% if (rol == null) { %>
										<!--  No se le muestra la parte de Acciones al visitante porque no tiene operaciones de dar de alta -->
									<% } else { %>
										<div class="card mb-3">
											<h2 class="card-header text-center">Acciones</h2>
											<div class="list-group list-group-flush text-center">
												<% if ("medico".equals(rol)) { %>
													<a href="<%= request.getContextPath() %>/altaDiaConsulta" class="list-group-item list-group-item-action">Alta de Día de Consulta</a>
													<a href="<%= request.getContextPath() %>/altaConsulta" class="list-group-item list-group-item-action">Alta de Consulta</a>
													<a href="<%= request.getContextPath() %>/altaClinica" class="list-group-item list-group-item-action">Alta de Clínica</a>
													<a href="<%= request.getContextPath() %>/altaEspecialidad" class="list-group-item list-group-item-action">Alta de Especialidad</a>
													<a href="<%= request.getContextPath() %>/altaBeneficioAnual" class="list-group-item list-group-item-action">Alta de Beneficio Anual</a>
													
												<% } else { %>
													<a href="<%= request.getContextPath() %>/altaReserva" class="list-group-item list-group-item-action">Reserva de Consulta</a>
												<% } %>
													
										</div>
									</div>
									<% } %>			
					<!-- Lista de Especialidades -->
					<% if ("paciente".equals(rol)){		%>	
  					<jsp:include page="listarEspecialidades.jsp" />
  					<% }%>
				</nav>
	
				<main class="col-12 col-lg-10">

					
					<div class="card mb-3">
						<div class="card-body d-flex flex-wrap align-items-center justify-content-between gap-2">
							<div>
								<h1 class="h4 mb-0">Resultados de búsqueda</h1>
								<span class="text-secondary">
									<% if (query.isBlank()) { %>
										Mostrando todos los Días de Consulta y Consultas
									<% } else { %>
										Búsqueda: "<%= esc(query) %>"
									<% } %>
								</span>
							</div>

							
							<form action="<%= request.getContextPath() %>/busqueda" method="GET" class="d-flex align-items-center gap-2">
								<input type="hidden" name="query" value="<%= esc(query) %>">
								<label for="orden" class="form-label mb-0">Ordenar por:</label>
								<select id="orden" name="orden" class="form-select form-select-sm w-auto" onchange="this.form.submit()">
									<option value="defecto" <%= "defecto".equals(orden) ? "selected" : "" %>>Por defecto</option>
									<option value="az" <%= "az".equals(orden) ? "selected" : "" %>>Alfabéticamente (A-Z)</option>
									<option value="za" <%= "za".equals(orden) ? "selected" : "" %>>Alfabéticamente (Z-A)</option>
								</select>
								<noscript><button type="submit" class="btn btn-default btn-sm">Ordenar</button></noscript>
							</form>
						</div>
					</div>
					<div class="row g-4">

					<!-- DÍAS DE CONSULTA -->
					<div class="col-12 col-xl-6">
						<div class="card h-100">

						<h2 class="card-header text-center">
							Días de Consulta
						</h2>
						<div class="list-group list-group-flush">
							<% if (dias != null && !dias.isEmpty()) { %>
								<% for (DtDiaConsulta d : dias) { %>
									<a href="<%= request.getContextPath() %>/consultarDiaConsulta?nombreDia=<%= URLEncoder.encode(d.getNombre(), "UTF-8") %>" class="list-group-item list-group-item-action d-flex align-items-center gap-3">
										<div class="rounded overflow-hidden flex-shrink-0 d-flex align-items-center justify-content-center" style="width:100px; height:100px;">
											<% if (d.getImagen() == null || d.getImagen().isBlank()) { %>
												<i class="bi bi-calendar-week text-secondary" style="font-size:4rem;"></i>
											<% } else { %>
												<img src="<%= request.getContextPath() %>/imagen?nombre=<%= URLEncoder.encode(d.getImagen(), "UTF-8") %>" style="width:100%; height:100%; object-fit:cover" alt="<%= esc(d.getNombre()) %>">
											<% } %>
										</div>
										<div>
											<div class="fw-semibold"><%= esc(d.getNombre()) %></div>
											<div class="text-primary-emphasis"><%= esc(d.getClinica()) %></div>
											<small class="text-secondary"><%= esc(d.getDescripcion()) %></small>
										</div>
									</a>
								<% } %>
							<% } else { %>
								<div class="list-group-item text-secondary text-center py-4">No se encontraron Días de Consulta</div>
							<% } %>
						</div>
					</div>
					</div>

					<!-- CONSULTAS -->
					<div class="col-12 col-xl-6">
						<div class="card h-100">
						<h2 class="card-header text-center">
							Consultas
						</h2>
						<div class="list-group list-group-flush">
							<% if (consultas != null && !consultas.isEmpty()) { %>
								<% for (DtConsulta c : consultas) { %>
									<a href="<%= request.getContextPath() %>/consultarConsulta?nombreDia=<%= URLEncoder.encode(c.getNombreDia(), "UTF-8") %>&nombreConsulta=<%= URLEncoder.encode(c.getNombre(), "UTF-8") %>" class="list-group-item list-group-item-action d-flex align-items-center gap-3">
										<div class="rounded overflow-hidden flex-shrink-0 d-flex align-items-center justify-content-center" style="width:100px; height:100px;">
											<% if (c.getImagen() == null || c.getImagen().isBlank()) { %>
												<i class="bi bi-clipboard2-pulse text-secondary" style="font-size:4rem;"></i>
											<% } else { %>
												<img src="<%= request.getContextPath() %>/imagen?nombre=<%= URLEncoder.encode(c.getImagen(), "UTF-8") %>" style="width:100%; height:100%; object-fit:cover" alt="<%= esc(c.getNombre()) %>">
											<% } %>
										</div>
										<div>
											<div class="fw-semibold"><%= esc(c.getNombre()) %></div>
											<div class="text-primary-emphasis"><%= esc(c.getNombreDia()) %></div>
											<small class="text-secondary"><%= esc(String.valueOf(c.getFecha())) %></small>
										</div>
									</a>
								<% } %>
							<% } else { %>
								<div class="list-group-item text-secondary text-center py-4">No se encontraron Consultas</div>
							<% } %>
						</div>
					</div>
					</div>
					</div>
				</main>
			</div>
		</div>
	
		<!-- ESTO ES PARA JAVASCRIPT, DEJAR ABAJO DEL TODO EN BODY -->
		<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js" integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI" crossorigin="anonymous"></script>
	</body>
</html>
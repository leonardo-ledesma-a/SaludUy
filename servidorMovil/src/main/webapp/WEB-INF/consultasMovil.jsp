<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="servicios.DtConsulta" %>
<%@ page import="java.util.List" %>
<%@ page import="java.time.format.DateTimeFormatter" %>
<%@ page import="java.time.LocalDate" %>
<%@ page import="java.net.URLEncoder" %>
<%@ page import="java.nio.charset.StandardCharsets" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>SaludUY</title>

<link rel="icon" type="image/png" href="<%= request.getContextPath() %>/img/logo.png">

<!-- BOOTSTRAP ICONS -->
<link rel="stylesheet"
	href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">

<!-- BOOTSTRAP -->
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css"
	rel="stylesheet"
	integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB"
	crossorigin="anonymous">

<!-- TAMAÑO RESPONSIVE -->
<meta name="viewport" content="width=device-width, initial-scale=1">

<!-- CSS PROPIO -->
<link rel="stylesheet"
	href="<%= request.getContextPath() %>/css/base.css">
</head>
<body>

<!-- HEADER -->
<jsp:include page="header.jsp"/>

<%
	String rol = (String) session.getAttribute("rol");
	DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
%>

<div class="container py-3">

<% if ("paciente".equals(rol)) { %>

	<!-- Reservas del paciente -->
	<% List<DtConsulta> consultas = (List<DtConsulta>) request.getAttribute("consultas"); %>
	<div class="card mt-5">
		<h2 class="card-header text-center">Mis consultas</h2>

		<% if (consultas != null && !consultas.isEmpty()) { %>
			<div class="table-responsive">
				<table class="table table-striped table-hover align-middle mb-0">
					<thead class="table-light">
						<tr>
							<th>Consulta</th>
							<th>Fecha</th>
							<th>Costo</th>
						</tr>
					</thead>
					<tbody>
					<% for (DtConsulta c : consultas) { %>
						<tr class="position-relative" style="transform: rotate(0);">
							<td>
								<a href="<%= request.getContextPath() %>/consultarConsulta?nombreConsulta=<%= URLEncoder.encode(c.getNombre(), StandardCharsets.UTF_8) %>"

								   class="stretched-link text-decoration-none text-reset"
								   title="Ver detalle de la reserva">
									<%= c.getNombre() %>
								</a>
							</td>
							<td><%= LocalDate.parse(c.getFecha()).format(formato) %></td>
							<td>$<%= String.format("%.2f", c.getCosto()) %></td>
						</tr>
					<% } %>
					</tbody>
				</table>
			</div>
		<% } else { %>
			<div class="list-group-item text-secondary text-center mt-2 mb-2">No hay consultas</div>
		<% } %>
	</div> <!-- /card -->

<% } %>

</div> <!-- /container -->

<!-- SCRIPT BOOTSTRAP -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js"
        integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI"
        crossorigin="anonymous"></script>
</body>
</html>
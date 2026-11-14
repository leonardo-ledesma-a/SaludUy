<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="servicios.DtReserva" %>
<%@ page import="java.util.List" %>
<%@ page import="java.time.format.DateTimeFormatter" %>
<%@ page import="java.time.LocalDate" %>
<%@ page import="java.net.URLEncoder" %>
<%@ page import="java.nio.charset.StandardCharsets" %>

<c:set var="ctx" value="${pageContext.request.contextPath}" />
<!DOCTYPE html>
<html>
<head>
<!-- ... igual que antes ... -->
</head>
<body>

<!-- HEADER PACIENTE -->
<header class="p-2 bg-dark text-white sticky-top">
  <!-- ... igual que antes ... -->
</header>

<%
	String rol = (String) session.getAttribute("rol");
	DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
%>

<div class="container py-3">

<% if ("paciente".equals(rol)) { %>

	<!-- Reservas del paciente -->
	<% List<DtReserva> reservas = (List<DtReserva>) request.getAttribute("reservas"); %>
	<div class="card mt-5">
		<h2 class="card-header text-center">Mis Reservas</h2>

		<% if (reservas != null && !reservas.isEmpty()) { %>
			<div class="table-responsive">
				<table class="table table-striped table-hover align-middle mb-0">
					<thead class="table-light">
						<tr>
							<th>Consulta</th>
							<th>Fecha de Consulta</th>
							<th>Número de Paciente</th>
							<th>Costo</th>
							<th></th>
						</tr>
					</thead>
					<tbody>
					<% for (DtReserva r : reservas) { %>
						<tr>
							<td><%= r.getNombreConsulta() %></td>
							<td><%= LocalDate.parse(r.getFecha()).format(formato) %></td>
							<td><%= r.getNroPaciente() %></td>
							<td>$<%= String.format("%.2f", r.getCosto()) %></td>
							<td>
								<a href="<%= request.getContextPath() %>/consultarReserva?nombreConsulta=<%= URLEncoder.encode(r.getNombreConsulta(), StandardCharsets.UTF_8) %>"
								   class="ms-1 text-decoration-none" title="Ver detalle de la reserva">
									<i class="bi bi-eye"></i>
								</a>
							</td>
						</tr>
					<% } %>
					</tbody>
				</table>
			</div>
		<% } else { %>
			<div class="list-group-item text-secondary text-center mt-2 mb-2">No hay reservas</div>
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
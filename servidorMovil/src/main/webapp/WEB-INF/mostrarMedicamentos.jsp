<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="servicios.DtMedicamento" %>
<%@ page import="java.util.List" %>
<%@ page import="java.time.format.DateTimeFormatter" %>
<%@ page import="java.time.LocalDate" %>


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
<link rel="stylesheet" href="<%= request.getContextPath() %>/css/base.css">
</head>
<body>

<!-- HEADER -->
<jsp:include page="header.jsp"/>

<%
	DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
	List<DtMedicamento> medicamentos = (List<DtMedicamento>) request.getAttribute("medicamentos");

%>

<div class="container py-3">

	<div class="card mt-5">
		<h2 class="card-header text-center">Medicamentos</h2>

		<% if (medicamentos != null && !medicamentos.isEmpty()) { %>
			<ul class="list-group list-group-flush">
			<% for (DtMedicamento m : medicamentos) { %>
				<li class="list-group-item d-flex justify-content-between align-items-center">
					<div>
						<div class="fw-semibold"><%= m.getNombre() %></div>
						<small class="text-secondary"><%= LocalDate.parse(m.getFecha()).format(formato) %></small>
					</div>
					<a href="<%= request.getContextPath() %>/formularioSolicitarMedicamento?idMedicamento=<%= m.getId() %>"
   							class="btn btn-success btn-sm">Solicitar</a>
				</li>
			<% } %>
			</ul>
		<% } else { %>
			<div class="text-secondary text-center py-3">No hay medicamentos</div>
		<% } %>
	</div> <!-- /card -->

</div> <!-- /container -->

<!-- SCRIPT BOOTSTRAP -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js"
        integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI"
        crossorigin="anonymous"></script>
</body>
</html>
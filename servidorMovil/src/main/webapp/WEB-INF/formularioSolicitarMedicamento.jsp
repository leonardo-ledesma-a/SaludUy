<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="servicios.DtBeneficioAnual" %>
<%
	String idMedicamento = request.getParameter("idMedicamento");
	if (idMedicamento == null) {
		idMedicamento = "";
	}
	// Escapo el valor para poder ponerlo de forma segura en el HTML
	String idMedicamentoHtml = idMedicamento.replace("&", "&amp;").replace("<", "&lt;")
			.replace(">", "&gt;").replace("\"", "&quot;");
	String error = (String) request.getAttribute("error");
	List<DtBeneficioAnual> beneficios = (List<DtBeneficioAnual>) request.getAttribute("beneficios");
%>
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
<jsp:include page="mensajeExito.jsp"/>
<div class="container py-4">
	<div class="row justify-content-center">
		<div class="col-12 col-md-8 col-lg-5">

			<div class="card shadow-lg mt-5">
				<h2 class="card-header text-center">Programar envío</h2>

				<div class="card-body p-4">

					<% if (error != null) { %>
						<div class="alert alert-danger"><%= error %></div>
					<% } %>

					<form action="<%= request.getContextPath() %>/formularioSolicitarMedicamento" method="post">
						<input type="hidden" name="idMedicamento" value="<%= idMedicamentoHtml %>">

						<div class="form-floating mb-3">
							<input type="date" class="form-control" id="fechaEntrega" name="fechaEntrega" min="<%= java.time.LocalDate.now().plusDays(1) %>" required>
							<label for="fechaEntrega">Fecha de entrega</label>
						</div>

						<div class="form-floating mb-3">
							<input type="text" class="form-control" id="direccion" name="direccion"
							       placeholder="Dirección" required>
							<label for="direccion">Dirección</label>
						</div>

						<div class="form-floating mb-4">
							<select class="form-select" id="anioBeneficio" name="anioBeneficio">
								<option value="0" selected>Sin beneficio</option>
								<% if (beneficios != null) {
									for (DtBeneficioAnual b : beneficios) { %>
										<option value="<%= b.getAnio() %>">Beneficio <%= b.getAnio() %></option>
								<%	}
								} %>
							</select>
							<label for="anioBeneficio">Beneficio anual</label>
						</div>

						<div class="d-grid">
							<button type="submit" class="btn btn-success">
								<i class="bi bi-truck"></i> Programar envío
							</button>
						</div>
					</form>

				</div>
			</div>

		</div>
	</div>
</div>

<!-- SCRIPT BOOTSTRAP -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js"
        integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI"
        crossorigin="anonymous"></script>
</body>
</html>
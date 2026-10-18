<%@ page import="datatypes.DTClinica"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%-- Llamo al servlet consultarClinica pasando el nombre --%>
<%
DTClinica clinica = (DTClinica) request.getAttribute("infoClinica");
%>
<!doctype html>
<html lang="es-UY">
<head>
<meta charset="utf-8">
<!-- TITULO QUE APARECE EN LA PESTAÑA -->
<title><%= clinica.getNombre() %> | SaludUy</title>

<!-- LINK PARA USAR BOOTSTRAP -->
<link rel="icon" type="image/png" href="<%= request.getContextPath() %>/img/logo.png">
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css"
	rel="stylesheet"
	integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB"
	crossorigin="anonymous">
<link rel="stylesheet"
	href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">
<!-- TAMBIEN DE BOOTSTRAP,ES PARA EL TAMAÑO -->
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
				<h2 class="text-center mb-4">Información sobre la Clínica</h2>

				<div class="row g-4">
				<div class="col-md-7">
					</div>
					<% if (clinica.getFoto() != null && !clinica.getFoto().isBlank()) { %>
    					<div class="col-12 text-center">
        					
        					<div>
            					<img src="<%= request.getContextPath() + "/img/" + clinica.getFoto() %>"
                 				class="img-fluid rounded"
                 				style="max-height: 300px;"
                 				alt="Imagen de la clínica">
        					</div>
    					</div>
					<% } %>
					<div class="col-md-6">
						<label class="form-label">Nombre</label> <input type="text"
							class="form-control" value="<%= clinica.getNombre() %>" readonly>
					</div>

					<div class="col-md-6">
						<label class="form-label">Descripción</label> <input type="text"
							class="form-control" value="<%= clinica.getDescripcion() %>"
							readonly>
					</div>

					<div class="col-md-6">
						<label class="form-label">Dirección</label> <input type="text"
							class="form-control" value="<%= clinica.getDireccion() %>"
							readonly>
					</div>

					<div class="col-md-6">
    					<label class="form-label">Sitio Web</label>
    					<input type="text"
        				class="form-control"
        				value="<%= clinica.getSitioWeb() == null ? "" : clinica.getSitioWeb() %>"
        				readonly>
					</div>

					<div class="col-md-6">
						<label class="form-label">Costo Ticket</label> <input type="text"
							class="form-control" value="$<%= String.format("%.2f", clinica.getCostoTicket()) %>"
							readonly>
					</div>

					<div class="col-md-6">
						<label class="form-label">Costo Consulta</label> <input
							type="text" class="form-control"
							value="$<%= String.format("%.2f", clinica.getCostoConsulta()) %>" readonly>
				</div>
				<div class="text-center mt-4">
					<!-- La idea es que ahora vuelva al servlet sin un nombre entonces vuelve a listar las clinicas(es un volver inteligente) -->
					<a href="<%= request.getContextPath() %>/consultarClinica"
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
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.time.format.DateTimeFormatter" %>
<%@ page import="servicios.DtConsulta" %>
<%@ page import="servicios.DtMedico" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Detalles Consulta</title>

<link rel="icon" type="image/png" href="<%= request.getContextPath() %>/img/logo.png">

<link rel="stylesheet"
	href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">

<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css"
	rel="stylesheet"
	integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB"
	crossorigin="anonymous">

<meta name="viewport" content="width=device-width, initial-scale=1">

<link rel="stylesheet"
	href="<%= request.getContextPath() %>/css/base.css">
</head>
<body>
	<%	DtConsulta consulta = (DtConsulta) request.getAttribute("consulta");
		String nickname = (String) session.getAttribute("nickname");
		DtMedico medico = (DtMedico) request.getAttribute("medico");
		DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		boolean calificado = (boolean) request.getAttribute("calificado");
	%>


	<div class="container py-3">
	
	<article class="card mb-3">
      <div class="card-header d-grid align-items-center" style="grid-template-columns: 1fr auto 1fr">
        <div>
          <a href="<%= request.getContextPath() %>/mostrarConsultas" class="btn btn-secondary p-2"><i class="bi bi-arrow-left"></i> Volver</a>
        </div>
        <h1 class="h4 mb-0 text-center"><%= consulta.getNombre() %></h1>
        <div></div>
      </div>
 
      <div class="card-body text-center">
        <div class="d-flex align-items-center justify-content-center mx-auto mb-3 rounded overflow-hidden bg-light" style="width:200px; height:200px;">
          <img src="<%= request.getContextPath() %>/imagen?nombre=<%= consulta.getImagen() %>" alt="Imagen Consulta" style="width:100%; height:100%; object-fit:cover">
          <i class="bi bi-clipboard2-pulse text-secondary" style="font-size:8rem; display:none;"></i>
        </div>
 
        <!-- MENSAJES -->
		<%
		String mensaje = (String) session.getAttribute("mensaje");
		if (mensaje != null) { session.removeAttribute("mensaje"); %>
			<div class="alert alert-dismissible fade show btn-default" role="alert">
				<%= mensaje %>
				<button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Cerrar"></button>
			</div>
		<%	} %>

			<!-- CALIFICACION -->
		<%
			double calif = consulta.getCalificacion();
			double redondeada = Math.round(calif * 2) / 2.0;
		%>
		<div class="text-warning fs-3" role="img" aria-label="Calificación: <%= String.format("%.1f", calif) %> de 5">
		<% for (int i = 1; i <= 5; i++) {
			if (redondeada >= i) { %>
				<i class="bi bi-star-fill"></i>
			<% } else if (redondeada >= i - 0.5) { %>
				<i class="bi bi-star-half"></i>
			<% } else { %>
				<i class="bi bi-star"></i>
			<% }
			} %>
		</div>
		<div class="fw-semibold"><%= String.format("%.1f", calif) %></div>
		<div class="text-secondary mb-3"><%= consulta.getVotos() %> calificaciones</div>
		<% if (!calificado) { %>
			<button type="button" class="btn btn-default" data-bs-toggle="modal" data-bs-target="#modalCalificar">
				<i class="bi bi-star"></i> Calificar consulta
			</button>
		<% } %>
		</div>
	</article>
    
    <!--  MEDICO ASOCIADO -->
	<div class="card">
		<h2 class="card-header h5 text-center">Médico</h2>
		<div class="card-body text-center">
			<div class="mx-auto mb-3 rounded-circle overflow-hidden bg-light d-flex align-items-center justify-content-center"
				 style="width:min(200px, 50vw); aspect-ratio:1/1;">
				<% if (medico.getFoto() == null || medico.getFoto().isBlank()) { %>
					<i class="bi bi-person-circle text-secondary" style="font-size:min(6rem, 25vw);"></i>
				<% } else { %>
					<img src="<%= request.getContextPath() %>/imagen?nombre=<%= medico.getFoto() %>"
						 style="width:100%; height:100%; object-fit:cover;"
					 	alt="<%= medico.getNombre() %> <%= medico.getApellido() %>">
				<% } %>
			</div>
			<h3 class="h5 mb-0 text-break"><%= medico.getNombre() %> <%= medico.getApellido() %></h3>
		</div>
	</div>
  
  <!-- MODAL CALIFICAR -->
	<div class="modal fade" id="modalCalificar" tabindex="-1" aria-labelledby="tituloCalificar" aria-hidden="true">
		<div class="modal-dialog modal-dialog-centered">
			<form class="modal-content" method="post" action="<%= request.getContextPath() %>/consultarConsulta">
				<div class="modal-header">
					<h2 class="modal-title h5" id="tituloCalificar">Calificar consulta</h2>
					<button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Cerrar"></button>
				</div>
					<div class="modal-body text-center">
						<input type="hidden" name="nombreConsulta" value="<%= consulta.getNombre() %>">

						<div class="rating-input d-inline-flex flex-row-reverse fs-1" role="radiogroup" aria-label="Elegí de 1 a 5 estrellas">
							<% for (int i = 5; i >= 1; i--) { %>
								<input type="radio" class="btn-check" name="calificacion" id="star<%= i %>" value="<%= i %>" required>
								<label for="star<%= i %>" title="<%= i %> estrellas"><i class="bi bi-star-fill"></i></label>
							<% } %>
						</div>
					</div>
				<div class="modal-footer">
					<button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Cancelar</button>
					<button type="submit" class="btn btn-default">Enviar</button>
				</div>
			</form>
		</div>
	</div>
	</div>
	<!-- SCRIPT BOOTSTRAP -->
	<script
	src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js"
	integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI"
	crossorigin="anonymous"></script>

</body>
</html>
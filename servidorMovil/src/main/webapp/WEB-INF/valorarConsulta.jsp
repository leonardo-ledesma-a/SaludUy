<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%
	String nombreConsulta = request.getParameter("nombreConsulta");
	if (nombreConsulta == null) {
		nombreConsulta = "";
	}
	// Escapo el valor para poder ponerlo de forma segura en el HTML
	String nombreConsultaHtml = nombreConsulta.replace("&", "&amp;").replace("<", "&lt;")
			.replace(">", "&gt;").replace("\"", "&quot;");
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

<meta name="viewport" content="width=device-width, initial-scale=1">

<!-- CSS PROPIO -->
<link rel="stylesheet" href="<%= request.getContextPath() %>/css/base.css">

<style>
	.star-rating {
		direction: rtl;
		display: inline-block;
	}

	/* Oculto el radio pero sigue siendo "required" y enfocable */
	.star-rating input {
		position: absolute;
		opacity: 0;
		width: 1px;
		height: 1px;
	}

	.star-rating label {
		color: #ddd;
		font-size: 36px;
		padding: 0 4px;
		cursor: pointer;
		transition: all 0.2s ease;
	}

	.star-rating label:hover,
	.star-rating label:hover ~ label,
	.star-rating input:checked ~ label {
		color: #ffc107;
	}

	.star-rating input:focus-visible + label {
		outline: 2px solid #0d6efd;
		border-radius: 4px;
	}
</style>
</head>
<body>

<!-- HEADER -->
<jsp:include page="header.jsp"/>

<div class="container py-4">
	<div class="row justify-content-center">
		<div class="col-12 col-md-8 col-lg-5">

			<div class="card shadow-lg mt-5">
				<h2 class="card-header text-center">Valorar Consulta</h2>

				<div class="card-body text-center p-4">

					<% if (!nombreConsulta.isEmpty()) { %>
						<p class="text-secondary mb-3"><%= nombreConsultaHtml %></p>
					<% } %>

					<form action="<%= request.getContextPath() %>/valorarConsulta" method="post">
						<input type="hidden" name="nombreConsulta" value="<%= nombreConsultaHtml %>">

						<div class="star-rating animated-stars">
							<input type="radio" id="star5" name="calificacion" value="5" required>
							<label for="star5" class="bi bi-star-fill" title="5 estrellas"></label>
							<input type="radio" id="star4" name="calificacion" value="4">
							<label for="star4" class="bi bi-star-fill" title="4 estrellas"></label>
							<input type="radio" id="star3" name="calificacion" value="3">
							<label for="star3" class="bi bi-star-fill" title="3 estrellas"></label>
							<input type="radio" id="star2" name="calificacion" value="2">
							<label for="star2" class="bi bi-star-fill" title="2 estrellas"></label>
							<input type="radio" id="star1" name="calificacion" value="1">
							<label for="star1" class="bi bi-star-fill" title="1 estrella"></label>
						</div>
						<p class="text-muted mt-2 mb-4">Hacé click para calificar</p>

						<button type="submit" class="btn btn-success px-4">Enviar valoración</button>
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

<!-- ANIMACION AL CLICKEAR UNA ESTRELLA -->
<script>
	document.querySelectorAll('.star-rating label').forEach(function (star) {
		star.addEventListener('click', function () {
			var el = this;
			el.style.transform = 'scale(1.2)';
			setTimeout(function () { el.style.transform = 'scale(1)'; }, 200);
		});
	});
</script>

</body>
</html>
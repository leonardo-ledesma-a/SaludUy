<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!doctype html>
<html lang="es-UY">
<head>
<meta charset="utf-8">
<!-- TITULO QUE APARECE EN LA PESTAñA -->
<title>SaludUy</title>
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
</head>
<body>

	<!-- HEADER COPIADO DE BOOTSTRAP -->
	<header class="p-2 bg-dark text-white sticky-top">
		<div class="container-fluid">
			<div
				class="d-flex flex-wrap align-items-center justify-content-center justify-content-lg-start">
				<a href="<%= request.getContextPath() %>/inicio"
					class="d-flex align-items-center mb-3 mb-lg-0 text-white text-decoration-none">
					<img src="<%= request.getContextPath() %>/img/logo.png"
					alt="Logo SaludUy" height="50" class="my-n5 me-3">
				</a>
				<ul
					class="nav col-12 col-lg-auto mb-2 justify-content-center mb-md-0">
					<a href="<%= request.getContextPath() %>/html/mainMedico.html"
						class="nav-link px-2 text-white"> Inicio medico </a>
					<a href="<%= request.getContextPath() %>/html/mainPaciente.html"
						class="nav-link px-2 text-white"> Inicio paciente </a>
				</ul>
				<div
					class="col-12 col-lg d-flex justify-content-center mb-3 mb-lg-0">
					<form class="d-flex w-100" style="max-width: 600px;" role="search">
						<input type="search" class="form-control form-control-dark me-2"
							placeholder="Buscar..." aria-label="Buscar">
						<button type="submit" class="btn btn-default" aria-label="Buscar">
							<i class="bi bi-search"></i>
						</button>
					</form>
				</div>
				<div class="text-end">
					<button type="button" class="btn btn-default"
						onclick="window.location.href='<%= request.getContextPath() %>/html/iniciarSesion.html';">
						Acceder</button>
				</div>
			</div>
		</div>
	</header>

	<div class="container-fluid my-5">
		<div class="row g-4">

			<!-- Lista de especialidades -->
			<nav class="col-12 col-lg-3">
				
				<!-- BOTON DE CARGA DE DATOS -->
				<div class="m-3 mb-2">
					<a href="<%= request.getContextPath() %>/cargarDatos" class="btn btn-warning btn-sm">Cargar datos de prueba</a>
				</div>
				
				<div class="card m-3">
					<h2 class="card-header text-center">Especialidades</h2>
					<div class="list-group list-group-flush">
						<a href="#" class="list-group-item list-group-item-action">Cardiología</a>
						<a href="#" class="list-group-item list-group-item-action">Pediatría</a>
						<a href="#" class="list-group-item list-group-item-action">Fisioterapia</a>
						<a href="#" class="list-group-item list-group-item-action">Nutrición</a>
						<a href="#" class="list-group-item list-group-item-action">Ginecología</a>
						<a href="#" class="list-group-item list-group-item-action">Oncología</a>
						<a href="#" class="list-group-item list-group-item-action">Medicina
							General</a>
					</div>
				</div>
			</nav>
			

			<!-- BOTONES FLOTANTES -->
			<div class="col-12 col-lg-6">
				<div
					class="d-flex flex-wrap justify-content-center gap-3 mb-4 mt-botonera">
					<a href="consultarUsuarioVisitante.html"
						class="btn btn-tile botonera-btn-verde shadow-lg"> <i
						class="bi-people-fill"></i> <span>Usuarios</span>
					</a> <a href="<%=request.getContextPath()%>/consultarDiaConsulta"
						class="btn btn-tile botonera-btn-verde shadow-lg"> <i
						class="bi bi-calendar-fill"></i> <span>Días de Consulta</span>
					</a>
					<!-- ahora mando al servlet, como no le mando nombre de clinica pordefecto lista todas -->
					<a href="<%=request.getContextPath()%>/consultarClinica"
						class="btn btn-tile botonera-btn-verde shadow-lg"> <i
						class="bi bi-hospital-fill"></i> <span>Clínicas</span>
					</a>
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
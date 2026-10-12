<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!doctype html>
<html lang="es-UY">

<head>
	<meta charset="utf-8">
	<meta name="viewport" content="width=device-width, initial-scale=1">

	<title>Consulta de Reserva de Consulta</title>
	<link rel="icon" type="image/png" href="<%= request.getContextPath() %>/img/logo.png">

	<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css"
		  rel="stylesheet">

	<link rel="stylesheet"
		  href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">

	<link rel="stylesheet" href="<%= request.getContextPath() %>/css/base.css">
</head>
<body>

<!-- HEADER COPIADO DE BOOTSTRAP -->
		<header class="p-2 bg-dark text-white sticky-top" >
    	  <div class="container-fluid">
      		<div class="d-flex flex-wrap align-items-center justify-content-center justify-content-lg-start">
    			<!-- IMAGEN CON SU LINK -->
        		<a href="<%= request.getContextPath() %>/inicio" class="d-flex align-items-center mb-3 mb-lg-0 text-white text-decoration-none">
          			<img src="<%= request.getContextPath() %>/img/logo.png" alt="Logo SaludUy" height="50" class="my-n5 me-3">
        		</a>
        		<!-- BARRA DE BUSQUEDA -->
        		<div class="col-12 col-lg d-flex justify-content-center mb-3 mb-lg-0">
        			<form class="d-flex w-100" style="max-width: 600px;" role="search">
          			<input type="search" class="form-control form-control-dark me-2" placeholder="Buscar..." aria-label="Buscar">
          				<button type="submit" class="btn btn-default" aria-label="Buscar">
            				<i class="bi bi-search"></i>
         	 			</button>
        			</form>
      			</div>
      			<div class="dropdown text-end">
          			<a href="#" class="d-block link-light text-decoration-none dropdown-toggle" id="dropdownUser1" data-bs-toggle="dropdown" aria-expanded="false">
          				 <img src="<%= request.getContextPath() %>/img/defaultIconMedico.png" alt="mdo" width="50" height="50" class="rounded-circle">
       				</a>
      				<ul class="dropdown-menu text-small" aria-labelledby="dropdownUser1" style="">
           				<li><a class="dropdown-item" href="perfilUsuarioMedico.html">Perfil</a></li>
           				<li><a class="dropdown-item" href="#">Configuración</a></li>
           				<li><hr class="dropdown-divider"></li>
           				<li><a class="dropdown-item" href="main.html">Cerrar Sesión</a></li>
          			</ul>
        		</div>
      		</div>
    	  </div>
  		</header>
  		
  		<div class="container-fluid my-5">
  			<div class="row g-4">
  			<!-- Columna izquierda para las especialidades y operaciones del mÃ©dico -->
			<nav class="col-12 col-lg-2">
				<div class="card mb-3">
					<h2 class="card-header text-center">Mi Perfil</h2>
					<div class="list-group list-group-flush">
						<a href="#" class="list-group-item list-group-item-action">Alta Día de Consulta</a>
						<a href="#" class="list-group-item list-group-item-action">Alta Consulta</a>
					</div>
				</div>
				
				<div class="card mb-3">
					<h2 class="card-header text-center">Especialidades</h2>
					<div class="list-group list-group-flush">
						<a href="#" class="list-group-item list-group-item-action">Cardiología</a>
						<a href="#" class="list-group-item list-group-item-action">Pediatría</a>
						<a href="#" class="list-group-item list-group-item-action">Fisioterapia</a>
						<a href="#" class="list-group-item list-group-item-action">Nutrición</a>
						<a href="#" class="list-group-item list-group-item-action">Ginecología</a>
						<a href="#" class="list-group-item list-group-item-action">Oncología</a>
						<a href="#" class="list-group-item list-group-item-action">Medicina General</a>
					</div>
				</div>
			</nav>
			
			<!-- Columna central con el detalle de la reserva de consulta -->
				<main class="col-12 col-lg-7">
					<article class="card mb-3">
						<h1 class="card-header text-center">Reserva de Cardiología 240826</h1>
						<div class="card-body">
							<dl class="row mb-0">
								<dt class="col-sm-4">Paciente:</dt>
								<dd class="col-sm-8">Tiago.Bald</dd>
								
								<dt class="col-sm-4">Médico:</dt>
								<dd class="col-sm-8">Dr.Blacky</dd>
								
								<dt class="col-sm-4">Consulta:</dt>
								<dd class="col-sm-8">Cardiología 240826</dd>
								
								<dt class="col-sm-4">Fecha:</dt>
								<dd class="col-sm-8">01/08/2026</dd>
								
								<dt class="col-sm-4">Número de Paciente:</dt>
								<dd class="col-sm-8">1</dd>
								
								<dt class="col-sm-4">Costo:</dt>
								<dd class="col-sm-8">$1656.00</dd>
								
								<dt class="col-sm-4">Usa Beneficio:</dt>
								<dd class="col-sm-8">No</dd>
								<a href="consultarConsultaMedico.html" class="btn btn-default"> Volver </a>
							</dl>
						</div>
					</article>
				</main>
		
		<!-- Columna derecha que tiene la consulta asociada -->
				<aside class="col-12 col-lg-3">
					<div class="card">
						<h2 class="card-header text-center">Consulta</h2>
						
						<div class="list-group list-group-flush">
							<a href="consultarConsultaMedico.html" class="list-group-item list-group-item-action text-center">
								<img src="<%= request.getContextPath() %>/img/lunes_24-08-26.png" class="img-fluid rounded mx-auto d-block mb-2" style="max-height:150px" alt="Cardiología 240826">
								<span>Cardiología 240826</span>
							</a>
						</div>
					</div>
				</aside>
			</div>
		</div>
		
		<!-- ESTO ES PARA JAVASCRIPT, DEJAR ABAJO DEL TODO EN BODY -->
		<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js" integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI" crossorigin="anonymous"></script>
		<script src="<%= request.getContextPath() %>/js/mainjs.js"></script>
</body>
</html>
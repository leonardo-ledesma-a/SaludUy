<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>SaludUY</title>

<link rel="icon" type="image/png" href="<%= request.getContextPath() %>/img/logo.png">

<link rel="stylesheet"
	href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">

<!-- LINK PARA USAR BOOTSTRAP -->
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css"
	rel="stylesheet"
	integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB"
	crossorigin="anonymous">
<!-- TAMBIEN DE BOOTSTRAP,ES PARA EL TAMAÑO -->
<meta name="viewport" content="width=device-width, initial-scale=1">

<!-- LINKEO A CSS -->
<link rel="stylesheet"
	href="<%= request.getContextPath() %>/css/base.css">

<meta name="viewport" content="width=device-width, initial-scale=1">
</head>
<body>
		<!-- HEADER PACIENTE -->
		<header class="p-2 bg-dark text-white sticky-top">
  			<div class="container-fluid">
   				 <div class="d-flex flex-wrap align-items-center">
      				<!-- LOGO -->
     		 		<a href="<%= request.getContextPath() %>/inicio" class="d-flex align-items-center text-white text-decoration-none">
        				<img src="../img/logo.png" alt="Logo SaludUy" height="50" class="me-3">
      				</a>

      				<!-- PERFIL -->
      				<div class="dropdown ms-auto">
       					<a href="#" class="d-block link-light text-decoration-none dropdown-toggle"
           					id="dropdownUser1" data-bs-toggle="dropdown" aria-expanded="false">
          				<img src="<%= request.getContextPath() %>/img/defaultPaciente.jpg" alt="Perfil" width="50" height="50" class="rounded-circle">
        				</a>
        				<ul class="dropdown-menu dropdown-menu-end text-small" aria-labelledby="dropdownUser1">
          					<li><a class="dropdown-item" href="<%= request.getContextPath() %>/cerrarSesion">Cerrar Sesión</a></li>
        				</ul>
      				</div>
    			</div>
  			</div>
		</header>


		<!-- BOTONES FLOTANTES para todos -->  			
  		<div class="container py-4 mt-3">
			<div class="d-flex flex-wrap justify-content-center gap-4">
			   	<a href="<%= request.getContextPath() %>/mostrarConsultas" class="btn btn-tile botonera-btn-verde shadow-lg">
			       	<i class="bi bi-heart-pulse-fill"></i>
			    	<span>Consultas</span>
			   	</a>
			   			   	
		       	<a href="<%= request.getContextPath() %>/solicitarMedicamento" class="btn btn-tile botonera-btn-verde shadow-lg">
		       		<i class="bi bi-capsule"></i>
		       		<span>Solicitar Medicamento</span>
		       	</a>
			</div>
		</div>
		
		
		<!-- SCRIPT BOOTSTRAP -->
		<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js"
		integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI"
		crossorigin="anonymous"></script>
	

</body>
</html>
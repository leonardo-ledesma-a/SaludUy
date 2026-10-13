<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!doctype html>
<html lang="es-UY">
<head>
<meta charset="utf-8">
<!-- TITULO QUE APARECE EN LA PESTAñA -->
<title>SaludUy</title>
<link rel="icon" type="image/png" href="<%= request.getContextPath() %>/img/logo.png">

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
	<jsp:include page="../WEB-INF/header.jsp"/>
</head>
<body>

	<% String rol = (String) session.getAttribute("rol");%>
	<div class="m-3 mb-2">
    	<a href="<%= request.getContextPath() %>/cargarDatos" class="btn btn-warning btn-sm">Cargar datos de prueba</a>
    </div>
	
	<% if ("medico".equals(rol)) {
	%>
		<!-- BOTONES FLOTANTES -->  		
  		<div class="d-flex flex-wrap justify-content-center gap-3 mb-4 mt-botonera">
        	<a href="<%= request.getContextPath() %>/consultarUsuario" class="btn btn-tile botonera-btn-verde shadow-lg">
        		<i class="bi-people-fill"></i>
        		<span>Lista De Usuarios</span>
        	</a>
        
        	<a href="<%= request.getContextPath() %>/consultarDiaConsulta" class="btn btn-tile botonera-btn-verde shadow-lg">
        		<i class="bi bi-calendar-fill"></i>
        		<span>Días de Consulta</span>
        	</a>
    	
        	<a href="<%= request.getContextPath() %>/consultarClinica" class="btn btn-tile botonera-btn-verde shadow-lg">
        		<i class="bi bi-hospital-fill"></i>
        		<span>Clínicas</span>
        	</a>
   		</div>
   		
   		<!-- Consultas del médico -->
   		<div class="container mb-5">
   			<div class="card">
   				<h2 class="card-header">Mis Consultas</h2>
   				<div class="table-responsive">
   					<table class="table table-striped table-hover align-middle mb-0">
   						<thead class="table-light">
   							<tr>
   								<th>Foto</th>
   								<th>Consulta</th>
   								<th>Fecha de Consulta</th>
   								<th>Número de Sala</th>
   								<th>Estado</th>
   							</tr>
   						</thead>
   						<tbody>
   							<tr>
   								<td><img src="<%= request.getContextPath() %>/img/lunes_24-08-26.png" class="avatar" alt="Lunes 240826"></td>
	   							<td><a href="<%= request.getContextPath() %>/consultarConsulta">Cardiología 240826</a></td>
	   							<td>24/08/2026</td>
	   							<td>101</td>
	   							<td>Aceptada</td>
	   						</tr>
	   						<tr>
	   							<td><img src="../img/lunes_14-09-26.png" class="avatar" alt="Lunes 140926"></td>
	   							<td><a href="<%= request.getContextPath() %>/consultarConsulta">Cardiología 140926</a></td>
	   							<td>14/09/2026</td>
	   							<td>101</td>
	   							<td>Aceptada</td>
	   						</tr>
	   						<tr>
	   						<td><img src="<%= request.getContextPath() %>/img/miercoles_medicina_general.png" class="avatar" alt="Miercoles"></td>
	   						<td><a href="#">Medicina General 14102026</a></td>
	   						<td>14/10/2026</td>
	   						<td>105</td>
	   						<td>Rechazada</td>
	   						</tr>
   						</tbody>
   					</table>
   				</div>
   			</div>
   		</div>
   		
	<% } else if ("paciente".equals(rol)) { 
	%>
		<!-- BOTONES FLOTANTES -->  		
  		<div class="d-flex flex-wrap justify-content-center gap-3 mb-4 mt-botonera">
        	<a href="<%= request.getContextPath() %>/consultarUsuario" class="btn btn-tile botonera-btn-verde shadow-lg">
        		<i class="bi-people-fill"></i>
        		<span>Lista De Usuarios</span>
        	</a>
        
        	<a href="<%= request.getContextPath() %>/consultarDiaConsulta" class="btn btn-tile botonera-btn-verde shadow-lg">
        		<i class="bi bi-calendar-fill"></i>
        		<span>Días de Consulta</span>
        	</a>

        	<a href="<%= request.getContextPath() %>/consultarClinica" class="btn btn-tile botonera-btn-verde shadow-lg">
        		<i class="bi bi-hospital-fill"></i>
        		<span>Clínicas</span>
        	</a>
   		</div>
   		
   		<!-- Reservas del paciente -->
   		<div class="container mb-5">
   			<div class="card">
   				<h2 class="card-header">Mis Reservas</h2>
   				<div class="table-responsive">
   					<table class="table table-striped table-hover align-middle mb-0">
   						<thead class="table-light">
   							<tr>
   								<th>Consulta</th>
   								<th>Fecha de Reserva</th>
   								<th>Fecha de Consulta</th>
   								<th>Costo</th>
   							</tr>
   						</thead>
   						<tbody>
   							<tr>
	   							<td><a href="<%= request.getContextPath() %>/consultarConsulta">Cardiología 240826</a></td>
	   							<td><a href="<%= request.getContextPath() %>/consultarReserva">01/09/2026</a></td>
	   							<td>24/08/2026</td>
	   							<td>$1656.00</td>
	   						</tr>
	   						<tr>
	   							<td><a href="consultarConsultaPaciente.html">Pediatría 080926</a></td>
	   							<td><a href="consultarReservaPaciente.html">28/08/2026</a></td>
	   							<td>08/07/2026</td>
	   							<td>$1097.25</td>
	   						</tr>
   						</tbody>
   					</table>
   				</div>
   			</div>
   		</div>
		
	<% } else { 
	%>
		<div class="container-fluid my-5">
  			<div class="row g-4">
  			
  			<!-- Lista de especialidades -->
		   		<nav class="col-12 col-lg-3">
			   			<div class="card m-3">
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
				
				<!-- BOTONES FLOTANTES --> 
				<div class="col-12 col-lg-6">		
			  		<div class="d-flex flex-wrap justify-content-center gap-3 mb-4 mt-botonera">
			        	<a href="<%= request.getContextPath() %>/consultarUsuario" class="btn btn-tile botonera-btn-verde shadow-lg">
			        		<i class="bi-people-fill"></i>
			        		<span>Usuarios</span>
			        	</a>
			        
			        	<a href="<%= request.getContextPath() %>/consultarDiaConsulta" class="btn btn-tile botonera-btn-verde shadow-lg">
			        		<i class="bi bi-calendar-fill"></i>
			        		<span>Días de Consulta</span>
			        	</a>	
			        
			        	<a href="<%=request.getContextPath()%>/consultarClinica" class="btn btn-tile botonera-btn-verde shadow-lg">
			        		<i class="bi bi-hospital-fill"></i>
			        		<span>Clínicas</span>
			        	</a>
			   		</div>
			   	</div>
			</div>
		</div>
	<% } 
	%>

	<!-- JAVASCRIPT -->
	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js"
		integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI"
		crossorigin="anonymous"></script>
	<script src="<%= request.getContextPath() %>/js/mainjs.js"></script>
</body>
</html>
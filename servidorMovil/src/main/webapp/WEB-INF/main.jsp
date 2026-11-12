<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="servicios.DtReserva" %>
<%@ page import="servicios.DtConsulta" %>
<%@ page import="java.util.List" %>
<%@ page import="java.time.format.DateTimeFormatter" %>
<%@ page import="java.net.URLEncoder" %>
<%@ page import="jakarta.servlet.http.HttpSession" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>SaludUY</title>
  	<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css">
  	<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">
  	<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css"
        rel="stylesheet"
        integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB"
        crossorigin="anonymous">
  	<link rel="stylesheet" href="../css/base.css">
  	<meta name="viewport" content="width=device-width, initial-scale=1">
</head>
<body>
	<% HttpSession sesion = request.getSession(false); %>
	<% String rol = (sesion == null) ? null : (String) session.getAttribute("rol");%>
	<% DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy"); %>
	
	
	<!-- HEADER PACIENTE -->
		<header class="p-2 bg-dark text-white sticky-top">
  			<div class="container-fluid">
   				 <div class="d-flex flex-wrap align-items-center">
      				<!-- LOGO -->
     		 		<a href="main.html" class="d-flex align-items-center text-white text-decoration-none">
        				<img src="../img/logo.png" alt="Logo SaludUy" height="50" class="me-3">
      				</a>

      				<!-- PERFIL -->
      				<div class="dropdown ms-auto">
       					<a href="#" class="d-block link-light text-decoration-none dropdown-toggle"
           					id="dropdownUser1" data-bs-toggle="dropdown" aria-expanded="false">
          				<img src="../img/defaultPaciente.jpg" alt="Perfil" width="50" height="50" class="rounded-circle">
        				</a>
        				<ul class="dropdown-menu dropdown-menu-end text-small" aria-labelledby="dropdownUser1">
          					<li><a class="dropdown-item" href="inicarSesion.html">Cerrar Sesión</a></li>
        				</ul>
      				</div>
    			</div>
  			</div>
		</header>


		<!-- BOTONES FLOTANTES para todos -->  			
  		<div class="container py-4 mt-3">
			<div class="d-flex flex-wrap justify-content-center gap-4">
			   	<a href="consultasMovil.html" class="btn btn-tile botonera-btn-verde shadow-lg">
			       	<i class="bi bi-heart-pulse-fill"></i>
			    	<span>Consultas</span>
			   	</a>
			   			   	
		       	<a href="consultasMovil.html" class="btn btn-tile botonera-btn-verde shadow-lg">
		       		<i class="bi bi-capsule"></i>
		       		<span>Solicitar Medicamento</span>
		       	</a>
			</div>
		</div>
					<%if ("paciente".equals(rol)) { %>
			
		   		<!-- Reservas del paciente -->
		   		<% List<DtReserva> reservas = (List<DtReserva>) request.getAttribute("reservas"); %>
		   			<div class="card mt-5">
		   				<h2 class="card-header text-center">Mis Reservas</h2>
		   				<% if (reservas != null && !reservas.isEmpty()) {%>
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
											<td><%= r.getFecha().format(formato) %></td>
											<td><%= r.getNroPaciente() %></td>
											<td>$<%= String.format("%.2f", r.getCosto()) %></td>
											<td><a href="<%= request.getContextPath() %>/consultarReserva?nombreConsulta=<%= r.getNombreConsulta() %>" class="ms-1 text-decoration-none" title="Ver detalle de la reserva"><i class="bi bi-eye"></i></a></td>
										</tr>
									<% } %>
									</tbody>
								</table>
							</div>
						<% } else { %>
							<div class="list-group-item text-secondary text-center mt-2 mb-2">No hay reservas</div>
						<% } %>
					</div>
				<% } %>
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
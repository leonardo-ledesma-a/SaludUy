<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.time.format.DateTimeFormatter" %>
<%@ page import="servicios.DtConsulta" %>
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
		DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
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
          <img src="<%= request.getContextPath() %>/imagen?nombre=<%= consulta.getImagen() %>" alt="Cardiología" style="width:100%; height:100%; object-fit:cover;"
               onerror="this.style.display='none'; this.nextElementSibling.style.display='block';">
          <i class="bi bi-clipboard2-pulse text-secondary" style="font-size:8rem; display:none;"></i>
        </div>
 
        <!-- CALIFICACIÓN -->
        <div class="text-warning fs-3">
          <i class="bi bi-star-fill"></i>
          <i class="bi bi-star-fill"></i>
          <i class="bi bi-star-fill"></i>
          <i class="bi bi-star-fill"></i>
          <i class="bi bi-star-half"></i>
        </div>
        <div class="fw-semibold"><%= consulta.getCalificacion() %></div>
        <div class="text-secondary mb-3"><%= consulta.getVotos() %> calificaciones</div>
 
        <button type="button" class="btn btn-default">
          <i class="bi bi-star"></i> Calificar consulta
        </button>
      </div>
    </article>
 
    <!-- MEDICAMENTOS -->
    <section class="card">
      <h2 class="card-header text-center h4">Medicamentos</h2>
      <ul class="list-group list-group-flush">
 
        <li class="list-group-item d-flex justify-content-between align-items-center">
          <div>
            <div class="fw-semibold">Perifar Migra</div>
            <small class="text-secondary">01/08/2026</small>
          </div>
          <button type="button" class="btn btn-default btn-sm">Retirar</button>
        </li>
 
        <li class="list-group-item d-flex justify-content-between align-items-center">
          <div>
            <div class="fw-semibold">Perifar 400</div>
            <small class="text-secondary">01/08/2026</small>
          </div>
          <button type="button" class="btn btn-default btn-sm">Retirar</button>
        </li>
 
        <li class="list-group-item d-flex justify-content-between align-items-center">
          <div>
            <div class="fw-semibold">Salbutamol 100</div>
            <small class="text-secondary">27/07/2026</small>
          </div>
          <button type="button" class="btn btn-default btn-sm">Retirar</button>
        </li>
 
      </ul>
    </section>
 
  </div>
  
	<!-- SCRIPT BOOTSTRAP -->
	<script
	src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js"
	integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI"
	crossorigin="anonymous"></script>

</body>
</html>
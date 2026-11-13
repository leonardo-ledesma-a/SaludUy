<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html lang="es-UY">
<head>
	<meta name="viewport" content="width=device-width, initial-scale=1">
	<meta charset="UTF-8">
	<title>Alta Especialidad | SaludUy</title>
	<link rel="icon" type="image/png" href="<%= request.getContextPath() %>/img/logo.png">
	<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
	<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">
	<link rel="stylesheet" href="<%= request.getContextPath() %>/css/base.css">
		
</head>
<body>
	<!-- HEADER -->
  	<jsp:include page="header.jsp" />
  	
	<div class="container py-5 position-relative">
    	<div class="row justify-content-center">
      		<div class="col-lg-8">
        		<div class="card glass shadow-lg">
          			<div class="card-body p-4">
            			<h1 class="h3 text-center mb-4">Alta de Especialidad</h1>
            			
            			<!-- Mensaje de error -->
            			<% String error = (String) request.getAttribute("error"); %>
    					<% if (error != null) { %>
      						<div class="alert alert-danger"><%= error %></div>
 					   	<% } %>
 					   	
            			<form action="<%= request.getContextPath() %>/altaDetalle" method="post">

						    <div class="mb-3">
						        <input type="checkbox" id="no_asistio" name="no_asistio" class="form-check-input">
						        <label for="no_asistio" class="form-label">No asistió</label>
						    </div>
						
						    <div class="mb-3">
						        <label for="motivo" class="form-label">Motivo de la consulta:</label>
						        <input type="text" id="motivo" name="motivo" class="form-control" required>
						    </div>
						
						    <div class="mb-3">
						        <label for="diagnostico" class="form-label">Diagnóstico:</label>
						        <input type="text" id="diagnostico" name="diagnostico" class="form-control" placeholder="opcional">
						    </div>
						    
						    <div class="mb-3">
						    <button type="button" id="btnAgregarMed" class="btn btn-outline-primary btn-sm"
						            data-bs-toggle="modal" data-bs-target="#modalMedicamento">
						        + Agregar medicamento
						    </button>
							<ul id="listaMedicamentos" class="list-group mt-2"></ul>
							</div>
						
						    <div class="d-flex justify-content-center gap-2">
						        <button type="submit" class="btn btn-default">Confirmar</button>
						        <button type="button" class="btn btn-secondary" onclick="history.back()">Cancelar</button>
						    </div>
						</form>
            		</div>
            	</div>
            </div>
		</div>
	</div>
	<div class="modal fade" id="modalMedicamento" tabindex="-1" aria-hidden="true">
    <div class="modal-dialog">
        <div class="modal-content">
            <div class="modal-header">
                <h5 class="modal-title">Agregar medicamento</h5>
                <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Cerrar"></button>
            </div>
            <div class="modal-body">
                <div class="mb-3">
                    <label for="medNombre" class="form-label">Nombre del medicamento:</label>
                    <input type="text" id="medNombre" class="form-control" required>
                </div>
                <div class="mb-3">
                    <label for="medPosologia" class="form-label">Posología:</label>
                    <input type="text" id="medPosologia" class="form-control">
                </div>
                <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Cancelar</button>
                <button type="button" id="btnGuardarMed" class="btn btn-primary">Agregar</button>
            </div>
        </div>
    </div>
</div>
	<!-- JAVASCRIPT -->
	<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js" integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI" crossorigin="anonymous"></script>
	<script src="<%= request.getContextPath() %>/js/detalleConsulta.js" defer></script>
</body>
</html>
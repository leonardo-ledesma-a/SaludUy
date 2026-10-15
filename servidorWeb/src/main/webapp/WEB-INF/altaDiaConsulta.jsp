<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="es-UY">
<head>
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
	<jsp:include page="header.jsp"/>
</head>
<body>
  
	<%@page import="java.util.*" %>
	<%
		List<String> clinicas = (List<String>) request.getAttribute("clinicas");
	%>
	<%
		String[] especialidades = (String[]) request.getAttribute("especialidades");	
	%>


  <div class="container py-5 position-relative">
    <div class="row justify-content-center">
      <div class="col-lg-8">
        <div class="card glass shadow-lg">
          <div class="card-body p-4">
            <h1 class="h3 text-center mb-4">Alta de Día de Consulta</h1>

            <form action="altaDiaConsulta" method="post" enctype="multipart/form-data">

              <div class="mb-3">
                <label for="nombre" class="form-label">Nombre</label>
                <input type="text" id="nombre" name="nombre" class="form-control" required>
              </div>

              <div class="mb-3">
                <label for="descripcion" class="form-label">Descripción</label>
                <textarea id="descripcion" name="descripcion" class="form-control" rows="3" required></textarea>
              </div>

				<div class="mb-3">
  						<label for="diaSemana" class="form-label">Día de la semana</label>
  				<select id="diaSemana" name="diaSemana" class="form-select" required>
    				<option value="">Seleccione un día</option>
  					    <option value="Lunes">Lunes</option>
    					<option value="Martes">Martes</option>
   						<option value="Miercoles">Miercoles</option>
    					<option value="Jueves">Jueves</option>
    					<option value="Viernes">Viernes</option>
    					<option value="Sabado">Sabado</option>
    					<option value="Domingo">Domingo</option>
  				</select>
				</div>
              <div class="mb-3">
                <label for="horaInicio" class="form-label">Hora de inicio</label>
                <input type="time" id="horaInicio" name="horaInicio" class="form-control" required>
              </div>

              <div class="mb-3">
                <label for="especialidad" class="form-label">Especialidad</label>
                <select id="especialidad" name="especialidad" class="form-select" required>
                  <option value="">Seleccione una especialidad</option>
                  <%
                   if (especialidades != null) {
                	   for (String e: especialidades){
                		   %> <option value="<%=e %>"> <%=e %> </option>
                	   <%}
                   }%>
                </select>
              </div>

              <div class="mb-3">
                <label for="clinica" class="form-label">Clínica</label>
                <select id="clinica" name="clinica" class="form-select" required>
                <option value="">Seleccione una clínica</option>
                <% if (clinicas != null) {
                	for (String c: clinicas){ %>
                		<option value="<%= c %>"><%=c %> </option>
                	<%} 
                	}%>

                  
                </select>
              </div>

              <div class="mb-3">
                <label for="imagen" class="form-label">Imagen (opcional)</label>
                <input type="file" id="imagen" name="imagen" class="form-control" accept="image/*">
              </div>

              <div class="d-flex justify-content-center gap-2 mt-4">
                <button type="submit" class="btn btn-default">Dar de alta</button>
                <button type="button" class="btn btn-default" onclick="history.back()">Cancelar</button>
              </div>
            </form>
          </div>
        </div>
      </div>
    </div>
  </div>

  <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js" integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI" crossorigin="anonymous"></script>
  <script src="../js/mainjs.js"></script>
</body>
</html>
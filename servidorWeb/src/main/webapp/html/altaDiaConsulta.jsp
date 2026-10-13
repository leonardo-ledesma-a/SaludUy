<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="es-UY">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Alta de Día de Consulta</title>
  <link rel="icon" type="image/png" href="../img/logo.png">
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet">
  <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">
  <link rel="stylesheet" href="../css/base.css">
</head>
<body>
  <!-- HEADER COPIADO DE BOOTSTRAP -->
  <header class="p-2 bg-dark text-white sticky-top">
    <div class="container-fluid">
      <div class="d-flex flex-wrap align-items-center justify-content-center justify-content-lg-start">
        <a href="mainMedico.html" class="d-flex align-items-center mb-3 mb-lg-0 text-white text-decoration-none">
          <img src="../img/logo.png" alt="Logo SaludUy" height="50" class="my-n5 me-3">
        </a>
        <div class="col-12 col-lg d-flex justify-content-center mb-3 mb-lg-0">
          <form class="d-flex w-100" style="max-width: 600px;" role="search">
            <input type="search" class="form-control form-control-dark me-2" placeholder="Buscar..." aria-label="Buscar">
            <button type="submit" class="btn btn-default" aria-label="Buscar">
              <i class="bi bi-search"></i>
            </button>
          </form>
        </div>
        <div class="dropdown text-end me-2">
          <a href="#" class="d-block link-light text-decoration-none dropdown-toggle" id="dropdownUser1" data-bs-toggle="dropdown" aria-expanded="false">
            <img src="../img/defaultIconMedico.png" alt="mdo" width="50" height="50" class="rounded-circle">
          </a>
          <ul class="dropdown-menu text-small" aria-labelledby="dropdownUser1">
            <li><a class="dropdown-item" href="#">Perfil</a></li>
            <li><a class="dropdown-item" href="#">Configuración</a></li>
            <li><hr class="dropdown-divider"></li>
            <li><a class="dropdown-item" href="main.html">Cerrar Sesión</a></li>
          </ul>
        </div>
      </div>
    </div>
  </header>
  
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
                <a href="mainMedico.html" class="btn btn-default">Cancelar</a>
                <button type="submit" class="btn btn-default">Dar de alta</button>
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